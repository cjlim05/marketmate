package org.example.marketmate.entity;

import jakarta.persistence.Entity;
import lombok.*;

import jakarta.persistence.*;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Stores {
    @Id
    @Column(name = "store_Id")
    @GeneratedValue(strategy = GenerationType.UUID)
    private String storeId;

    @Column(name = "business_number", nullable = true, length = 50)
    private String businessNumber;

    @Column(name = "storeName", nullable = true, length = 100)
    private String storeName;

    @Column(name = "zipcode", nullable = true, length = 10)
    private String zipcode;

    @Column(name = "address", nullable = true, length = 255)
    private String address;

    @Column(name = "sido", nullable = true, length = 50)
    private String sido;

    @Column(name = "bname", nullable = true, length = 50)
    private String bname;

    @Column(name = "addressDetail", nullable = true, length = 255)
    private String addressDetail;

    @Column(name = "storeImage", nullable = true, length = 255)
    private String storeImage;

    @Column(name = "field", length = 255)
    private String field;

    @Column(name = "user_Id", nullable = false)
    private String userId;
}
