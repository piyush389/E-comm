package com.piyush.Ecomm.repo;

import com.piyush.Ecomm.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Userrepo extends JpaRepository<User,Long> {
    User findByEmail(String email);
}
