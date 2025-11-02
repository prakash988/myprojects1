/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/


CREATE SEQUENCE s_dpr_promo_code_group
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_promo_code
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE dpr_promo_code_group(
 promo_code_group_id Integer NOT NULL,
 promo_code_group_name Character varying(100) NOT NULL,
 created_by Integer NOT NULL,
 created_at Timestamp(3) NOT NULL,
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_promo_code_group_1 ON dpr_promo_code_group (created_by)
;

CREATE INDEX idx_dpr_promo_code_group_2 ON dpr_promo_code_group (changed_by)
;

ALTER TABLE dpr_promo_code_group ADD CONSTRAINT pk_dpr_promo_code_group PRIMARY KEY (promo_code_group_id)
;

CREATE TRIGGER ti_dpr_promo_code_group
  BEFORE INSERT
  ON dpr_promo_code_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_promo_code_group
  BEFORE UPDATE
  ON dpr_promo_code_group
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_promo_code(
 promo_code_id Integer NOT NULL,
 market_id Integer NOT NULL,
 market_mandant_id Integer,
 promo_code_group_id Integer,
 promo_code Character varying(30) NOT NULL,
 promo_code_name Character varying(100) NOT NULL,
 valid_since Timestamp(3) NOT NULL,
 valid_until Timestamp(3) NOT NULL,
 created_by Integer NOT NULL,
 created_at Timestamp(3) NOT NULL,
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_promo_code_1 ON dpr_promo_code (market_mandant_id)
;

CREATE INDEX idx_dpr_promo_code_2 ON dpr_promo_code (promo_code_group_id)
;

CREATE INDEX idx_dpr_promo_code_3 ON dpr_promo_code (created_by)
;

CREATE INDEX idx_dpr_promo_code_4 ON dpr_promo_code (changed_by)
;

CREATE INDEX idx_dpr_promo_code_5 ON dpr_promo_code (market_id)
;

ALTER TABLE dpr_promo_code ADD CONSTRAINT pk_dpr_promo_code PRIMARY KEY (promo_code_id)
;

CREATE TRIGGER ti_dpr_promo_code
  BEFORE INSERT
  ON dpr_promo_code
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_promo_code
  BEFORE UPDATE
  ON dpr_promo_code
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE VIEW v_promo_code_group_for_grid
 AS
select
  pcg.promo_code_group_id as promo_code_group_id, 
  pcg.promo_code_group_name as promo_code_group_name,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  pcg.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  pcg.changed_at as changed_at 

from dpr_promo_code_group pcg
     join dsy_user cru on (cru.user_id = pcg.created_by)
     join dsy_user chu on (chu.user_id = pcg.changed_by)
     
;

CREATE VIEW v_promo_code_for_grid
 AS
select
  pc.promo_code_id as promo_code_id,
  mk.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  pc.promo_code as promo_code,   
  pc.promo_code_name as promo_code_name,   
  pcg.promo_code_group_name as promo_code_group_name,
  pc.valid_since as valid_since,
  pc.valid_until as valid_until,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  pc.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  pc.changed_at as changed_at 

from dpr_promo_code pc
     join lsy_market mk on (mk.market_id = pc.market_id)
     left outer join lsy_market_mandant mm on (mm.market_mandant_id = pc.market_mandant_id)
     left outer join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     left outer join dpr_promo_code_group pcg on (pcg.promo_code_group_id = pc.promo_code_group_id)   
     join dsy_user cru on (cru.user_id = pc.created_by)
     join dsy_user chu on (chu.user_id = pc.changed_by)
;

ALTER TABLE dpr_promo_code_group ADD CONSTRAINT rel_dpr_promo_code_group_1 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_promo_code_group ADD CONSTRAINT rel_dpr_promo_code_group_2 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_promo_code ADD CONSTRAINT rel_dpr_promo_code_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_promo_code ADD CONSTRAINT rel_dpr_promo_code_2 FOREIGN KEY (promo_code_group_id) REFERENCES dpr_promo_code_group (promo_code_group_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_promo_code ADD CONSTRAINT rel_dpr_promo_code_3 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_promo_code ADD CONSTRAINT rel_dpr_promo_code_4 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_promo_code ADD CONSTRAINT rel_dpr_promo_code_5 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
