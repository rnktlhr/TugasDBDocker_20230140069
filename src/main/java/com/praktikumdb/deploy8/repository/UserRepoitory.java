package com.praktikumdb.deploy8.repository;

import com.praktikumdb.deploy8.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepoitory extends JpaRepository<User, String> {

}
