package com.example.backend_forum.security.authentication;

import com.example.backend_forum.security.principal.UserPrincipal;
import com.example.backend_forum.user.entity.UserModel;
import com.example.backend_forum.user.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsServiceIpml implements UserDetailsService {

    private final UserRepository repository;

    public CustomUserDetailsServiceIpml(
            UserRepository repository
    ){

        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String email){
        UserModel user = repository.findByEmail(email)
            .orElseThrow(
                () -> new UsernameNotFoundException("User Not Found")
            );

        return new UserPrincipal(user);
    }
}
