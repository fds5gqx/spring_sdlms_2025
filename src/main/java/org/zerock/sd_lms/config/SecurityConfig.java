package org.zerock.sd_lms.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.zerock.sd_lms.security.CustomUserDetailService;
import org.zerock.sd_lms.security.handler.Custom403Handler;
import org.zerock.sd_lms.security.handler.CustomLoginSuccessHandler;
import org.zerock.sd_lms.security.handler.CustomLogoutHandler;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final CustomUserDetailService myUserDetailService;

    public SecurityConfig(@Qualifier("myUserDetailService") CustomUserDetailService myUserDetailService) {
        this.myUserDetailService = myUserDetailService;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .formLogin(login -> login
                        .loginPage("/member/login")
                        .successHandler(new CustomLoginSuccessHandler())
                )
                .logout(logout -> logout
                        .logoutSuccessHandler(new CustomLogoutHandler())
                )
                .csrf(csrf -> csrf.disable())
                .exceptionHandling(ex -> ex
                        .accessDeniedHandler(new Custom403Handler())
                )
                .rememberMe(rm -> rm
                        .tokenValiditySeconds(604800)
                        .userDetailsService(myUserDetailService)
                );
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
