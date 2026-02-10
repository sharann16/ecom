package com.zipup.Ecom.repo;

import com.zipup.Ecom.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Userrepo extends JpaRepository<User,Integer> {

    User findByName(String username);
}
