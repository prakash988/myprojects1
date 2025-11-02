/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dpr_promo_code_sub_sub_channel_ope_eotp
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_base_condition_tco
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_base_condition_leaser
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dcu_customer DROP CONSTRAINT check_dcu_customer_2;

ALTER TABLE dcu_customer ADD tco_code Character varying(2);
ALTER TABLE dcu_customer ADD ccb_code Character varying(7);

ALTER TABLE dcu_customer ADD CONSTRAINT check_dcu_customer_2 CHECK ((is_leaser = true and leaser_type is not null) or
(is_leaser = false and leaser_type is null and tco_code is null));
	


ALTER TABLE dpr_protocol_base_condition ADD tco_usage_type Character(1) 
        CONSTRAINT protocol_base_codition_tco_usage_type_check CHECK (tco_usage_type in ('P', 'L'));

begin transaction;

update dpr_protocol_base_condition
set tco_usage_type = 'P';

commit;

ALTER TABLE dpr_protocol_base_condition ALTER COLUMN tco_usage_type SET NOT NULL;


ALTER TABLE dpr_protocol ADD tco_code Character varying(2);
ALTER TABLE dpr_protocol ADD ccb_code Character varying(7);


ALTER TABLE dpr_protocol_history ADD tco_code Character varying(2);
ALTER TABLE dpr_protocol_history ADD ccb_code Character varying(7);


CREATE TABLE dpr_promo_code_sub_sub_channel_ope_eotp(
 promo_code_sub_sub_channel_ope_eotp_id Integer NOT NULL,
 promo_code_id Integer NOT NULL,
 sub_sub_channel_id Integer NOT NULL,
 ope_code Character varying(30) NOT NULL,
 eotp_code Character varying(30) NOT NULL,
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

CREATE INDEX idx_dpr_promo_code_sub_sub_channel_ope_eotp_1 ON dpr_promo_code_sub_sub_channel_ope_eotp (promo_code_id)
;

CREATE INDEX idx_dpr_promo_code_sub_sub_channel_ope_eotp_2 ON dpr_promo_code_sub_sub_channel_ope_eotp (sub_sub_channel_id)
;

CREATE INDEX idx_dpr_promo_code_sub_sub_channel_ope_eotp_3 ON dpr_promo_code_sub_sub_channel_ope_eotp (created_by)
;

CREATE INDEX idx_dpr_promo_code_sub_sub_channel_ope_eotp_4 ON dpr_promo_code_sub_sub_channel_ope_eotp (changed_by)
;

ALTER TABLE dpr_promo_code_sub_sub_channel_ope_eotp ADD CONSTRAINT pk_dpr_promo_code_sub_sub_channel_ope_eotp PRIMARY KEY (promo_code_sub_sub_channel_ope_eotp_id)
;

CREATE TRIGGER ti_dpr_promo_code_sub_sub_channel_ope_eotp
  BEFORE INSERT
  ON dpr_promo_code_sub_sub_channel_ope_eotp
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_promo_code_sub_sub_channel_ope_eotp
  BEFORE UPDATE
  ON dpr_promo_code_sub_sub_channel_ope_eotp
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_base_condition_tco(
 protocol_base_condition_tco_id Integer NOT NULL,
 protocol_base_condition_id Integer NOT NULL,
 tco_code Character varying(2) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_base_condition_tco_1 ON dpr_protocol_base_condition_tco (protocol_base_condition_id)
;

ALTER TABLE dpr_protocol_base_condition_tco ADD CONSTRAINT pk_dpr_protocol_base_condition_tco PRIMARY KEY (protocol_base_condition_tco_id)
;

ALTER TABLE dpr_protocol_base_condition_tco ADD CONSTRAINT ak_dpr_protocol_base_condition_tco_1 UNIQUE (protocol_base_condition_id,tco_code)
;

CREATE TRIGGER ti_dpr_protocol_base_condition_tco
  BEFORE INSERT
  ON dpr_protocol_base_condition_tco
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_base_condition_tco
  BEFORE UPDATE
  ON dpr_protocol_base_condition_tco
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_base_condition_leaser(
 protocol_base_condition_leaser_id Integer NOT NULL,
 protocol_base_condition_id Integer NOT NULL,
 leaser_customer_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_base_condition_leaser_1 ON dpr_protocol_base_condition_leaser (protocol_base_condition_id)
;

CREATE INDEX idx_dpr_protocol_base_condition_leaser_2 ON dpr_protocol_base_condition_leaser (leaser_customer_id)
;

ALTER TABLE dpr_protocol_base_condition_leaser ADD CONSTRAINT pk_dpr_protocol_base_condition_leaser PRIMARY KEY (protocol_base_condition_leaser_id)
;

ALTER TABLE dpr_protocol_base_condition_leaser ADD CONSTRAINT ak_dpr_protocol_base_condition_leaser_1 UNIQUE (protocol_base_condition_id,leaser_customer_id)
;

CREATE TRIGGER ti_dpr_protocol_base_condition_leaser
  BEFORE INSERT
  ON dpr_protocol_base_condition_leaser
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_base_condition_leaser
  BEFORE UPDATE
  ON dpr_protocol_base_condition_leaser
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE dpr_promo_code_sub_sub_channel_ope_eotp ADD CONSTRAINT rel_dpr_promo_code_sub_sub_channel_ope_eotp_1 FOREIGN KEY (promo_code_id) REFERENCES dpr_promo_code (promo_code_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_promo_code_sub_sub_channel_ope_eotp ADD CONSTRAINT rel_dpr_promo_code_sub_sub_channel_ope_eotp_2 FOREIGN KEY (sub_sub_channel_id) REFERENCES dpr_sub_sub_channel (sub_sub_channel_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_promo_code_sub_sub_channel_ope_eotp ADD CONSTRAINT rel_dpr_promo_code_sub_sub_channel_ope_eotp_3 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_promo_code_sub_sub_channel_ope_eotp ADD CONSTRAINT rel_dpr_promo_code_sub_sub_channel_ope_eotp_4 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_tco ADD CONSTRAINT rel_dpr_protocol_base_condition_tco_1 FOREIGN KEY (protocol_base_condition_id) REFERENCES dpr_protocol_base_condition (protocol_base_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_leaser ADD CONSTRAINT rel_dpr_protocol_base_condition_leaser_1 FOREIGN KEY (protocol_base_condition_id) REFERENCES dpr_protocol_base_condition (protocol_base_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_leaser ADD CONSTRAINT rel_dpr_protocol_base_condition_leaser_2 FOREIGN KEY (leaser_customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
