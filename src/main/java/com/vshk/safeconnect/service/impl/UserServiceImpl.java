package com.vshk.safeconnect.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.vshk.safeconnect.Application;
import com.vshk.safeconnect.entity.ConfirmationEntity;
import com.vshk.safeconnect.entity.CredentialEntity;
import com.vshk.safeconnect.entity.RoleEntity;
import com.vshk.safeconnect.entity.UserEntity;
import com.vshk.safeconnect.enumeration.Authority;
import com.vshk.safeconnect.enumeration.EventType;
import com.vshk.safeconnect.event.UserEvent;
import com.vshk.safeconnect.exception.ApiException;
import com.vshk.safeconnect.repository.ConfirmationRepository;
import com.vshk.safeconnect.repository.CredentialRepository;
import com.vshk.safeconnect.repository.RoleRepository;
import com.vshk.safeconnect.repository.UserRepository;
import com.vshk.safeconnect.service.UserService;
import com.vshk.safeconnect.utils.UserUtils;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Transactional(rollbackOn = Exception.class)
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final CredentialRepository credentialRepository;
    private final ConfirmationRepository confirmationRepository;
    // private final BCryptPasswordEncoder encoder;
    private final ApplicationEventPublisher publisher; 

    
    @Override
    public void createUser(String firstName, String lastName, String email, String password){
        UserEntity userEntity = userRepository.save(createNewUser(firstName, lastName, email));
        CredentialEntity credentialEntity = CredentialEntity.builder()
            .user(userEntity)
            .password(password)
            .build();

        credentialRepository.save(credentialEntity);
        var confirmationEntity = new ConfirmationEntity(userEntity);
        confirmationRepository.save(confirmationEntity);
        publisher.publishEvent(new UserEvent(userEntity,EventType.REGISTRATION, Map.of("key",confirmationEntity.getKey())));
        
    }


    public RoleEntity getRolaName(String name){
        var role = roleRepository.findByNameIgnoreCase(name);

        return role.orElseThrow(()-> new ApiException("Role not found"));
    }

    private UserEntity createNewUser(String firstName, String lastName, String email){
        var role = getRolaName(Authority.USER.name());
        return UserUtils.createUserEntity(firstName,lastName,email,role);

    }
    @Override
    public List<UserEntity> getAllUsers(){
        return userRepository.findAll();
    }


}
