package com.example.productapi.dto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class ProductRequestDTO {

    @NotBlank(message = "Nazwa nie może być pusta")
    private String name;

    @Min(value = 0, message = "Cena musi być większa lub równa 0")
    private Double price;

    @Min(value = 0, message = "Ilość musi być większa lub równa 0")
    private Integer quantity;

    public ProductRequestDTO() {
    }

    public ProductRequestDTO(String name, Double price, Integer quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public Double getPrice() {
        return price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}