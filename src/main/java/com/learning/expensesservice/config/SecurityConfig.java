package com.learning.expensesservice.config;

import com.learning.expensesservice.filters.JwtAuthenticationFilter;
import com.learning.expensesservice.filters.jwtValidationFilter;
import com.learning.expensesservice.service.UserAuthEntityService;
import com.learning.expensesservice.util.JwtUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.util.Arrays;

@Configuration
public class SecurityConfig {

    private JwtUtils jwtUtils;
    private UserAuthEntityService userAuthEntityService;

     public SecurityConfig(JwtUtils jwtUtils, UserAuthEntityService userAuthEntityService) {
        this.jwtUtils = jwtUtils;
        this.userAuthEntityService = userAuthEntityService;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

/*    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails raghuveer = User.withUsername("raghuveer")
                .password(new BCryptPasswordEncoder().encode("raghuveer12345"))
                .roles("USER")
                .build();
        return new InMemoryUserDetailsManager(raghuveer);
    }*/

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,JwtUtils jwtUtils,AuthenticationManager authenticationManager) throws Exception {
        JwtAuthenticationFilter jwtAuthenticationFilter=new JwtAuthenticationFilter(authenticationManager,jwtUtils);
        jwtValidationFilter jwtValidationFilter=new jwtValidationFilter(authenticationManager);
        JwtRefreshFilter jwtRefreshFilter=new JwtRefreshFilter(authenticationManager,jwtUtils);
        return http.authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/v1/auth/**").permitAll()
                        .anyRequest().authenticated())
                .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .csrf(csrf->csrf.disable())
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilterAfter(jwtValidationFilter, JwtAuthenticationFilter.class)
                .addFilterAfter(jwtRefreshFilter, jwtValidationFilter.class)
                .build();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userAuthEntityService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }
    @Bean
    public JwtAuthenticationProvider jwtAuthenticationProvider(JwtUtils jwtUtils, UserAuthEntityService userAuthEntityService) {
        return new JwtAuthenticationProvider(jwtUtils, userAuthEntityService);
    }

    @Bean
    public AuthenticationManager authenticationManager(
            DaoAuthenticationProvider daoAuthenticationProvider,
            JwtAuthenticationProvider jwtAuthenticationProvider

    ) throws Exception {
        return new ProviderManager(Arrays.asList(daoAuthenticationProvider,jwtAuthenticationProvider));
    }
}
