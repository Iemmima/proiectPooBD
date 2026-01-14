package com.example.demo.Repository;

import com.example.demo.Entity.Reteta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RetetaRepository extends JpaRepository<Reteta, Long> {

    @Query("SELECT r FROM Reteta r WHERE r.vegetariana = 'D' ORDER BY r.timpPreparare DESC, r.nume ASC")
    List<Reteta> q703a();

    // pentru vizualizare tabela reteta
    @Query(value = "SELECT * FROM reteta ORDER BY reteta_id", nativeQuery = true)
    List<Object[]> findAllRaw();
}
