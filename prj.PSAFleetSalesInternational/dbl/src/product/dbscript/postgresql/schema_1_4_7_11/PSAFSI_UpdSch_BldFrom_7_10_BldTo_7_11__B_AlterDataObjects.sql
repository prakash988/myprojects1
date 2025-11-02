/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_request DROP CONSTRAINT protocol_request_state_check;
ALTER TABLE dpr_protocol_request ADD CONSTRAINT protocol_request_state_check CHECK (protocol_request_state in ('C', 'I', 'W', 'F', 'P', 'D', 'A', 'R'));


ALTER TABLE dpr_protocol DROP CONSTRAINT protocol_state_check;
ALTER TABLE dpr_protocol ADD CONSTRAINT protocol_state_check CHECK (protocol_state in ('P', 'B', 'W', 'O', 'D', 'L', 'A', 'E', 'F', 'C'));

ALTER TABLE dpr_protocol_history DROP CONSTRAINT protocol_state_check;
ALTER TABLE dpr_protocol_history ADD CONSTRAINT protocol_state_check CHECK (protocol_state in ('P', 'B', 'W', 'O', 'D', 'L', 'A', 'E', 'F', 'C'));



ALTER TABLE dpr_protocol_request ADD current_protocol_financing_type Character(1)
        CONSTRAINT current_protocol_financing_type_check CHECK (current_protocol_financing_type in ('C', 'N', 'F'));
ALTER TABLE dpr_protocol_request ADD protocol_financing_type Character(1)
        CONSTRAINT protocol_financing_type_check CHECK (protocol_financing_type in ('C', 'N', 'F'));
		
ALTER TABLE dpr_protocol_request DROP CONSTRAINT check_dpr_protocol_request_4;

begin transaction;

update dpr_protocol_request
set current_protocol_financing_type = (select p.financing_type from dpr_protocol p where p.protocol_id = dpr_protocol_request.protocol_id),
    protocol_financing_type = (select p.financing_type from dpr_protocol p where p.protocol_id = dpr_protocol_request.protocol_id)
where is_protocol_data_supported = true;

commit;

ALTER TABLE dpr_protocol_request ADD CONSTRAINT check_dpr_protocol_request_4 CHECK ((is_protocol_data_supported = false and 
 current_protocol_valid_since is null and current_protocol_valid_until is null and
 current_protocol_financing_type is null and current_protocol_comment is null and
 protocol_valid_since is null and protocol_valid_until is null and
 protocol_financing_type is null and protocol_comment is null and 
 is_protocol_data_changed = false) or
(is_protocol_data_supported = true and 
 current_protocol_valid_since is not null and current_protocol_valid_until is not null and
 current_protocol_financing_type is not null and
 protocol_valid_since is not null and protocol_valid_until is not null and
 protocol_financing_type is not null)
 );
	
