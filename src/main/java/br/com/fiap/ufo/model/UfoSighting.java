package br.com.fiap.ufo.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;

@Entity
@Table(name = "ufo_sighting")
public class UfoSighting {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length=255)
    private String location;

    @Column(name="sighted-at", nullable=false)
    private LocalDateTime sightedAt;

    @Column(nullable=false, length=100)
    private String color;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=20)
    private Shape shape;

    @Column(nullable=false)
    private Integer quantity;

    @Column(name="created_at", nullable=false)
    private LocalDateTime createdAt = LocalDateTime.now();

    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public LocalDateTime getSightedAt() { return sightedAt; }
    public void setSightedAt(LocalDateTime sightedAt) { this.sightedAt = sightedAt; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public Shape getShape() { return shape; }
    public void setShape(Shape shape) { this.shape = shape; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
