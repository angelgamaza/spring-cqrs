package com.gamaza.examples.cqrs.common.config.filter;

import com.gamaza.examples.cqrs.common.config.filter.base.BaseInfoRequestLoggingFilterConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.filter.CommonsRequestLoggingFilter;

/**
 * Configuration class for request logging filter
 */
@Configuration
public class RequestLoggingFilterConfig {

    @Bean
    public CommonsRequestLoggingFilter logFilter() {
        return new BaseInfoRequestLoggingFilterConfig();
    }

}