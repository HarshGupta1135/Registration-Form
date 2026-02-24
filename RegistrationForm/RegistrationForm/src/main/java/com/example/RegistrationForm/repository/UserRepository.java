package com.example.RegistrationForm.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.RegistrationForm.entity.UserDetails;

public interface UserRepository extends JpaRepository<UserDetails,Integer>{



}
