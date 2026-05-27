package com.learning.expensesservice.config;

import com.learning.expensesservice.interceptors.ExpensesInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.Serializable;
@Configuration
public class BasicConfig implements WebMvcConfigurer, Serializable {

    private static final long serialVersionUID = 1L;
    private final ExpensesInterceptor  expensesInterceptor;

    public BasicConfig(ExpensesInterceptor expensesInterceptor) {
        this.expensesInterceptor = expensesInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(expensesInterceptor)
                .addPathPatterns("/api/expenses/**");
    }
}
