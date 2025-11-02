/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dpr_protocol DROP CONSTRAINT protocol_financing_type_check;
ALTER TABLE dpr_protocol ADD CONSTRAINT protocol_financing_type_check CHECK (financing_type in ('C', 'N', 'F'));

ALTER TABLE dpr_protocol_history DROP CONSTRAINT protocol_financing_type_check;
ALTER TABLE dpr_protocol_history ADD CONSTRAINT protocol_financing_type_check CHECK (financing_type in ('C', 'N', 'F'));

ALTER TABLE dpr_protocol_request_solicitation DROP CONSTRAINT protocol_financing_type_check;
ALTER TABLE dpr_protocol_request_solicitation ADD CONSTRAINT protocol_financing_type_check CHECK (financing_type in ('C', 'N', 'F'));

