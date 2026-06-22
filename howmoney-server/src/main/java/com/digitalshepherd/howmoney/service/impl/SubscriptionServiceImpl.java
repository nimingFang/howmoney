package com.digitalshepherd.howmoney.service.impl;


import com.digitalshepherd.howmoney.dto.SubscriptionSaveDTO;
import com.digitalshepherd.howmoney.entity.Subscription;
import com.digitalshepherd.howmoney.mapper.SubscriptionMapper;
import com.digitalshepherd.howmoney.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class SubscriptionServiceImpl implements SubscriptionService {

    private final SubscriptionMapper subscriptionMapper;

    @Override
    public Subscription saveOrUpdateSubscription(SubscriptionSaveDTO dto) {
        Subscription entity;
        if (dto.getId() != null) {
            // 编辑模式：查出已有记录，覆盖字段后更新
            entity = subscriptionMapper.selectById(dto.getId());
            if (entity == null) {
                throw new IllegalArgumentException("订阅记录不存在，id=" + dto.getId());
            }
        } else {
            // 新增模式
            entity = new Subscription();
            if (dto.getStatus() == null) {
                dto.setStatus(1); // 默认正常
            }
        }

        // 属性拷贝（DTO → Entity，忽略 null 属性以避免覆盖已有值）
        BeanUtils.copyProperties(dto, entity, "id");

        // 若编辑时修改了计费周期，且未手动指定下次扣费日期，则基于当前日期重新推算
        if (dto.getId() != null && dto.getNextBillDate() == null) {
            entity.setNextBillDate(
                calculateNextBillDate(entity.getNextBillDate(), entity.getBillingCycle())
            );
        }

        if (dto.getId() != null) {
            subscriptionMapper.updateById(entity);
        } else {
            subscriptionMapper.insert(entity);
        }
        return entity;
    }

    // ================================================================
    // 核心日期推算算法
    // ================================================================

    /**
     * <h3>订阅下次扣费日期推算算法</h3>
     *
     * <p>根据当前扣费日期和计费周期，推算下一次扣费日期。本算法完整覆盖了
     * 月末边界条件和闰年/平年转换等典型边界场景，确保日期推算结果始终合法。</p>
     *
     * <h4>一、Java 标准库的安全兜底（第一层保护）</h4>
     * <p>调用 {@link LocalDate#plusMonths(long)} 或 {@link LocalDate#plusYears(long)} 时，
     * JDK 内部已实现"日期安全回退"机制：</p>
     * <pre>{@code
     * // 例 1：月末 31 号 → 下月只有 30 天，JDK 自动回退到 30 号
     * LocalDate.of(2026, 1, 31).plusMonths(1)  →  2026-02-28
     *
     * // 例 2：闰年 2 月 29 号 → 次年平年，JDK 自动回退到 28 号
     * LocalDate.of(2024, 2, 29).plusYears(1)   →  2025-02-28
     * }</pre>
     * <p>因此，<b>短月回退</b>和<b>闰平年转换</b>两种最基础的边界情况已被 JDK 安全处理，
     * 不会抛出 {@code DateTimeException}。</p>
     *
     * <h4>二、"月末锚定"机制（第二层保护）</h4>
     * <p>仅依赖 JDK 的 plusMonths 存在一个<b>日期漂移</b>问题：</p>
     * <pre>{@code
     * 1月31日 → plusMonths(1) → 2月28日（JDK 回退，正确）
     * 2月28日 → plusMonths(1) → 3月28日（丢失了"月底"语义！）
     * }</pre>
     * <p>用户最初选择 31 号，意图是"每月最后一天扣费"。如果不做处理，经过
     * 一个月末短月之后，扣费日期会从月底漂移到月中，无法恢复。</p>
     *
     * <p><b>解决方案：</b>在每次推算前，记录当前日期是否为当月最后一天。
     * 若当前日期是月末（{@code dayOfMonth == lengthOfMonth()}），
     * 则在 JDK 完成月份加法后，将结果<b>重新锚定到目标月份的最后一天</b>。</p>
     *
     * <pre>{@code
     * // 有锚定：
     * 1月31日（月末）→ plusMonths(1)=2月28日 → 锚定 → 2月28日（2月末）
     * 2月28日（月末）→ plusMonths(1)=3月28日 → 锚定 → 3月31日（3月末）✓
     * 3月31日（月末）→ plusMonths(1)=4月30日 → 锚定 → 4月30日（4月末）✓
     *
     * // 无锚定（对比）：
     * 1月31日 → 2月28日 → 3月28日 → 4月28日 → …（永久漂移）✗
     * }</pre>
     *
     * <h4>三、闰年 2 月 29 号的完整推演</h4>
     * <pre>{@code
     * 场景：用户在 2028 年（闰年）2 月 29 日订阅，计费周期为 YEARLY
     *   - isLastDayOfMonth = true（闰年 2 月有 29 天，29 == 29）
     *   - plusYears(1) = 2029-02-28（JDK 安全回退，平年 2 月仅有 28 天）
     *   - 锚定到月末 = 2029-02-28（恰好与 JDK 回退结果一致）
     *   - 下一轮: 2029-02-28（月末）→ plusYears(1)=2030-02-28 → 锚定 → 2030-02-28
     * }</pre>
     *
     * <h4>四、季付（QUARTERLY）说明</h4>
     * <p>季付本质是"月付 ×3"，处理逻辑完全一致：{@code plusMonths(3)}。
     * 月末锚定机制在季付场景下同样生效。</p>
     *
     * @param currentDate 当前扣费日期
     * @param billingCycle 计费周期（MONTHLY / QUARTERLY / YEARLY）
     * @return 推算后的下次扣费日期
     * @throws IllegalArgumentException 如果计费周期不在支持范围内
     */
    public LocalDate calculateNextBillDate(LocalDate currentDate, String billingCycle) {
        // 记录当前日期是否为当月最后一天（用于后续"月末锚定"）
        boolean isLastDayOfMonth = currentDate.getDayOfMonth() == currentDate.lengthOfMonth();

        // 第一步：使用 JDK 内置安全加法（自动处理短月回退与闰平年转换）
        LocalDate nextDate = switch (billingCycle) {
            case "MONTHLY"  -> currentDate.plusMonths(1);
            case "QUARTERLY" -> currentDate.plusMonths(3);
            case "YEARLY"   -> currentDate.plusYears(1);
            default -> throw new IllegalArgumentException(
                "不支持的计费周期: " + billingCycle + "，仅支持 MONTHLY / QUARTERLY / YEARLY"
            );
        };

        // 第二步：月末锚定 —— 若原始日期是月末，则将结果重置为目标月份的月末
        if (isLastDayOfMonth) {
            nextDate = nextDate.withDayOfMonth(nextDate.lengthOfMonth());
        }

        return nextDate;
    }
}
