-- ====== CATEGORII ======
INSERT IGNORE INTO categorie (categ_id, tip) VALUES
(1, 'fel principal'),
(2, 'salata'),
(3, 'desert'),
(4, 'supa');

-- ====== INGREDIENTE ======
INSERT IGNORE INTO ingredient (ingred_id, ingredient) VALUES
(1, 'rosie'),
(2, 'ceapa'),
(3, 'usturoi'),
(4, 'morcov'),
(5, 'ardei'),
(6, 'apa'),
(7, 'cartof'),
(8, 'ulei'),
(9, 'sare'),
(10, 'piper'),
(11, 'patrunjel');

-- ====== RETETE ======
INSERT IGNORE INTO reteta
(reteta_id, nume, descriere, categ_id, vegetariana, timp_preparare, portii, autor) VALUES
(1, 'Tocanita de legume', 'Toc de legume cu usturoi.', 1, 'D', 40, 3, 'Ana'),
(2, 'Tocanita de pui', 'Toc cu carne si usturoi.', 1, 'N', 50, 4, 'Paul'),
(3, 'Salata de ceapa', 'Ceapa cu sare si ulei.', 2, 'D', 5, 2, 'Ioana'),
(4, 'Supa de morcovi', 'Fierbi morcovii si asezonezi.', 4, 'D', 30, 3, 'Elena'),
(5, 'Piure de cartofi', 'Cartofi fierti pasati.', 1, 'D', 35, 2, 'Mara'),
(6, 'Desert cu rosii', 'Reteta experimentala.', 3, 'D', 10, 1, 'Dana');

-- ====== SET_INGREDIENTE ======
INSERT IGNORE INTO set_ingrediente VALUES
-- Tocanita de legume
(1, 2, 200, 'gr', NULL),
(1, 3, 5, 'buc', NULL),
(1, 5, 150, 'gr', NULL),

-- Tocanita de pui
(2, 2, 100, 'gr', NULL),
(2, 3, 1, 'buc', NULL),

-- Salata de ceapa (500 gr ceapa)
(3, 2, 500, 'gr', NULL),
(3, 8, 10, 'ml', NULL),

-- Supa de morcovi
(4, 6, 1000, 'ml', NULL),
(4, 4, 300, 'gr', NULL),
(4, 2, 100, 'gr', NULL),

-- Piure cartofi
(5, 7, 600, 'gr', NULL),
(5, 9, 1, 'buc', NULL),

-- Desert cu rosii
(6, 1, 200, 'gr', NULL),
(6, 8, 5, 'ml', NULL);
