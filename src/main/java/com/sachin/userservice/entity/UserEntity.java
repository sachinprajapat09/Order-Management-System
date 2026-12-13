package com.sachin.userservice.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Users",
        uniqueConstraints = {
          @UniqueConstraint(name =  "uk_users_email",
                columnNames = "email"
          )

        }
)
@Data
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String number;

}
