package com.example.u_m_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.u_m_system.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{

}
