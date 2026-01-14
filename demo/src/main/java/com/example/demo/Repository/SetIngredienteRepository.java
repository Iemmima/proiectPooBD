package com.example.demo.Repository;

import com.example.demo.Entity.SetIngrediente;
import com.example.demo.Entity.SetIngredienteId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SetIngredienteRepository extends JpaRepository<SetIngrediente, SetIngredienteId> {

    @Query("""
        SELECT r.nume AS nume, r.descriere AS descriere, c.tip AS tip
        FROM SetIngrediente s
        JOIN s.reteta r
        JOIN r.categorie c
        JOIN s.ingredient i
        WHERE s.cantitate = 500 AND s.um = 'gr' AND LOWER(i.ingredient) = 'ceapa'
    """)
    List<Q704aRow> q704a();

    @Query(value = """
    SELECT DISTINCT
           i1.ingred_id AS ingredId1,
           i1.ingredient AS ingred1,
           i2.ingred_id AS ingredId2,
           i2.ingredient AS ingred2,
           s1.cantitate AS cantitate,
           s1.um AS um
    FROM set_ingrediente s1
    JOIN set_ingrediente s2
      ON s1.cantitate = s2.cantitate
     AND s1.um = s2.um
     AND s1.reteta_id <> s2.reteta_id
     AND s1.ingred_id < s2.ingred_id
    JOIN ingredient i1 ON i1.ingred_id = s1.ingred_id
    JOIN ingredient i2 ON i2.ingred_id = s2.ingred_id
""", nativeQuery = true)
    List<Object[]> q704b();

    // 07.05 a
    @Query(value = """
    SELECT r.nume AS nume,
           r.descriere AS descriere,
           r.timp_preparare AS timpPreparare
    FROM reteta r
    WHERE r.vegetariana = 'D'
      AND r.timp_preparare >= ALL (
          SELECT r2.timp_preparare
          FROM reteta r2
          WHERE r2.vegetariana = 'D'
      )
""", nativeQuery = true)
    List<Q705aRow> q705a();

    // 07.05 b
    @Query(value = """
    SELECT r.nume AS nume,
           r.descriere AS descriere,
           r.timp_preparare AS timpPreparare,
           r.portii AS portii,
           r.autor AS autor
    FROM reteta r
    JOIN set_ingrediente s ON s.reteta_id = r.reteta_id
    JOIN ingredient i ON i.ingred_id = s.ingred_id
    WHERE LOWER(i.ingredient) = 'usturoi'
      AND s.um = 'buc'
      AND s.cantitate >
          (SELECT s2.cantitate
           FROM reteta r2
           JOIN set_ingrediente s2 ON s2.reteta_id = r2.reteta_id
           JOIN ingredient i2 ON i2.ingred_id = s2.ingred_id
           WHERE r2.nume = 'Tocanita de pui'
             AND LOWER(i2.ingredient) = 'usturoi'
             AND s2.um = 'buc'
           LIMIT 1)
""", nativeQuery = true)
    List<Q705bRow> q705b();

    // 07.06 a
    @Query(value = """
    SELECT c.tip,
           MIN(r.timp_preparare),
           AVG(r.timp_preparare),
           MAX(r.timp_preparare)
    FROM reteta r
    JOIN categorie c ON c.categ_id = r.categ_id
    GROUP BY c.tip
""", nativeQuery = true)
    List<Object[]> q706a();

    // 07.06 b
    @Query(value = """
    SELECT AVG(s.cantitate)
    FROM reteta r
    JOIN set_ingrediente s ON s.reteta_id = r.reteta_id
    JOIN ingredient i ON i.ingred_id = s.ingred_id
    WHERE LOWER(i.ingredient) = 'usturoi'
      AND LOWER(r.nume) LIKE '%toc%'
""", nativeQuery = true)
    Double q706b();

    // pentru vizualizare tabela set_ingrediente
    @Query(value = "SELECT * FROM set_ingrediente ORDER BY reteta_id, ingred_id", nativeQuery = true)
    List<Object[]> findAllRaw();
}
