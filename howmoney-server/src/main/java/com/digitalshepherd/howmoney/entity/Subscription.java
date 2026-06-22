package com.digitalshepherd.howmoney.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("subscription")
public class Subscription {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private Long categoryId;

    /**
     * 金额采用 BigDecimal 类型，避免浮点数精度丢失问题
     */
    private BigDecimal amount;

    private String billingCycle; // MONTHLY / QUARTERLY / YEARLY

    private LocalDate nextBillDate;

    private Integer status; // 0-暂停, 1-正常

    private String icon;

    private String url;

    private String remark;

    /**
     * @TableLogic 启用 MyBatis-Plus 的逻辑删除功能
     */
    @TableLogic
    private Integer isDeleted;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}