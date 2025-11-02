/*
  Alter Objects

  (c) 2018 Baader Computer, Roman Kunovsky

*/


SET QUOTED_IDENTIFIER ON
go 


ALTER TABLE eca_external_car DROP CONSTRAINT ak_eca_external_car_1
go


ALTER TABLE eca_external_car ALTER COLUMN order_number Varchar(6) NOT NULL
go


ALTER TABLE eca_external_car ADD CONSTRAINT ak_eca_external_car_1 UNIQUE (mandant_id, order_number)
go




ALTER TABLE dca_car_bonus_application ALTER COLUMN order_number Varchar(6) NULL
go
