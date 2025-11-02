/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol DROP CONSTRAINT protocol_state_check;

ALTER TABLE dpr_protocol ADD CONSTRAINT protocol_state_check CHECK (protocol_state in ('P', 'R', 'B', 'W', 'K', 'U', 'L', 'A', 'E', 'F', 'C'));

ALTER TABLE dpr_protocol_history DROP CONSTRAINT protocol_state_check;

ALTER TABLE dpr_protocol_history ADD CONSTRAINT protocol_state_check CHECK (protocol_state in ('P', 'R', 'B', 'W', 'K', 'U', 'L', 'A', 'E', 'F', 'C'));

		
