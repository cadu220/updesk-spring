package com.hesk.updesk.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import utils.MapperUtil;

@Configuration
public class AppConfig {

    @Bean
    public MapperUtil mapperUtil() {
        return new MapperUtil();
    }
}
