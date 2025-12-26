package com.example.gestionemploye.controller.data;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class Create {
        @NotBlank(message = "firstname must be not null")
        @Size(min = 4 ,message = "firstname must be least 4 lenght")
        private String firstname;

        @NotBlank(message = "lastname must be not null")
        @Size(min = 4 ,message = "lastname must be least 4 lenght")
        private String lastname;

        @Email(message = "must be a email")
        private String email;


        @Size(min = 5 ,message = "password must be least 5 lenght")
        private  String password;

}
