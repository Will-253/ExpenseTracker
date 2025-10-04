package com.project.personalexpensetracker.Configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.util.AntPathMatcher;

@Configuration
@EnableWebSecurity
public class MySecurityConfiguration {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http
                .csrf(customizer -> customizer.disable())
                .authorizeHttpRequests(authorize->
                        authorize.requestMatchers("/h2-console/**","/api/auth/login","/api/auth/login","/css/**").permitAll()
                        .anyRequest().authenticated())
                .httpBasic(Customizer.withDefaults())
                .formLogin(form->form
                        .loginPage("/api/auth/login")
                        .defaultSuccessUrl("/dashboard",true)
                        .permitAll()
                )
                .headers(headers->headers.frameOptions(frameOptions->
                        frameOptions.sameOrigin()));

        return http.build();
    }

}
