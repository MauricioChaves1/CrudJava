package spring.dto.Client;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class ClientRequestUpdateDto {

    @NotBlank(message = "Email não pode ser vazio")
    @Email(message = "Email obrigatorio")
    private String email;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

}
