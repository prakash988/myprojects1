/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/

ALTER TABLE eca_external_car ADD ignore_dealer Bit NULL
go

begin transaction
go

update eca_external_car
set ignore_dealer = 0
go

commit
go

ALTER TABLE eca_external_car ALTER COLUMN ignore_dealer Bit NOT NULL
go

