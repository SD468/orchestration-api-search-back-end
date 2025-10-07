package com.userapi.model;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Embeddable
public class Hair {
    @NotBlank
    @Size(max = 20)
    private String color;
    @NotBlank
    @Size(max = 20)
    private String type;
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}
