package com.example.backend_forum.user.service;

import com.example.backend_forum.shared.exceptions.user.EmailAlreadyInUseException;
import com.example.backend_forum.shared.exceptions.user.UserNotFoundException;
import com.example.backend_forum.shared.responses.ResponseMessage;
import com.example.backend_forum.user.dto.user.UpdateProfileDTO;
import com.example.backend_forum.user.dto.user.UserInfoResponseDTO;
import com.example.backend_forum.user.entity.UserModel;
import com.example.backend_forum.user.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserInfoResponseDTO getProfile(UUID userId) {
        UserModel user = userRepository.findById(userId)
                .orElseThrow(UserNotFoundException::new);

        return new UserInfoResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getRole(),
                user.isActive(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }

    @Transactional
    public ResponseMessage updateProfile(UUID userId, UpdateProfileDTO dataUser) {

        UserModel user = userRepository.findById(userId)
                .orElseThrow(UserNotFoundException::new);

        if (dataUser.name() != null) user.setName(dataUser.name());

        if (dataUser.email() != null) {
            if (userRepository.existsByEmail(dataUser.email())) {
                throw new EmailAlreadyInUseException();
            }
            user.setEmail(dataUser.email());
        }

        if (dataUser.phone() != null) user.setPhone(dataUser.phone());
        if (dataUser.password() != null) {
            user.setPassword(passwordEncoder.encode(dataUser.password()));
        }

        userRepository.save(user);

        return new ResponseMessage("Profile updated successfully");
    }

    public ResponseMessage deactiveAccount(UUID userId) {

        UserModel user = userRepository.findByIdAndActiveTrue(userId)
                .orElseThrow(UserNotFoundException::new);

        user.deactivate();
        userRepository.save(user);

        return new ResponseMessage("Account successfully deactivated");
    }
}
