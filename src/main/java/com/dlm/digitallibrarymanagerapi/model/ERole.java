package com.dlm.digitallibrarymanagerapi.model;

public enum ERole {
    ROLE_USER, // Leitor comum
    ROLE_LIBRARIAN, // Bibliotecário (CRUD de livros e empréstimos)
    ROLE_ADMIN // Administrador do sistema
}