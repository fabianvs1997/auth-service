package com.pase.auth_service.entity;

/**
 * Roles de usuario. El nombre se emite tal cual en el claim {@code role} del JWT
 * y los demás servicios lo convierten en la autoridad {@code ROLE_<rol>}.
 */
public enum Role {
    USER
}
