package com.learning.expensesservice.config;

import com.learning.expensesservice.entity.UserAuthEntity;
import com.learning.expensesservice.service.UserAuthEntityService;
import com.learning.expensesservice.util.JwtUtils;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;

public class JwtAuthenticationProvider implements AuthenticationProvider{

    private final JwtUtils jwtUtils;
    private final UserAuthEntityService userAuthEntityService;

    public JwtAuthenticationProvider(JwtUtils jwtUtils, UserAuthEntityService userAuthEntityService) {
        this.jwtUtils = jwtUtils;
        this.userAuthEntityService = userAuthEntityService;
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String token = ((JwtAuthenticationToken) authentication).getToken();
        if(token!=null){
            String username = jwtUtils.extractUserName(token);
            if(username!=null){
                UserAuthEntity userDetails = userAuthEntityService.loadUserByUsername(username);
                return new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
            }
        }
        return null;
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return JwtAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
