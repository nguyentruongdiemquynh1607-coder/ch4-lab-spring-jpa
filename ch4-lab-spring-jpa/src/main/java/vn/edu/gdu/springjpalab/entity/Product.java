package vn.edu.gdu.springjpalab.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity                          // Đánh dấu đây là Entity JPA được Spring quản lý
@Table(name = "products")       // Ánh xạ lớp này thành bảng "products" trong MySQL
public class Product {

    @Id                          // Đánh dấu trường này làm Khóa chính (Primary Key)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Ủy quyền cho MySQL tự tăng ID (Auto-increment)
    private Long id;

    @Column(name = "product_name", nullable = false, length = 150)
    private String name;         // Tên sản phẩm, không được để trống (NOT NULL), tối đa 150 ký tự

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;    // Kiểu dữ liệu tiền tệ bắt buộc dùng BigDecimal để tránh lỗi làm tròn số thập phân

    @Column(name = "sku", unique = true, nullable = false, length = 50)
    private String sku;          // Mã sản phẩm - bắt buộc duy nhất trên toàn hệ thống

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "description", length = 500, nullable = true)
    private String description;

    // ── 1. Constructor không tham số (BẮT BUỘC phải có để Hibernate quét qua cơ chế Reflection) ──
    protected Product() {
    }

    // ── 2. Constructor có tham số (Hỗ trợ tạo nhanh đối tượng khi code) ──
    public Product(String name, BigDecimal price, String sku) {
        this.name = name;
        this.price = price;
        this.sku = sku;
        this.createdAt = LocalDateTime.now(); // Tự động lấy thời gian hiện tại của hệ thống khi tạo sản phẩm
    }

    // ── 3. Các hàm Getter và Setter ──
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    // Hàm in thông tin đối tượng ra Log Console khi cần debug
    @Override
    public String toString() {
        return "Product{id=" + id + ", name='" + name + "', price=" + price +
                ", sku='" + sku + "', createdAt=" + createdAt + "}";
    }
}