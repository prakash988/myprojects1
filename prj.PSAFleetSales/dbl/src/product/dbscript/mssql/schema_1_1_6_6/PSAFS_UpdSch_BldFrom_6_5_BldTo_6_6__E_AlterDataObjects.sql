/*
  Alter database objects

  (c) 2018 Baader Computer, Roman Kunovsky

*/



ALTER TABLE lca_car_model_set_item DROP CONSTRAINT pk_lca_car_model_set_item
go

ALTER TABLE lca_car_model_set_item ALTER COLUMN car_model_set_item_id Int NOT NULL
go

ALTER TABLE lca_car_model_set_item ADD CONSTRAINT pk_lca_car_model_set_item PRIMARY KEY (car_model_set_item_id)
go
