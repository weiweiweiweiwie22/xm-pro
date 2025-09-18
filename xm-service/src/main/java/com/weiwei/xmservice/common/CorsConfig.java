package com.weiwei.xmservice.common;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

/**
 * 跨域配置
 */
@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration corsConfiguration = new CorsConfiguration();
        // 1.设置访问源地址（允许所有域名）
        corsConfiguration.addAllowedOrigin("*");
        // 2.设置访问源请求头（允许所有请求头）
        corsConfiguration.addAllowedHeader("*");
        // 3.设置访问源请求方法（允许所有方法）
        corsConfiguration.addAllowedMethod("*");
        // 4.对所有接口路径配置跨域设置
        source.registerCorsConfiguration("/**", corsConfiguration);
        return new CorsFilter(source);
    }
}
