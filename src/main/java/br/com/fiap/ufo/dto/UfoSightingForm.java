package br.com.fiap.ufo.dto;

import br.com.fiap.ufo.model.Shape;
import br.com.fiap.ufo.model.UfoSighting;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

public class UfoSightingForm {

    @NotBlank
    @Size(max = 255)
    private String location;

    @NotNull
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime sightedAt;

    @NotBlank
    @Size(max = 100)
    private String color;

    @NotNull
    private Shape shape;

    @NotNull
    @Positive
    private Integer quantity;

    // getters/setters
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

    public UfoSighting toEntity() {
        UfoSighting e = new UfoSighting();
        e.setLocation(this.location);
        e.setSightedAt(this.sightedAt);
        e.setColor(this.color);
        e.setShape(this.shape);
        e.setQuantity(this.quantity);
        return e;
    }
}
