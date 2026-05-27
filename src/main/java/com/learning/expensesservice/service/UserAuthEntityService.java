package com.learning.expensesservice.service;

import com.learning.expensesservice.dto.request.AuthRequest;
import com.learning.expensesservice.entity.UserAuthEntity;
import com.learning.expensesservice.repository.UserAuthRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserAuthEntityService implements UserDetailsService {

    private final UserAuthRepository userAuthRepository;

    @Override
    public UserAuthEntity loadUserByUsername(String username) {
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
