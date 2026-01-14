package com.example.demo.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class SetIngredienteId implements Serializable {

    @Column(name = "reteta_id")
    private Long retetaId;

    @Column(name = "ingred_id")
    private Long ingredId;

    public SetIngredienteId() {}

    public SetIngredienteId(Long retetaId, Long ingredId) {
        this.retetaId = retetaId;
        this.ingredId = ingredId;
    }

    public Long getRetetaId() {
        return retetaId;
    }

    public void setRetetaId(Long retetaId) {
        this.retetaId = retetaId;
    }

    public Long getIngredId() {
        return ingredId;
    }

    public void setIngredId(Long ingredId) {
        this.ingredId = ingredId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SetIngredienteId that)) return false;
        return Objects.equals(retetaId, that.retetaId) && Objects.equals(ingredId, that.ingredId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(retetaId, ingredId);
    }
}
