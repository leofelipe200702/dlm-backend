package com.dlm.digitallibrarymanagerapi.controller;

import com.dlm.digitallibrarymanagerapi.model.Category;
import com.dlm.digitallibrarymanagerapi.payload.request.CategoryRequest;
import com.dlm.digitallibrarymanagerapi.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/management/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // Acesso Público: Qualquer usuário logado pode listar categorias
    @GetMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('LIBRARIAN') or hasRole('USER')")
    public List<Category> getAllCategories() {
        return categoryService.findAll();
    }

    // Apenas ADMIN ou LIBRARIAN podem adicionar/salvar
    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('LIBRARIAN')")
    public Category createCategory(@RequestBody CategoryRequest categoryRequest) {
        Category category = new Category();
        category.setName(categoryRequest.getName());
        return categoryService.save(category);
    }

    // Apenas ADMIN ou LIBRARIAN podem atualizar
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('LIBRARIAN')")
    public ResponseEntity<Category> updateCategory(@PathVariable Long id,
            @RequestBody CategoryRequest categoryRequest) { // <-- NOVO DTO
        return categoryService.findById(id)
                .map(category -> {
                    category.setName(categoryRequest.getName()); // Usando o DTO
                    return ResponseEntity.ok(categoryService.save(category));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Apenas ADMIN pode deletar
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteCategory(@PathVariable Long id) {
        return categoryService.findById(id)
                .map(category -> {
                    categoryService.deleteById(id);
                    return ResponseEntity.ok().build();
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}