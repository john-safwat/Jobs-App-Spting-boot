package com.john.study.jops_app.config.security;

import com.john.study.jops_app.features.auth.service.impl.UserDetailsServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configurers.userdetails.DaoAuthenticationConfigurer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class BaseSecurityConfigurer {

    private final SecurityConstants securityConstants;

    @Bean
    SecurityFilterChain defaultSecurity(HttpSecurity http) {
        return http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(request -> request
                        .requestMatchers(securityConstants.publicApis()).permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin(Customizer.withDefaults())
                .httpBasic(Customizer.withDefaults())
                .build();
    }

//    @Bean
//    public UserDetailsManager userDetailsManager() {
//        var user = User.builder().username("john").password(passwordEncoder().encode("John@123")).roles("ADMIN").build();
//        var user2 = User.builder().username("john2").password(passwordEncoder().encode("John@123")).roles("SYS_USER").build();
//        return new InMemoryUserDetailsManager(user, user2);
//    }

    @Bean
    public AuthenticationManager getAuthenticationManager(UserDetailsServiceImpl userDetailsService) {
        var authenticationManager = new DaoAuthenticationProvider(userDetailsService);
        authenticationManager.setPasswordEncoder(passwordEncoder());
        return new ProviderManager(authenticationManager);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
