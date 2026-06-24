package com.interviewlab.backend.document;

import com.interviewlab.backend.domain.UserRole;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

// MongoDB salva documentos BSON/JSON-like, por isso o nome Document.
// Em JPA/banco relacional voce costuma ver @Entity; em APIs voce costuma ver DTO.
// Document/Entity representa persistencia interna. DTO representa contrato de entrada/saida da API.
// Para continuar o fluxo: veja UserController -> UserService -> UserRepository.
@Document(collection = "users")
public class UserDocument {
    @Id
    private String id;
    private String name;

    @Indexed(unique = true)
    private String email;
    private UserRole role;

    public UserDocument() {
    }

    public UserDocument(String name, String email, UserRole role) {
        this.name = name;
        this.email = email;
        this.role = role;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }
}
