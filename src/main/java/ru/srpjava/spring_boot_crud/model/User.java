package ru.srpjava.spring_boot_crud.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.Length;

@Entity
@Table(name = "users311")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Имя обязательно для заполнения")
    @Pattern(regexp = "^[a-zA-Zа-яА-ЯёЁ\\s\\-]+$",
            message = "Имя может содержать только буквы, пробелы и дефисы")
    @Length(min = 2, max = 50,
            message = "Имя должно содержать от 2 до 50 символов")
    @Column(name = "name", nullable = false)
    private String name;

    @NotBlank(message = "Фамилия обязательна для заполнения")
    @Pattern(regexp = "^[a-zA-Zа-яА-ЯёЁ\\s\\-]+$",
            message = "Фамилия может содержать только буквы, пробелы и дефисы")
    @Length(min = 2, max = 50,
            message = "Фамилия должна содержать от 2 до 50 символов")
    @Column(name = "lastname", nullable = false)
    private String lastname;

    @NotNull(message = "Год регистрации обязателен для заполнения")
    @Min(value = 2000, message = "Год регистрации должен быть не менее 2000")
    @Max(value = 2025, message = "Год регистрации должен быть не более 2025")
    @Column(name = "year_of_registration")
    private Integer yearOfRegistration;

    public User() {
    }

    public User(String name, String lastname, Integer yearOfRegistration) {
        this.name = name;
        this.lastname = lastname;
        this.yearOfRegistration = yearOfRegistration;
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getLastname() {
        return lastname;
    }
    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public Integer getYearOfRegistration() {
        return yearOfRegistration;
    }
    public void setYearOfRegistration(Integer yearOfRegistration) {
        this.yearOfRegistration = yearOfRegistration;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", lastname='" + lastname + '\'' +
                ", yearOfRegistration=" + yearOfRegistration +
                '}';
    }
}

