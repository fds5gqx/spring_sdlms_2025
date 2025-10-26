package org.zerock.sd_lms.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan("org.zerock.sd_lms.mappers")
public class MyBatisConfig {
}
