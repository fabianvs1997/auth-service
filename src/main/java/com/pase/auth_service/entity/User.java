package com.pase.auth_service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/**
 * Entidad JPA que representa a un usuario registrado, mapeada a la tabla {@code users}.
 *
 * <p>La contraseña se guarda siempre como hash BCrypt, nunca en claro.
 * La igualdad se basa en el {@code id}: dos instancias sin persistir nunca son iguales.
 */
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 255)
    private String email;

    @Column(name = "password_hash", nullable = false, length = 100)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    /** Constructor sin argumentos requerido por JPA. No usar directamente. */
    protected User() {
        // requerido por JPA
    }

    /**
     * Crea un usuario nuevo, todavía sin {@code id} (se genera al persistirlo).
     *
     * @param email        correo electrónico, único en el sistema (se guarda en minúsculas)
     * @param passwordHash hash BCrypt de la contraseña
     * @param role         rol del usuario
     */
    public User(String email, String passwordHash, Role role) {
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    @PrePersist
    void prePersist() {
        if (createdAt == null) {
            createdAt = Instant.now();
        }
    }

    /** @return el identificador del usuario, o {@code null} si aún no se ha persistido */
    public UUID getId() {
        return id;
    }

    /** @return el correo electrónico del usuario */
    public String getEmail() {
        return email;
    }

    /** @param email el correo electrónico del usuario */
    public void setEmail(String email) {
        this.email = email;
    }

    /** @return el hash BCrypt de la contraseña */
    public String getPasswordHash() {
        return passwordHash;
    }

    /** @param passwordHash el hash BCrypt de la contraseña */
    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    /** @return el rol del usuario */
    public Role getRole() {
        return role;
    }

    /** @param role el rol del usuario */
    public void setRole(Role role) {
        this.role = role;
    }

    /** @return el instante de creación, o {@code null} si aún no se ha persistido */
    public Instant getCreatedAt() {
        return createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User other)) return false;
        return id != null && Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
