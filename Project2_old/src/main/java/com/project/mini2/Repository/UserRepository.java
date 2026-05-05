package com.project.mini2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.mini2.Entity.User;

public interface UserRepository extends JpaRepository <User , Integer>{

}
