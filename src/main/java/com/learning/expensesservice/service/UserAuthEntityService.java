package com.learning.expensesservice.service;

import com.learning.expensesservice.dto.request.AuthRequest;
import com.learning.expensesservice.entity.UserAuthEntity;
import com.learning.expensesservice.repository.UserAuthRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@AllArgsConstructor
public class UserAuthEntityService implements UserDetailsService {

    private final UserAuthRepository userAuthRepository;

    @Override
    public UserAuthEntity loadUserByUsername(String username) {
        log.info("UserAuthEntityService loadUserByUsername() called");
         UserAuthEntity userAuthEntity = userAuthRepository.findByUsername(username)
                 .orElseThrow(()-> new RuntimeException("User not found"));
         return userAuthEntity;
    }

    public void register(AuthRequest authRequest) {
        UserAuthEntity userAuthEntity = new UserAuthEntity();
        userAuthEntity.setUsername(authRequest.getUsername());
        userAuthEntity.setRole(authRequest.getRole());
        userAuthRepository.save(userAuthEntity);
    }
}
