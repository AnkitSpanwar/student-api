package com.ankit.student_api.config;

import com.ankit.student_api.service.CustomUserDetailsService;
import com.ankit.student_api.service.JwtService;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

import com.ankit.student_api.filter.JwtAuthenticationFilter;
import com.ankit.student_api.service.JwtService;
import com.ankit.student_api.service.CustomUserDetailsService;

import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.config.http.SessionCreationPolicy;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import jakarta.servlet.DispatcherType;

@EnableMethodSecurity
@Configuration
public class SecurityConfig {
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,JwtService jwtService,CustomUserDetailsService customUserDetailsService) throws Exception {

        http.authorizeHttpRequests(auth -> auth
                .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                .requestMatchers(HttpMethod.POST, "/auth/register").permitAll()
                .requestMatchers(HttpMethod.POST, "/auth/login").permitAll()
                .requestMatchers(HttpMethod.GET, "/swagger-ui.html").permitAll()
                .requestMatchers(HttpMethod.GET, "/swagger-ui/**").permitAll()
                .requestMatchers(HttpMethod.GET, "//v3/api-docs").permitAll()
                .requestMatchers(HttpMethod.GET, "/v3/api-docs/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/v3/api-docs.yaml").permitAll()
                .requestMatchers(HttpMethod.GET,"/students/**","/courses/**","/departments/**")
                .hasAnyRole("ADMIN","USER")
                .requestMatchers(HttpMethod.PUT,"/students/**","/courses/**","/departments/**")
                .hasRole("ADMIN")
                .requestMatchers(HttpMethod.POST,"/students/**","/courses/**","/departments/**")
                .hasRole("ADMIN")
                .requestMatchers(HttpMethod.PATCH,"/students/**","/courses/**","/departments/**")
                .hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE,"/students/**","/courses/**","/departments/**")
                .hasRole("ADMIN")
                .anyRequest().denyAll());

        http.httpBasic(basic->basic.disable());
        http.formLogin(form->form.disable());        http.csrf(csrf -> csrf.disable());
        http.cors(Customizer.withDefaults());
        http.addFilterBefore(new JwtAuthenticationFilter(jwtService,customUserDetailsService), UsernamePasswordAuthenticationFilter.class);
        
        http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        http.exceptionHandling(exception->
            exception.authenticationEntryPoint((request,response,authException)->
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED)));

        return http.build();
    }

    @Bean 
    public CorsConfigurationSource corsConfigurationSource(){
        CorsConfiguration config = new CorsConfiguration();
          config.setAllowedOrigins(List.of("http://localhost:3000"));
          config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE","PATCH","OPTIONS"));
          config.setAllowedHeaders(List.of("Authorization", "Content-Type"));

          UrlBasedCorsConfigurationSource source= new UrlBasedCorsConfigurationSource();
          source.registerCorsConfiguration("/**",config);
          return source;
    }

    @Bean 
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean 
    public AuthenticationManager authenticationManager(
        AuthenticationConfiguration configuration) throws Exception{
                return configuration.getAuthenticationManager();
            }

} 
