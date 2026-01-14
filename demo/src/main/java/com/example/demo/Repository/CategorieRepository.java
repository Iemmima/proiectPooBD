package com.example.demo.Repository;

import com.example.demo.Entity.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CategorieRepository extends JpaRepository<Categorie, Long> {

    // pentru vizualizare tabela categorie
    @Query(value = "SELECT * FROM categorie ORDER BY categ_id", nativeQuery = true)
    List<Object[]> findAllRaw();
}
