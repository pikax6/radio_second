package com.radiofreq.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/*
 * WebMvc的配置类,再此使自定义拦截器注册并生效
 * */
@Configuration
@Slf4j
@RequiredArgsConstructor
public class WebMvcConfig implements WebMvcConfigurer {

    private final com.radiofreq.interceptor.UserInterceptor userInterceptor;

    //将自己写的拦截器配置生效
    public void addInterceptors(InterceptorRegistry registry) {
        String[] patterns = {
                "/user/users/login/**",//有关登录的请求全部放行
                "/user/users/secure/**",
                "/user/users/password",
                "/user/users/test",
                "/doc.html/**",
                "/swagger-resources/**",
                "/webjars/**",
                "/v3/**"};
        registry.addInterceptor(userInterceptor)
                .addPathPatterns("/user/users/**")
                .addPathPatterns("/user/favorites/**")
                .addPathPatterns("/user/histories/**")
                .excludePathPatterns(patterns);
    }
}
