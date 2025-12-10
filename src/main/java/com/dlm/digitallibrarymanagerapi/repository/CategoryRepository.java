package com.dlm.digitallibrarymanagerapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dlm.digitallibrarymanagerapi.model.Category;
public interface CategoryRepository extends JpaRepository<Category, Long> {  
} 