/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE esy_fpc_vehicle_opt DROP COLUMN long_descr;
ALTER TABLE esy_fpc_vehicle_opt ADD COLUMN long_descr Character varying(1);

