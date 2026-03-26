package com.vojin.presentation2.configuration;

import com.vojin.presentation2.security.AuthenticationFilter;
import com.vojin.presentation2.security.EntryPointSecurity;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Service;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@AllArgsConstructor
public class SpringSecurityConfiguration {

    private EntryPointSecurity entryPointSecurity;
    private AuthenticationFilter authenticationFilter;

    @Bean
    public  PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain (HttpSecurity httpSecurity) throws Exception {
        httpSecurity
                .csrf(AbstractHttpConfigurer::disable)
                .cors(cors->cors.configurationSource(corsConfigurationSource()))
                .authorizeHttpRequests(request -> request
                                .requestMatchers(HttpMethod.POST,"api/auth/**").permitAll()
                                .requestMatchers(HttpMethod.GET,"api/departments").permitAll()
                                .requestMatchers(HttpMethod.GET,"/api/employees/**").hasAnyRole("USER","ADMIN")
                                .requestMatchers(HttpMethod.GET,"/api/employees").hasAnyRole("USER","ADMIN")
                                .requestMatchers(HttpMethod.POST,"/api/departments").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PUT,"/api/departments").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.DELETE,"/api/departments").hasAnyRole("USER","ADMIN")
                                .requestMatchers(HttpMethod.POST,"/api/employees/**").permitAll()
                                .requestMatchers(HttpMethod.DELETE,"/api/employees/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PUT,"/api/employees/**").hasAnyRole("USER","ADMIN")
                                .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults())
                .exceptionHandling(e -> e.authenticationEntryPoint(entryPointSecurity))
                .addFilterBefore(authenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return httpSecurity.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
   public  CorsConfigurationSource corsConfigurationSource(){
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowedMethods(List.of("*"));
        configuration.setAllowedOrigins(List.of("http://localhost:3000"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource corsConfigurationSource = new UrlBasedCorsConfigurationSource();
        corsConfigurationSource.registerCorsConfiguration("/**", configuration);
        return  corsConfigurationSource;
    }
}
