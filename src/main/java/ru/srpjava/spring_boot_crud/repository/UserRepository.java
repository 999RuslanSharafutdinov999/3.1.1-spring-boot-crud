package ru.srpjava.spring_boot_crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.srpjava.spring_boot_crud.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
