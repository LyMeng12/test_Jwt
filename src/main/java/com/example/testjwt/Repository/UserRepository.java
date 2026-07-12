package com.example.testjwt.Repository;

import com.example.testjwt.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Users,Long> {
    Optional<Users>findByUsernameAndIsActive(String username,Boolean isActive);
}
