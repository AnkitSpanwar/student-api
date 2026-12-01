package com.ankit.student_api.filter;

import java.io.IOException;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component 
public class RequestIdFilter extends OncePerRequestFilter {

    @Override 
    protected void doFilterInternal(
        HttpServletRequest request,
        HttpServletResponse response,
        FilterChain filterChain) throws ServletException, IOException{
            String requestId=UUID.randomUUID().toString();
            MDC.put("requestId", requestId);
            try{
            response.setHeader("X-Request-ID", requestId);
            log.info("Before request processing");
            filterChain.doFilter(request,response);
            log.info("After request processing");
            }
            finally{
                MDC.remove("requestId");
            }
        }
    
    Logger log=LoggerFactory.getLogger(RequestIdFilter.class);
    
}
