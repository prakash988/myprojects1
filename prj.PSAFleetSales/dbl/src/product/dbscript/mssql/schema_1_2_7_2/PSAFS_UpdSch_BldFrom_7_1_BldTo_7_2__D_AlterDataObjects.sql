/*
  Alter database objects

  (c) 2019 Baader Computer, Roman Kunovsky

*/


SET QUOTED_IDENTIFIER ON
go 

CREATE UNIQUE INDEX uidx_eca_external_car_3 ON eca_external_car (mandant_id, sales_contract_number) WHERE sales_contract_number is not null
go