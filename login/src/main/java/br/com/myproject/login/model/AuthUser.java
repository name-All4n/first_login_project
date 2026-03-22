package br.com.myproject.login.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Table(name="auth_user")
@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class AuthUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long  id;
    private String email;
    private String password;
    private boolean active;

    @OneToOne(mappedBy = "authUser")
    private UserProfile profile;

    public AuthUser(DataRegister data) {
        this.email = data.email();
        this.password = data.password();
        this.active = true;
    }

    public AuthUser(String email, String password) {
        this.email = email;
        this.password = password; // Aqui você passará a senha já criptografada
        this.active = true;
    }
}
