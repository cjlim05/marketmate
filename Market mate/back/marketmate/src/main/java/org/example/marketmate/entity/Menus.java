package org.example.marketmate.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;

import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "menus")
public class Menus {

    @Id
    @Column(name = "menu_Id")
    @GeneratedValue(strategy = GenerationType.UUID)
    private String menuId;  // UUID로 자동 생성

    @Column(name = "menuName")
    private String menuName;

    @Column(name = "price", nullable = false)
    private int price;

    @Column(name = "menuImage")
    private String menuImage;

    @Column(name = "menuDescription", nullable = false, columnDefinition = "TEXT")
    private String menuDescription;

    @Column(name = "store_Id", nullable = false)
    private String storeId;

    @Column(name = "description", length = 255)
    private String description;

    @Column(name = "category", length = 255)
    private String category;

}
