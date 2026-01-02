package com.paoloceli.Azienda.Agricola.Uliveti.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

        private final LoginSuccessHandler loginSuccessHandler;

        public SecurityConfig(LoginSuccessHandler loginSuccessHandler) {
                this.loginSuccessHandler = loginSuccessHandler;
        }

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
                
                http
                        .authorizeHttpRequests(auth -> auth
                                .requestMatchers("/login", "/register", "/register/**", "/css/**", "/js/**",
                                        "/immagini/**", "/uploads/**")
                                .permitAll()

                                .requestMatchers("/admin/**").hasRole("ADMIN")

                                .anyRequest().authenticated())
                        .formLogin(form -> form
                                .loginPage("/login")
                                .successHandler(loginSuccessHandler) // redirect dinamico in base al ruolo
                                .permitAll())
                        .logout(logout -> logout
                                .logoutSuccessUrl("/login?logout")
                                .permitAll());

                return http.build();
        }

        @Bean
        public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
                return config.getAuthenticationManager();
        }
}
