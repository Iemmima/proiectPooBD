-- alter_constraints.sql

-- 07.02.a: tip categorie limitat la valorile cerute
ALTER TABLE categorie
    MODIFY tip ENUM('supa','fel principal','desert','salata') NOT NULL;

-- 07.02.b: daca um='buc' atunci cantitate <= 25
ALTER TABLE set_ingrediente
    ADD CONSTRAINT chk_um_buc_cantitate
        CHECK (um <> 'buc' OR cantitate <= 25);
