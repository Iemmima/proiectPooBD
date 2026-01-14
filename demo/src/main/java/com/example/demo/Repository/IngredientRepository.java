package com.example.demo.Repository;

import com.example.demo.Entity.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {

    @Query("SELECT i FROM Ingredient i WHERE LOWER(i.ingredient) LIKE '%e%' ORDER BY i.ingredient ASC")
    List<Ingredient> q703b();

    @Query(value = "CALL ingrediente_cu_litera(:litera)", nativeQuery = true)
    List<Object[]> ingredienteCuLitera(@Param("litera") String litera);

    // pentru vizualizare tabela ingredient
    @Query(value = "SELECT * FROM ingredient ORDER BY ingred_id", nativeQuery = true)
    List<Object[]> findAllRaw();
}
