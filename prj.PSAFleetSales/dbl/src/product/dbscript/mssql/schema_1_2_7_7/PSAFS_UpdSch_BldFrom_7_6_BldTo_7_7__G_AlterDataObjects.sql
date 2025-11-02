/*
  Alter database objects

  (c) 2019 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lca_car_model ADD is_update_enabled Bit NULL
go

begin transaction
go

update lca_car_model
set is_update_enabled = 1;

commit
go

ALTER TABLE lca_car_model ALTER COLUMN is_update_enabled Bit NOT NULL
go


