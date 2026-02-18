package spring.dto.Client;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ClientRequestDto {

    @NotBlank(message = "Documento é obrigatório")
    @Size(min = 14, max = 14)
    private String document;

    @NotBlank(message = "Email não pode ser vazio")
    @Email(message = "Email obrigatorio")
    private String email;

    @NotBlank(message = "Senha é obrigatoria")
    @Size(min = 8, message = "Senha deve ter no mínimo 8 caracteres")
    private String password;

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}
