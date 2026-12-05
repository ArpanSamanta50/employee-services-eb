package com.fetchApi.React.employee_services.filter;

import com.fetchApi.React.employee_services.entity.Role;
import com.fetchApi.React.employee_services.exception.UnAuthorizedException;
import com.fetchApi.React.employee_services.services.auth.JwtServices;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Component
@Slf4j
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtServices jwtServices;

    @Autowired
    @Qualifier("handlerExceptionResolver")
    private HandlerExceptionResolver handlerExceptionResolver;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String header=request.getHeader("Authorization");

        if(header==null || header.isEmpty()){
            filterChain.doFilter(request, response);
            return;
        }
        log.info("uri is, {}",request.getRequestURI());
        if(!header.startsWith("Bearer ")){
            filterChain.doFilter(request, response);
            return;
        }

        String token=header.split("Bearer ")[1];
        try{
            Long userId=jwtServices.getUserIdFromToken(token);

            if(userId==null) {
                throw new UnAuthorizedException("user id is null");
            }

            Set<String> roles=jwtServices.getRolesFromToken(token);
            Set<SimpleGrantedAuthority> rolesForValidation=roles.stream().map(r->new SimpleGrantedAuthority("ROLE_"+r))
                    .collect(Collectors.toSet());
            UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken= new UsernamePasswordAuthenticationToken(userId,null,rolesForValidation);


            usernamePasswordAuthenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

            if(SecurityContextHolder.getContext().getAuthentication() == null) {
                SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
            }
            filterChain.doFilter(request,response);
        }catch (Exception e){
            handlerExceptionResolver.resolveException(request,response,null,e);
        }

    }
}
