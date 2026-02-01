package domain;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table (name = "users")
public class User {

    @Id
    @GeneratedValue
    private Long id;

    @Column (nullable = false)
    private String name;

    @Column (nullable = false)
    private String email;

    @Column (nullable = false)
    private String password;


    @Column (nullable = false)
    private LocalDate birthday;

    private StatusSignUp statusSignUp;

    public Long getId() {
        return id;
    }

    @Enumerated(EnumType.STRING)
    public StatusSignUp getStatusSingUp() {
        return statusSignUp;
    }

    public void setStatusSingUp(StatusSignUp statusSignUp) {
        this.statusSignUp = statusSignUp;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
