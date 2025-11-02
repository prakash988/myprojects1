/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_request DROP CONSTRAINT protocol_request_state_check;

ALTER TABLE dpr_protocol_request ADD CONSTRAINT protocol_request_state_check CHECK (protocol_request_state in ('C', 'I', 'W', 'A', 'R'));
