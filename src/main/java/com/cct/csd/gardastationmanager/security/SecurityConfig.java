package com.cct.csd.gardastationmanager.security;

import com.cct.csd.gardastationmanager.service.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration // Tells Spring this class contains security configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        // BCrypt is used to encrypt passwords in a secure way
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider(CustomUserDetailsService userDetailsService,
                                                             PasswordEncoder passwordEncoder) {
        // Provides authentication using a custom user service and encoded password
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService); // loads user from DB
        authProvider.setPasswordEncoder(passwordEncoder); // checks encrypted password
        return authProvider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // Allow public access to login page and static resources
                .requestMatchers("/login", "/css/**", "/js/**").permitAll()
                // Require authentication for any Garda Station URLs
                .requestMatchers("/garda-stations/**").authenticated()
                // Allow all other requests (like home or error)
                .anyRequest().permitAll()
            )
            .formLogin(form -> form
                // Custom login page
                .loginPage("/login")
                // After login, redirect to Garda Stations list
                .defaultSuccessUrl("/garda-stations", true)
                .permitAll()
            )
            .logout(logout -> logout
                // After logout, redirect to login with logout message
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            )
            // Disable CSRF just for now to avoid issues during testing
            .csrf(csrf -> csrf.disable());

        return http.build(); // Finalize and return the security filter chain
    }
}