package com.demo.thuchanh2804.model.entity;

import com.demo.thuchanh2804.validator.ValidYear;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "books")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tiêu đề không được để trống")
    @Size(min = 5, max = 150, message = "Tiêu đề từ 5 đến 150 ký tự")
    private String title;

    @NotBlank(message = "Tác giả không được để trống")
    @Size(min = 2, max = 100, message = "Tác giả từ 2 đến 100 ký tự")
    private String author;

    @NotBlank(message = "ISBN không được để trống")
    @Pattern(regexp = "\\d{13}", message = "ISBN phải đúng 13 chữ số")
    @Column(unique = true)
    private String isbn;

    @NotNull(message = "Năm xuất bản không được trống")
    @Min(value = 1900, message = "Năm phải từ 1900")
    @Max(value = 2026, message = "Năm không hợp lệ")
    @ValidYear
    private Integer publicationYear;

    @NotNull(message = "Giá không được để trống")
    @DecimalMin(value = "1000", message = "Giá tối thiểu 1000")
    @DecimalMax(value = "1000000", message = "Giá tối đa 1000000")
    private Double price;

}
