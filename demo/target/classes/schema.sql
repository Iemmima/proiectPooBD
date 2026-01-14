DROP TABLE IF EXISTS set_ingrediente;
DROP TABLE IF EXISTS reteta;
DROP TABLE IF EXISTS ingredient;
DROP TABLE IF EXISTS categorie;

CREATE TABLE categorie (
                           categ_id INT AUTO_INCREMENT PRIMARY KEY,
                           tip ENUM('supa','fel principal','desert','salata') NOT NULL
);

CREATE TABLE reteta (
                        reteta_id INT AUTO_INCREMENT PRIMARY KEY,
                        nume VARCHAR(100) NOT NULL,
                        descriere TEXT,
                        categ_id INT NOT NULL,
                        vegetariana CHAR(1) NOT NULL,
                        timp_preparare INT NOT NULL,
                        portii INT NOT NULL,
                        autor VARCHAR(100),
                        CONSTRAINT fk_reteta_categ FOREIGN KEY (categ_id) REFERENCES categorie(categ_id)
);

CREATE TABLE ingredient (
                            ingred_id INT AUTO_INCREMENT PRIMARY KEY,
                            ingredient VARCHAR(100) NOT NULL
);

CREATE TABLE set_ingrediente (
                                 reteta_id INT NOT NULL,
                                 ingred_id INT NOT NULL,
                                 cantitate DECIMAL(10,2) NOT NULL,
                                 um VARCHAR(20) NOT NULL,
                                 comentarii VARCHAR(255),
                                 PRIMARY KEY (reteta_id, ingred_id),

    -- 07.02.b:
                                 CHECK (um <> 'buc' OR cantitate <= 25),

                                 CONSTRAINT fk_set_reteta FOREIGN KEY (reteta_id) REFERENCES reteta(reteta_id),
                                 CONSTRAINT fk_set_ingred FOREIGN KEY (ingred_id) REFERENCES ingredient(ingred_id)
);
