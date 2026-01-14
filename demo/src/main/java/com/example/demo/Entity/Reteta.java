package com.example.demo.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "reteta")
public class Reteta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reteta_id")
    private Long id;

    @Column(name = "nume", nullable = false, length = 100)
    private String nume;

    @Column(name = "descriere", columnDefinition = "TEXT")
    private String descriere;

    @Column(name = "vegetariana", nullable = false)
    private String vegetariana; // 'D' sau 'N'

    @Column(name = "timp_preparare", nullable = false)
    private Integer timpPreparare;

    @Column(name = "portii", nullable = false)
    private Integer portii;

    @Column(name = "autor")
    private String autor;

    // relatie MANY-TO-ONE cu Categorie
    @ManyToOne
    @JoinColumn(name = "categ_id")
    private Categorie categorie;

    // getters & setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getDescriere() {
        return descriere;
    }

    public void setDescriere(String descriere) {
        this.descriere = descriere;
    }

    public String getVegetariana() {
        return vegetariana;
    }

    public void setVegetariana(String vegetariana) {
        this.vegetariana = vegetariana;
    }

    public Integer getTimpPreparare() {
        return timpPreparare;
    }

    public void setTimpPreparare(Integer timpPreparare) {
        this.timpPreparare = timpPreparare;
    }

    public Integer getPortii() {
        return portii;
    }

    public void setPortii(Integer portii) {
        this.portii = portii;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }
}
