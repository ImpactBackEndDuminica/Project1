package com.impact.lessons.Repository;

import com.impact.lessons.Entity.UserEntity;
import com.impact.lessons.Model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByEmail(String email);

    boolean existsByEmail(String email);


    }

}
