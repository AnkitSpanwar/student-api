package com.ankit.student_api.service;

import org.springframework.stereotype.Service;
import com.ankit.student_api.repository.UserRepository;
import com.ankit.student_api.dto.RegisterRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.nio.charset.StandardCharsets;
import com.ankit.student_api.model.User;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import com.ankit.student_api.dto.LoginRequest;
import com.ankit.student_api.model.Role;

@Slf4j 
@RequiredArgsConstructor 
@Service
public class AuthService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public void registerUser(RegisterRequest request){
        String username=request.getUsername();
        String password=request.getPassword();

        if(userRepository.existsByUsername(username))
        {
            throw new ResponseStatusException
            (HttpStatus.CONFLICT, "Username already exists");
        }
        if(password.getBytes(StandardCharsets.UTF_8).length>72){
            throw new ResponseStatusException
            (HttpStatus.BAD_REQUEST, "Password exceeds maximum length of 72 bytes");
        }
        User newUser=new User();
        newUser.setUsername(username);
        newUser.setPassword(passwordEncoder.encode(password));
        newUser.setRole(Role.USER);
        try{
            userRepository.save(newUser);
        }catch(DataIntegrityViolationException e){
            if(userRepository.existsByUsername(username)){
                throw new ResponseStatusException(HttpStatus.CONFLICT,"Username already exists");
            }
            throw e;
        }

    }
    
        public String loginUser(LoginRequest request) {
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    request.getUsername(),
                    request.getPassword()
                )
            );

            return jwtService.generateJwtToken(authentication.getName());
        }


}
