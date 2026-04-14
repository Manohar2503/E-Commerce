package com.loki.E_Buy.repo;

import com.loki.E_Buy.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User,Integer> {
        User findByUsername(String username);
}
