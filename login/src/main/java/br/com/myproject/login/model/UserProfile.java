package br.com.myproject.login.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="user_profile")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class UserProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String cpf;
    private String gender;

    @OneToOne
    @JoinColumn(name = "auth_user_id")
    private AuthUser authUser;

    public UserProfile(DataRegister data) {
        this.name = data.name();
        this.cpf = data.cpf();
        this.gender = data.gender();
    }
}
