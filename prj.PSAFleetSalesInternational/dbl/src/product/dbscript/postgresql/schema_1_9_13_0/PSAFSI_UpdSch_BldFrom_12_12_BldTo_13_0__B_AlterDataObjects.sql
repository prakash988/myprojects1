/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dpr_protocol_mass_operation_market_mandant
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;

CREATE SEQUENCE s_dpr_protocol_modification_descriptor
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;

CREATE SEQUENCE s_dpr_protocol_modification_descriptor_trn
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;


ALTER TABLE dpr_protocol_mass_operation DROP CONSTRAINT protocol_mass_operation_type_check;
ALTER TABLE dpr_protocol_mass_operation DROP CONSTRAINT protocol_mass_operation_state_check;

ALTER TABLE dpr_protocol_mass_operation ADD market_id Integer;
ALTER TABLE dpr_protocol_mass_operation ALTER COLUMN protocol_base_condition_id DROP NOT NULL;

ALTER TABLE dpr_protocol_mass_operation ADD executed_by Integer;
ALTER TABLE dpr_protocol_mass_operation ADD executed_at Timestamp(3);

begin transaction;
  
update dpr_protocol_mass_operation  
set operation_state = 'E', executed_by = changed_by, executed_at = changed_at
where operation_state = 'A';

update dpr_protocol_mass_operation  
set operation_state = 'C'
where operation_state = 'R';

commit;

ALTER TABLE dpr_protocol_mass_operation ADD CONSTRAINT protocol_mass_operation_type_check CHECK (operation_type in ('PC', 'PR', 'PU', 'AL', 'TP'));
ALTER TABLE dpr_protocol_mass_operation ADD CONSTRAINT protocol_mass_operation_state_check CHECK (operation_state in ('I', 'P', 'R', 'X', 'E', 'C'));
																								  
ALTER TABLE dpr_protocol_mass_operation ADD CONSTRAINT check_dpr_protocol_mass_operation_1 CHECK ((market_id is not null and protocol_base_condition_id is null and operation_type in ('AL', 'TP')) or
(market_id is null and protocol_base_condition_id is not null and operation_type in ('PC', 'PR', 'PU')));

ALTER TABLE dpr_protocol_mass_operation ADD CONSTRAINT check_dpr_protocol_mass_operation_2 CHECK ((operation_type = 'PC') or
(document_id is null and operation_type <> 'PC'));

ALTER TABLE dpr_protocol_mass_operation ADD CONSTRAINT check_dpr_protocol_mass_operation_3 CHECK ((operation_state = 'E' and executed_by is not null and executed_at is not null) or
(operation_state <> 'E' and executed_by is null and executed_at is null));

CREATE INDEX idx_dpr_protocol_mass_operation_6 ON dpr_protocol_mass_operation (market_id);
CREATE INDEX idx_dpr_protocol_mass_operation_7 ON dpr_protocol_mass_operation (executed_by);



CREATE TABLE dpr_protocol_mass_operation_market_mandant
(
  protocol_mass_operation_market_mandant_id Integer NOT NULL,
  protocol_mass_operation_id Integer NOT NULL,
  market_mandant_id Integer NOT NULL,
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer
)
WITH (
  autovacuum_enabled=true)
;


CREATE INDEX idx_dpr_protocol_mass_operation_market_mandant_1 ON dpr_protocol_mass_operation_market_mandant (protocol_mass_operation_id)
;


CREATE INDEX idx_dpr_protocol_mass_operation_market_mandant_2 ON dpr_protocol_mass_operation_market_mandant (market_mandant_id)
;


ALTER TABLE dpr_protocol_mass_operation_market_mandant ADD CONSTRAINT pk_dpr_protocol_mass_operation_market_mandant PRIMARY KEY (protocol_mass_operation_market_mandant_id)
;


ALTER TABLE dpr_protocol_mass_operation_market_mandant ADD CONSTRAINT ak_dpr_protocol_mass_operation_market_mandant_1 UNIQUE (protocol_mass_operation_id,market_mandant_id)
;


CREATE TRIGGER ti_dpr_protocol_mass_operation_market_mandant
  BEFORE INSERT
  ON dpr_protocol_mass_operation_market_mandant
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dpr_protocol_mass_operation_market_mandant
  BEFORE UPDATE
  ON dpr_protocol_mass_operation_market_mandant
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;




CREATE TABLE dpr_protocol_modification_descriptor
(
  protocol_modification_descriptor_id Integer NOT NULL,
  protocol_mass_operation_id Integer NOT NULL,
  protocol_id Integer NOT NULL,
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer
)
WITH (
  autovacuum_enabled=true)
;


CREATE INDEX idx_dpr_protocol_modification_descriptor_1 ON dpr_protocol_modification_descriptor (protocol_mass_operation_id)
;


CREATE INDEX idx_dpr_protocol_modification_descriptor_2 ON dpr_protocol_modification_descriptor (protocol_id)
;


ALTER TABLE dpr_protocol_modification_descriptor ADD CONSTRAINT PK_dpr_protocol_modification_descriptor PRIMARY KEY (protocol_modification_descriptor_id)
;


ALTER TABLE dpr_protocol_modification_descriptor ADD CONSTRAINT ak_dpr_protocol_modification_descriptor_1 UNIQUE (protocol_mass_operation_id,protocol_id)
;


CREATE TRIGGER ti_dpr_protocol_modification_descriptor
  BEFORE INSERT
  ON dpr_protocol_modification_descriptor
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dpr_protocol_modification_descriptor
  BEFORE UPDATE
  ON dpr_protocol_modification_descriptor
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;




CREATE TABLE dpr_protocol_modification_descriptor_trn
(
  protocol_modification_descriptor_trn_id Integer NOT NULL,
  protocol_modification_descriptor_id Integer,
  protocol_mass_operation_id Integer,
  protocol_id Integer,
  transaction_id Integer NOT NULL,
  is_selected Boolean NOT NULL,
  original_change_date Timestamp(3),
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer,
  CONSTRAINT check_dpr_protocol_modification_descriptor_trn_1 CHECK ((protocol_modification_descriptor_id is not null and protocol_mass_operation_id is null and protocol_id is null) or
(protocol_modification_descriptor_id is null and protocol_mass_operation_id is not null and protocol_id is not null))
)
WITH (
  autovacuum_enabled=true)
;


CREATE INDEX idx_dpr_protocol_modification_descriptor_trn_1 ON dpr_protocol_modification_descriptor_trn (protocol_modification_descriptor_id)
;


CREATE INDEX idx_dpr_protocol_modification_descriptor_trn_2 ON dpr_protocol_modification_descriptor_trn (protocol_mass_operation_id)
;


CREATE INDEX idx_dpr_protocol_modification_descriptor_trn_3 ON dpr_protocol_modification_descriptor_trn (protocol_id)
;


CREATE INDEX idx_dpr_protocol_modification_descriptor_trn_4 ON dpr_protocol_modification_descriptor_trn (transaction_id)
;


ALTER TABLE dpr_protocol_modification_descriptor_trn ADD CONSTRAINT pk_dpr_protocol_modification_descriptor_trn PRIMARY KEY (protocol_modification_descriptor_trn_id)
;


CREATE TRIGGER ti_dpr_protocol_modification_descriptor_trn
  BEFORE INSERT
  ON dpr_protocol_modification_descriptor_trn
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dpr_protocol_modification_descriptor_trn
  BEFORE UPDATE
  ON dpr_protocol_modification_descriptor_trn
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;



DROP VIEW v_protocol_mass_operation_for_grid
;
CREATE VIEW v_protocol_mass_operation_for_grid AS
  select
    pmo.protocol_mass_operation_id as protocol_mass_operation_id,
    mk.market_id as market_id,
    mk.market_name as market_name,
    pbc.protocol_base_condition_id as protocol_base_condition_id,
    pbc.protocol_base_condition_name as protocol_base_condition_name,
    pmo.operation_type as operation_type, 
    pmo.operation_state as operation_state, 
    resolveDisplayName(osu.first_name, osu.last_name) as operation_state_changed_by_user_name,
    pmo.operation_state_changed_at as operation_state_changed_at,
    pmo.document_id as document_id,                                             
    0 as protocol_count,
    0 as protocol_with_errors_count,
    0 as protocol_with_warnings_count,
    resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
    pmo.created_at as created_at,
    resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
    pmo.changed_at as changed_at,
    resolveDisplayName(che.first_name, che.last_name) as executed_by_user_name,
    pmo.executed_at as executed_at
    
  from dpr_protocol_mass_operation pmo
       left outer join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = pmo.protocol_base_condition_id)
       left outer join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
       left outer join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)
       join lsy_market mk on (mk.market_id = coalesce(pmo.market_id, mm.market_id)) 
       join dsy_user osu on (osu.user_id = pmo.operation_state_changed_by)
       join dsy_user cru on (cru.user_id = pmo.created_by)
       join dsy_user chu on (chu.user_id = pmo.changed_by)
       left outer join dsy_user che on (che.user_id = pmo.executed_by)
  
  
;



ALTER TABLE dpr_protocol_mass_operation
  ADD CONSTRAINT rel_dpr_protocol_mass_operation_6
    FOREIGN KEY (market_id)
    REFERENCES lsy_market (market_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_mass_operation_market_mandant
  ADD CONSTRAINT rel_dpr_protocol_mass_operation_market_mandant_1
    FOREIGN KEY (protocol_mass_operation_id)
    REFERENCES dpr_protocol_mass_operation (protocol_mass_operation_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_mass_operation_market_mandant
  ADD CONSTRAINT rel_dpr_protocol_mass_operation_market_mandant_2
    FOREIGN KEY (market_mandant_id)
    REFERENCES lsy_market_mandant (market_mandant_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_modification_descriptor
  ADD CONSTRAINT rel_dpr_protocol_modification_descriptor_1
    FOREIGN KEY (protocol_mass_operation_id)
    REFERENCES dpr_protocol_mass_operation (protocol_mass_operation_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_modification_descriptor
  ADD CONSTRAINT rel_dpr_protocol_modification_descriptor_2
    FOREIGN KEY (protocol_id)
    REFERENCES dpr_protocol (protocol_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_mass_operation
  ADD CONSTRAINT rel_dpr_protocol_mass_operation_7
    FOREIGN KEY (executed_by)
    REFERENCES dsy_user (user_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_modification_descriptor_trn
  ADD CONSTRAINT rel_dpr_protocol_modification_descriptor_trn_1
    FOREIGN KEY (protocol_modification_descriptor_id)
    REFERENCES dpr_protocol_modification_descriptor (protocol_modification_descriptor_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_modification_descriptor_trn
  ADD CONSTRAINT rel_dpr_protocol_modification_descriptor_trn_2
    FOREIGN KEY (protocol_mass_operation_id)
    REFERENCES dpr_protocol_mass_operation (protocol_mass_operation_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_modification_descriptor_trn
  ADD CONSTRAINT rel_dpr_protocol_modification_descriptor_trn_3
    FOREIGN KEY (protocol_id)
    REFERENCES dpr_protocol (protocol_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_modification_descriptor_trn
  ADD CONSTRAINT rel_dpr_protocol_modification_descriptor_trn_4
    FOREIGN KEY (transaction_id)
    REFERENCES dsy_transaction (transaction_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;
