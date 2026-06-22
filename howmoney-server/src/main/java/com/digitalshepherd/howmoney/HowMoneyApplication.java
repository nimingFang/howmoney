package com.digitalshepherd.howmoney;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.digitalshepherd.howmoney.mapper")
public class HowMoneyApplication {
    public static void main(String[] args) {
        SpringApplication.run(HowMoneyApplication.class, args);
        System.out.println("====== 数字牧羊人 (HowMoney) 后端服务启动成功！ ======");
    }
}
