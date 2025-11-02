/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_mass_operation DROP CONSTRAINT protocol_mass_operation_type_check;

ALTER TABLE dpr_protocol_mass_operation ADD CONSTRAINT protocol_mass_operation_type_check CHECK (operation_type in ('PC', 'CC', 'PU', 'AL', 'TP'));
