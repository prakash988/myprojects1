/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/


CREATE SEQUENCE s_dpr_protocol_benefit_history
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

CREATE SEQUENCE s_dpr_protocol_base_condition_promo_code_history
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE lsy_market ADD distance_unit_type Character(1) 
        CONSTRAINT distance_unit_type_check CHECK (distance_unit_type in ('K', 'M'));

begin transaction;

update lsy_market
set distance_unit_type = case when market_id = 7 then 'M' else 'K' end;

commit;


ALTER TABLE lsy_market ALTER COLUMN distance_unit_type SET NOT NULL;




ALTER TABLE dpr_protocol ADD minimal_retention_in_months Integer;
ALTER TABLE dpr_protocol ADD maximal_mileage Integer;

ALTER TABLE dpr_protocol_history ADD minimal_retention_in_months Integer;
ALTER TABLE dpr_protocol_history ADD maximal_mileage Integer;




CREATE TABLE dpr_protocol_benefit_history(
 protocol_benefit_history_id Integer NOT NULL,
 protocol_history_id Integer NOT NULL,
 protocol_benefit_id Integer,
 benefit_id Integer,
 benefit_name Character varying(100),
 description Text,
 is_deleted Boolean NOT NULL,
 changed_by Integer NOT NULL,
 changed_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_benefit_history_1 CHECK ((benefit_id is not null and benefit_name is null) or
(benefit_id is null and benefit_name is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_benefit_history_1 ON dpr_protocol_benefit_history (protocol_history_id)
;

CREATE INDEX idx_dpr_protocol_benefit_history_2 ON dpr_protocol_benefit_history (protocol_benefit_id)
;

CREATE INDEX idx_dpr_protocol_benefit_history_3 ON dpr_protocol_benefit_history (benefit_id)
;

CREATE INDEX idx_dpr_protocol_benefit_history_4 ON dpr_protocol_benefit_history (changed_by)
;

ALTER TABLE dpr_protocol_benefit_history ADD CONSTRAINT pk_dpr_protocol_benefit_history PRIMARY KEY (protocol_benefit_history_id)
;

CREATE TRIGGER ti_dpr_protocol_benefit_history
  BEFORE INSERT
  ON dpr_protocol_benefit_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_benefit_history
  BEFORE UPDATE
  ON dpr_protocol_benefit_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_base_condition_promo_code_history(
 protocol_base_condition_promo_code_history_id Integer NOT NULL,
 protocol_base_condition_history_id Integer NOT NULL,
 promo_code_id Integer NOT NULL,
 is_default Boolean NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_base_condition_promo_code_history_1 ON dpr_protocol_base_condition_promo_code_history (protocol_base_condition_history_id)
;

CREATE INDEX idx_dpr_protocol_base_condition_promo_code_history_2 ON dpr_protocol_base_condition_promo_code_history (promo_code_id)
;

ALTER TABLE dpr_protocol_base_condition_promo_code_history ADD CONSTRAINT pk_dpr_protocol_base_condition_promo_code_history PRIMARY KEY (protocol_base_condition_promo_code_history_id)
;

ALTER TABLE dpr_protocol_base_condition_promo_code_history ADD CONSTRAINT ak_dpr_protocol_base_condition_promo_code_history_1 UNIQUE (protocol_base_condition_history_id,promo_code_id)
;

CREATE TRIGGER ti_dpr_protocol_base_condition_promo_code_history
  BEFORE INSERT
  ON dpr_protocol_base_condition_promo_code_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_base_condition_promo_code_history
  BEFORE UPDATE
  ON dpr_protocol_base_condition_promo_code_history
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE ONLY dpr_protocol_car_model DROP CONSTRAINT check_dpr_protocol_car_model_1
;
ALTER TABLE dpr_protocol_car_model ADD CONSTRAINT check_dpr_protocol_car_model_1 CHECK ((deleted_in_protocol_request_id is null) or (is_deleted = true)

 )
;

ALTER TABLE ONLY dpr_protocol_car_model_history DROP CONSTRAINT check_dpr_protocol_car_model_history_1
;
ALTER TABLE dpr_protocol_car_model_history ADD CONSTRAINT check_dpr_protocol_car_model_history_1 CHECK ((deleted_in_protocol_request_id is null) or (is_deleted = true)
)
;


ALTER TABLE dcu_customer_car_pool_profile_leaser
  ALTER COLUMN car_count TYPE Integer USING 0
;


ALTER TABLE dpr_protocol_benefit_history ADD CONSTRAINT rel_dpr_protocol_benefit_history_1 FOREIGN KEY (protocol_history_id) REFERENCES dpr_protocol_history (protocol_history_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_benefit_history ADD CONSTRAINT rel_dpr_protocol_benefit_history_2 FOREIGN KEY (protocol_benefit_id) REFERENCES dpr_protocol_benefit (protocol_benefit_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_benefit_history ADD CONSTRAINT rel_dpr_protocol_benefit_history_3 FOREIGN KEY (benefit_id) REFERENCES dsy_benefit (benefit_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_benefit_history ADD CONSTRAINT rel_dpr_protocol_benefit_history_4 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_promo_code_history ADD CONSTRAINT rel_dpr_protocol_base_condition_promo_code_history_1 FOREIGN KEY (protocol_base_condition_history_id) REFERENCES dpr_protocol_base_condition_history (protocol_base_condition_history_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_promo_code_history ADD CONSTRAINT rel_dpr_protocol_base_condition_promo_code_history_2 FOREIGN KEY (promo_code_id) REFERENCES dpr_promo_code (promo_code_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

