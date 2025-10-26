package org.zerock.sd_lms;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
        "org.zerock.sd_lms.service",
        "org.zerock.sd_lms.aop"
})
@MapperScan("org.zerock.sd_lms.mappers")
public class SdLmsApplication {

    public static void main(String[] args) {

        SpringApplication.run(SdLmsApplication.class, args);

    }

}
