-- procedures.sql
DROP PROCEDURE IF EXISTS ingrediente_cu_litera;

DELIMITER $$

CREATE PROCEDURE ingrediente_cu_litera(IN p_litera VARCHAR(10))
BEGIN
SELECT i.ingred_id, i.ingredient
FROM ingredient i
WHERE LOWER(i.ingredient) LIKE CONCAT('%', LOWER(p_litera), '%')
ORDER BY i.ingredient;
END$$

DELIMITER ;
