package com.fitsphere.entities;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "app_users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "user" , cascade = CascadeType.ALL ,orphanRemoval = true)
    @JsonIgnore
    List<Activity> activities = new ArrayList<>();

    @OneToMany(mappedBy = "user" , cascade = CascadeType.ALL ,orphanRemoval = true)
    @JsonIgnore
    List<Recommendation> recommendations = new ArrayList<>();


}
