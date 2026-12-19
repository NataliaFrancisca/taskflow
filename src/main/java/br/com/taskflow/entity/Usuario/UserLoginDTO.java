package br.com.taskflow.entity.Usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserLoginDTO(
        @NotBlank
        @Email(message = "email should be correct.")
        String email,

        @NotBlank
        @Size(min = 6, max = 36, message = "the field password is 36 characters")
        String password
) {
}
