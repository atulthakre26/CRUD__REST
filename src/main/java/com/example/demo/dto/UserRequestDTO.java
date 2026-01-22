package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import javax.lang.model.element.Name;

@Data
public class UserRequestDTO {

    @NotBlank
    private String name;

    @NotBlank
    private String email;

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }
}
