/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_authorization DROP CONSTRAINT protocol_authorization_level_check;

ALTER TABLE dpr_protocol_authorization ADD CONSTRAINT protocol_authorization_level_check CHECK (protocol_authorization_level in ('S', 'B', 'H', 'K', 'E', 'Z'));

