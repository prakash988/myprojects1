/*
  Alter database objects

  (c) 2018 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dca_car_model_number_sequence DROP CONSTRAINT ak_dca_car_model_number_sequence_1
go

ALTER TABLE dca_car_model_number_sequence ADD CONSTRAINT ak_dca_car_model_number_sequence_1 UNIQUE (mandant_id,car_model_type,year)
go


