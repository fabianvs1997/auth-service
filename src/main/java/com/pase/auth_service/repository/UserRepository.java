package com.pase.auth_service.repository;

import com.pase.auth_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * Acceso a datos de la entidad {@link User} mediante Spring Data JPA.
 */
@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    /**
     * Busca un usuario por correo, sin distinguir mayúsculas de minúsculas.
     *
     * @param email correo electrónico
     * @return el usuario, si existe
     */
    Optional<User> findByEmailIgnoreCase(String email);

    /**
     * Indica si ya existe un usuario con ese correo, sin distinguir mayúsculas de minúsculas.
     *
     * @param email correo electrónico a comprobar
     * @return {@code true} si ya existe
     */
    boolean existsByEmailIgnoreCase(String email);
}
