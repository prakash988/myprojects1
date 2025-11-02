/*
  Alter database objects

  (c) 2016 Baader Computer, Roman Kunovsky

*/



ALTER TABLE dsy_dealer ALTER COLUMN sales_area_id Int NULL
go


CREATE UNIQUE INDEX uidx_eca_external_car_2 ON eca_external_car (mandant_id, production_order_number)
 WHERE production_order_number is not null
go
