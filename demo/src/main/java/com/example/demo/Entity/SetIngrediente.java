package com.example.demo.Entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "set_ingrediente")
public class SetIngrediente {

    @EmbeddedId
    private SetIngredienteId id;

    @ManyToOne
    @MapsId("retetaId")
    @JoinColumn(name = "reteta_id")
    private Reteta reteta;

    @ManyToOne
    @MapsId("ingredId")
    @JoinColumn(name = "ingred_id")
    private Ingredient ingredient;

    @Column(name = "cantitate", nullable = false)
    private BigDecimal cantitate;

    @Column(name = "um", nullable = false, length = 20)
    private String um;

    @Column(name = "comentarii", length = 255)
    private String comentarii;

    public SetIngredienteId getId() {
        return id;
    }

    public void setId(SetIngredienteId id) {
        this.id = id;
    }

    public Reteta getReteta() {
        return reteta;
    }

    public void setReteta(Reteta reteta) {
        this.reteta = reteta;
    }

    public Ingredient getIngredient() {
        return ingredient;
    }

    public void setIngredient(Ingredient ingredient) {
        this.ingredient = ingredient;
    }

    public BigDecimal getCantitate() {
        return cantitate;
    }

    public void setCantitate(BigDecimal cantitate) {
        this.cantitate = cantitate;
    }

    public String getUm() {
        return um;
    }

    public void setUm(String um) {
        this.um = um;
    }

    public String getComentarii() {
        return comentarii;
    }

    public void setComentarii(String comentarii) {
        this.comentarii = comentarii;
    }
}
