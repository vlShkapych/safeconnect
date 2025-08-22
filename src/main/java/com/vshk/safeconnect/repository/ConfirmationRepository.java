package com.vshk.safeconnect.repository;

import com.vshk.safeconnect.entity.ConfirmationEntity;
import com.vshk.safeconnect.entity.UserEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ConfirmationRepository extends JpaRepository<ConfirmationEntity,String > {
    Optional<ConfirmationEntity> findByKey(String key);
    Optional<ConfirmationEntity> findByUser(UserEntity userEntity);
}
