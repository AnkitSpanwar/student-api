package com.ankit.student_api.filter;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.filter.OncePerRequestFilter;

import com.ankit.student_api.service.CustomUserDetailsService;
import com.ankit.student_api.service.JwtService;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

import java.io.IOException;

import lombok.extern.slf4j.Slf4j;



import org.springframework.security.core.userdetails.UserDetails;


@Slf4j
@RequiredArgsConstructor 
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;

    @Override 
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse  response, FilterChain filterChain)throws ServletException, IOException{
        String authHeader= request.getHeader("Authorization");
        if(authHeader==null || !authHeader.startsWith("Bearer ")){
            filterChain.doFilter(request,response);
            return;
        }
        String token=authHeader.substring(7);
        String username;
        try{
            username=jwtService.extractUsername(token);
        }catch (JwtException | IllegalArgumentException e) {
            log.warn("JWT validation failed: {}", e.getClass().getSimpleName());
            filterChain.doFilter(request, response);
            return;
        }
        if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null){
            UserDetails userDetails;
            try{
                userDetails=userDetailsService.loadUserByUsername(username);
            }
            catch (UsernameNotFoundException e) {
                log.warn("JWT user not found in database");
                filterChain.doFilter(request, response);
                return;
            }
              UsernamePasswordAuthenticationToken authentication=
                new UsernamePasswordAuthenticationToken(
                    userDetails,
                    null,
                    userDetails.getAuthorities()
                );
            
                SecurityContextHolder.getContext().setAuthentication(authentication);

        }
         filterChain.doFilter(request, response);
    }

    
}
