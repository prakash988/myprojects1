/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dpr_sub_sub_channel
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_promo_code_sub_sub_channel
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

ALTER TABLE dcu_customer_payment_term_approval_item ADD state Character(1) 
        CONSTRAINT customer_payment_term_appproval_state_check CHECK (state in ('R', 'E', 'A', 'C'));

begin transaction;

update dcu_customer_payment_term_approval_item
set state = 'R';

commit;

ALTER TABLE dcu_customer_payment_term_approval_item ALTER COLUMN state SET NOT NULL;


CREATE TABLE dpr_sub_sub_channel(
 sub_sub_channel_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 sub_sub_channel_code Character varying(30) NOT NULL,
 sub_sub_channel_name Character varying(100) NOT NULL,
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

CREATE INDEX idx_dpr_sub_sub_channel_1 ON dpr_sub_sub_channel (market_mandant_id)
;

CREATE INDEX idx_dpr_sub_sub_channel_2 ON dpr_sub_sub_channel (created_by)
;

CREATE INDEX idx_dpr_sub_sub_channel_3 ON dpr_sub_sub_channel (changed_by)
;

ALTER TABLE dpr_sub_sub_channel ADD CONSTRAINT pk_dpr_sub_sub_channel PRIMARY KEY (sub_sub_channel_id)
;

CREATE TRIGGER ti_dpr_sub_sub_channel
  BEFORE INSERT
  ON dpr_sub_sub_channel
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_sub_sub_channel
  BEFORE UPDATE
  ON dpr_sub_sub_channel
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_promo_code_sub_sub_channel(
 promo_code_sub_sub_channel_id Integer NOT NULL,
 promo_code_id Integer NOT NULL,
 sub_sub_channel_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_promo_code_sub_sub_channel_1 ON dpr_promo_code_sub_sub_channel (promo_code_id)
;

CREATE INDEX idx_dpr_promo_code_sub_sub_channel_2 ON dpr_promo_code_sub_sub_channel (sub_sub_channel_id)
;

ALTER TABLE dpr_promo_code_sub_sub_channel ADD CONSTRAINT pk_dpr_promo_code_sub_sub_channel PRIMARY KEY (promo_code_sub_sub_channel_id)
;

ALTER TABLE dpr_promo_code_sub_sub_channel ADD CONSTRAINT ak_dpr_promo_code_sub_sub_channel_1 UNIQUE (promo_code_id,sub_sub_channel_id)
;

CREATE TRIGGER ti_dpr_promo_code_sub_sub_channel
  BEFORE INSERT
  ON dpr_promo_code_sub_sub_channel
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_promo_code_sub_sub_channel
  BEFORE UPDATE
  ON dpr_promo_code_sub_sub_channel
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE VIEW v_sub_sub_channel_for_grid
 AS
select
  ssc.sub_sub_channel_id as sub_sub_channel_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,  
  ssc.sub_sub_channel_code as sub_sub_channel_code,   
  ssc.sub_sub_channel_name as sub_sub_channel_name,   
  ssc.valid_since as valid_since,
  ssc.valid_until as valid_until,      
  resolveDataLifecycleState(ssc.valid_since, ssc.valid_until, true) as state,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  ssc.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  ssc.changed_at as changed_at 

from dpr_sub_sub_channel ssc
     join lsy_market_mandant mm on (mm.market_mandant_id = ssc.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     join dsy_user cru on (cru.user_id = ssc.created_by)
     join dsy_user chu on (chu.user_id = ssc.changed_by)
;

ALTER TABLE dpr_sub_sub_channel ADD CONSTRAINT rel_dpr_sub_sub_channel_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_sub_sub_channel ADD CONSTRAINT rel_dpr_sub_sub_channel_2 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_sub_sub_channel ADD CONSTRAINT rel_dpr_sub_sub_channel_3 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_promo_code_sub_sub_channel ADD CONSTRAINT rel_dpr_promo_code_sub_sub_channel_1 FOREIGN KEY (promo_code_id) REFERENCES dpr_promo_code (promo_code_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_promo_code_sub_sub_channel ADD CONSTRAINT rel_dpr_promo_code_sub_sub_channel_2 FOREIGN KEY (sub_sub_channel_id) REFERENCES dpr_sub_sub_channel (sub_sub_channel_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
