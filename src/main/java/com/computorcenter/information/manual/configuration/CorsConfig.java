package com.computorcenter.information.manual.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {
  @Value("${custom-properties.cors-allowed-origins:http://localhost:8081}")
  private String[] allowedOrigins;

  private CorsConfiguration buildconfig() {
    CorsConfiguration corsConfiguration = new CorsConfiguration();
    for (String origin : allowedOrigins) {
      corsConfiguration.addAllowedOrigin(origin.trim());
    }
    corsConfiguration.addAllowedHeader("*");
    corsConfiguration.addAllowedMethod("*");
    corsConfiguration.setAllowCredentials(true);
    return corsConfiguration;
  }

  @Bean
  public CorsFilter corsFilter() {
    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/**", buildconfig());
    return new CorsFilter(source);
  }
}
