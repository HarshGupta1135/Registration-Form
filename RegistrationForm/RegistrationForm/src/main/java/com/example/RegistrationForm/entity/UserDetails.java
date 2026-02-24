package com.example.RegistrationForm.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "user_details")
@Entity
@Data
@NoArgsConstructor
public class UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name")
    private String fullname;
    private String gender;
    private String dob;
    private String address;
    private String email;
    private String password;

//    @Override
//    public String toString() {
//        return "UserDetails [fullname=" + fullname + ", email=" + email + "]";
//    }
}