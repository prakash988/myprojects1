/*
  Alter database objects

  (c) 2019 Baader Computer, Roman Kunovsky

*/


ALTER TABLE lca_car_model DROP CONSTRAINT ak_lca_car_model_2
go



ALTER TABLE lca_car_model DROP CONSTRAINT car_model_type_check
go

ALTER TABLE lca_car_model ADD CONSTRAINT car_model_type_check CHECK (car_model_type in ('I', 'M', 'B', 'C'))
go

ALTER TABLE lca_car_model_set DROP CONSTRAINT car_model_set_type_check
go

ALTER TABLE lca_car_model_set ADD CONSTRAINT car_model_set_type_check CHECK (car_model_set_type in ('I', 'M', 'B', 'C'))
go

ALTER TABLE dca_car_model_number_sequence DROP CONSTRAINT car_model_type_check_2
go

ALTER TABLE dca_car_model_number_sequence ADD CONSTRAINT car_model_type_check_2 CHECK (car_model_type in ('I', 'M', 'B', 'C'))
go



