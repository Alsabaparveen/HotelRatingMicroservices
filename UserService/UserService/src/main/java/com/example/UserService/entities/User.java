package com.example.UserService.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "UserInfo")
public class User {
    @Id
   private String userId;
    @Column(name = "Name")
   private String name;
    @Column(name = "Email")
   private String email;
    @Column(name = "About")
   private String about;
@Transient
    private List<Rating>ratings=new ArrayList<>();

}
