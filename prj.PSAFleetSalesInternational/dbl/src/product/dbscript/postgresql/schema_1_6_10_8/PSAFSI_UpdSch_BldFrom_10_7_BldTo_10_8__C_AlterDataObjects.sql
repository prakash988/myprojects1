/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lca_car_model_attribute DROP CONSTRAINT car_model_attribute_type_check;
ALTER TABLE lca_car_model_attribute ADD CONSTRAINT car_model_attribute_type_check CHECK (attribute_type in ('L', 'B', 'D', 'E', 'G', 'O', 'C', 'M', 'F', 'U', 'X', 'V', 'Y', 'S', 'P'));

ALTER TABLE lca_car_model_attribute_history DROP CONSTRAINT car_model_attribute_type_check;
ALTER TABLE lca_car_model_attribute_history ADD CONSTRAINT car_model_attribute_type_check CHECK (attribute_type in ('L', 'B', 'D', 'E', 'G', 'O', 'C', 'M', 'F', 'U', 'X', 'V', 'Y', 'S', 'P'));
