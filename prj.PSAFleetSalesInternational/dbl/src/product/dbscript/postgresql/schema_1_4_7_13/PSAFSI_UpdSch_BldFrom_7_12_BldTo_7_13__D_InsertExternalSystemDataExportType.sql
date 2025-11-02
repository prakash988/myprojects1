/*
  Updates the external system data export types

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_external_system_log DROP CONSTRAINT external_system_data_export_type_check;

ALTER TABLE dsy_external_system_log ADD CONSTRAINT external_system_data_export_type_check CHECK (data_export_type in ('ECBA', 'EAS', 'EASAP', 'ESB', 'PF', 'RE', 'IFDB', 'SDH', 'BD', 'FT'));