package com.localproducesharing.app.service;


import com.localproducesharing.app.entity.UserRole;
import com.localproducesharing.app.exception.UserNotFoundByEmailException;
import com.localproducesharing.app.model.UserResponse;
import com.localproducesharing.app.model.UserRequest;
import com.localproducesharing.app.entity.UserEntity;
import com.localproducesharing.app.repository.UserRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.localproducesharing.app.exception.UserNotFoundException;
import com.localproducesharing.app.config.*;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.UUID;


import java.util.List;

@Service
public class UserService {

    private  UserRepository userRepository;
    private  PasswordEncoder passwordEncoder;
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }
    public UserResponse registerUser(UserRequest userRequest) {

        if (userRepository.existsByEmail(userRequest.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        UserEntity userEntity = new UserEntity();
        userEntity.setEmail(userRequest.getEmail());
        userEntity.setPhone(userRequest.getPhone());
        userEntity.setName(userRequest.getName());
        userEntity.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        userEntity.setRole(UserRole.USER);

        // 🔐 Email confirmation setup
        String confirmationCode = UUID.randomUUID().toString().substring(0, 6);

        userEntity.setEmailVerified(false);
        userEntity.setConfirmationCode(confirmationCode);
        userEntity.setConfirmationExpiry(LocalDateTime.now().plusMinutes(15));

        UserEntity savedUser = userRepository.save(userEntity);

        // 📧 Mock email (log)
        System.out.println(
                "CONFIRMATION CODE for " + savedUser.getEmail() + " : " + confirmationCode
        );

        return new UserResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getPhone()
        );
    }



    public List<UserResponse> findAllUsers() {
        List<UserEntity> userEntities = userRepository.findAll();
        return userEntities.stream().map(user -> new UserResponse(user.getId(),
                                                                            user.getEmail(),
                                                                            user.getName(),
                                                                            user.getPhone())).toList();
    }

    public UserResponse findUserById(Long id) {
        UserEntity userEntity = userRepository.findById(id).orElseThrow(()-> new UserNotFoundException(id));
        return new UserResponse(userEntity.getId(), userEntity.getEmail(), userEntity.getName(), userEntity.getPhone());
    }

    public void deleteUserById(Long id) {

        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id) );

        userRepository.delete(user);
    }

    @Cacheable(value = "users", key = "#email")
    public UserResponse findByEmail(String email) {

        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone()
        );
    }
    @CacheEvict(value = "users", key = "#email")
    public UserResponse updateByEmail(String email, UserRequest request) {

        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setName(request.getName());
        user.setPhone(request.getPhone());

        UserEntity saved = userRepository.save(user);

        return new UserResponse(
                saved.getId(),
                saved.getName(),
                saved.getEmail(),
                saved.getPhone()
        );
    }


    public void deleteByEmail(String email) {
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        userRepository.delete(user);
    }


    @Transactional
    public void addCoins(String email, int amount) {
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundByEmailException(email));

        user.setCreditCoins(user.getCreditCoins() + amount);
        user.setCreditBalance(user.getCreditBalance()+amount);
        userRepository.save(user);
    }

    @Transactional
    public void confirmEmail(String code) {

        UserEntity user = userRepository.findByConfirmationCode(code)
                .orElseThrow(() -> new RuntimeException("Invalid confirmation code"));

        if (user.getConfirmationExpiry().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Confirmation code expired");
        }

        user.setEmailVerified(true);
        user.setConfirmationCode(null);
        user.setConfirmationExpiry(null);

        userRepository.save(user);
    }




}
