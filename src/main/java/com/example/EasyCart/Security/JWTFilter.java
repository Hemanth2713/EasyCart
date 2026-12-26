
package com.example.EasyCart.Security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

@Component
public class JWTFilter extends OncePerRequestFilter {
    @Autowired
    private JWTService jwtService;
    @Autowired
    private ApplicationContext applicationContext;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // 1. Get Authorization header from request
        String authHeader = request.getHeader("Authorization");
        String token = null;
        String userName = null;
        // 2. Check whether the request contains a Bearer token
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
            // 3. Extract username from JWT token
            userName = jwtService.extractUserName(token);
        }
        // 4. Check whether username exists and user is not already authenticated
        if (userName != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            // 5. Load user details from database
            SecurityUserDetails userDetails = (SecurityUserDetails) applicationContext.getBean(SecurityUserDetailsService.class).loadUserByUsername(userName);
            // 6. Validate JWT token
            if (jwtService.validateToken(token, userDetails)) {
                // 7. Create authentication object
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                // 8. Attach request details
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                // 9. Store authentication in SecurityContext
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }
        // 10. Continue filter chain
        filterChain.doFilter(request, response);
    }
}
