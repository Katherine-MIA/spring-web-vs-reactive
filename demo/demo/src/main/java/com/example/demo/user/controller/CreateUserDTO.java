package com.example.demo.user.controller;

import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Setter
@Getter
@Builder
public class CreateUserDTO {
    @NonNull
    private String name;
    @NonNull
    private String email;
}
