package org.example.java_web_ss14_bai2.entity; // Thay đổi package cho đúng với dự án của bạn

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "products")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    private Double price;

    private Integer stockQuantity;

    // Bạn có thể thêm các trường khác như category, imageUrl, v.v.
}