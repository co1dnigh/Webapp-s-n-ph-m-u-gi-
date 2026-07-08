package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "san_pham")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Tên sản phẩm không được để trống")
    @Size(min = 5, max = 50, message = "Tên sản phẩm phải là 5 đến 50 ký tự")
    private String name;

    @NotNull(message = "Giá bắt đầu không được để trống")
    @Min(value = 100000, message = "Giá bắt đầu phải thấp nhất là 100.000 VND")
    private Long price;

    @NotBlank(message = "Tình trạng không được để trống")
    private String status = "chờ duyệt";

    @ManyToOne
    @JoinColumn(name = "id_loai_sp")
    @NotNull(message = "Vui lòng chọn loại sản phẩm")
    private Category category;

    public Product() {}

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Long getPrice() { return price; }
    public void setPrice(Long price) { this.price = price; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
}