package com.digitalshepherd.howmoney.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class SubscriptionSaveDTO {

    /**
     * 编辑场景传入 ID（新增时为空）
     */
    private Long id;

    @NotBlank(message = "服务名称不能为空")
    private String name;

    @NotNull(message = "分类ID不能为空")
    private Long categoryId;

    @NotNull(message = "金额不能为空")
    @DecimalMin(value = "0.01", message = "金额必须大于 0")
    private BigDecimal amount;

    @NotBlank(message = "计费周期不能为空")
    @Pattern(regexp = "^(MONTHLY|QUARTERLY|YEARLY)$", message = "计费周期仅支持：MONTHLY / QUARTERLY / YEARLY")
    private String billingCycle;

    /**
     * 首次扣费日期或手动指定的下次扣费日期（新增时必填，编辑时可选）
     */
    private LocalDate nextBillDate;

    /**
     * 订阅状态：0-暂停, 1-正常；新建时默认为正常
     */
    private Integer status;

    private String icon;

    private String url;

    private String remark;
}
