package com.project.personalexpensetracker.Repository;

import com.project.personalexpensetracker.Models.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRegistrationRepository extends JpaRepository<Users, Long>{

    boolean existsByUsername(String username);

}
