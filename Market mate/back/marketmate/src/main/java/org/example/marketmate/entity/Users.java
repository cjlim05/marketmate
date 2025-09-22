package org.example.marketmate.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Users {
    @Id
    @Column(name="user_Id")
    private String userId;

    @Column(length = 50)
    private String username;

    @Column(nullable = true, length = 255)
    private String password;

    @Column(nullable = false, length = 100)
    private String email;

    @Column(nullable = false, length = 20)
    private String mobile;

    @Column(length = 1)
    private String gender;

    private String age;

    // 기본 생성자
    public Users() {}

    // 편의 생성자
    public Users(String userId, String email, String username, String mobile, String gender, String age) {
        this.userId = userId;
        this.email = email;
        this.username = username;
        this.mobile = mobile;
        this.gender = gender;
        this.age = age;
    }
}
