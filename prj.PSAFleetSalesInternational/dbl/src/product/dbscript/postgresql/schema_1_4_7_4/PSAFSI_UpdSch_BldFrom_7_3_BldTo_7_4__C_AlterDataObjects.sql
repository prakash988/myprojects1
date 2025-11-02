/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dfa_financial_approval_email_configuration
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_base_condition_option
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_epr_external_opportunity
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dpr_protocol_base_condition ADD default_discount_type Character(1) 
        CONSTRAINT discount_type_check CHECK (default_discount_type in ('N', 'O'));

begin transaction;

update dpr_protocol_base_condition
set default_discount_type = 'O';

commit;

ALTER TABLE dpr_protocol_base_condition ALTER COLUMN default_discount_type SET NOT NULL;


ALTER TABLE dpr_protocol_base_condition_history ADD default_discount_type Character(1) 
        CONSTRAINT discount_type_check CHECK (default_discount_type in ('N', 'O'));

begin transaction;

update dpr_protocol_base_condition_history
set default_discount_type = 'O';

commit;

ALTER TABLE dpr_protocol_base_condition_history ALTER COLUMN default_discount_type SET NOT NULL;



CREATE TABLE dfa_financial_approval_email_configuration(
 financial_approval_email_configuration_id Integer NOT NULL,
 financial_approval_email_type Character varying(10) NOT NULL
        CONSTRAINT financial_approval_email_type_check CHECK (financial_approval_email_type in ('FANV', 'FAIV', 'FAVA', 'FAC', 'FAA', 'FAR', 'FARC')),
 market_id Integer,
 language_id Integer NOT NULL,
 subject Character varying(200) NOT NULL,
 body Text NOT NULL,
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

CREATE INDEX idx_dfa_financial_approval_email_configuration_1 ON dfa_financial_approval_email_configuration (market_id)
;

CREATE INDEX idx_dfa_financial_approval_email_configuration_2 ON dfa_financial_approval_email_configuration (language_id)
;

CREATE INDEX idx_dfa_financial_approval_email_configuration_3 ON dfa_financial_approval_email_configuration (created_by)
;

CREATE INDEX idx_dfa_financial_approval_email_configuration_4 ON dfa_financial_approval_email_configuration (changed_by)
;

CREATE UNIQUE INDEX uidx_dfa_financial_approval_email_configuration_1 ON dfa_financial_approval_email_configuration (financial_approval_email_type,market_id,language_id)
;

ALTER TABLE dfa_financial_approval_email_configuration ADD CONSTRAINT pk_dfa_financial_approval_email_configuration PRIMARY KEY (financial_approval_email_configuration_id)
;

CREATE TRIGGER ti_dfa_financial_approval_email_configuration
  BEFORE INSERT
  ON dfa_financial_approval_email_configuration
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_email_configuration
  BEFORE UPDATE
  ON dfa_financial_approval_email_configuration
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_base_condition_option(
 protocol_base_condition_option_id Integer NOT NULL,
 protocol_base_condition_id Integer NOT NULL,
 external_car_model_option_id Integer NOT NULL,
 discount Numeric(5,2),
 discount_amount Numeric(10,2),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_base_condition_option_1 CHECK ((discount is not null and discount_amount is null) or
(discount is null and discount_amount is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_base_condition_option_1 ON dpr_protocol_base_condition_option (protocol_base_condition_id)
;

CREATE INDEX idx_dpr_protocol_base_condition_option_2 ON dpr_protocol_base_condition_option (external_car_model_option_id)
;

ALTER TABLE dpr_protocol_base_condition_option ADD CONSTRAINT pk_dpr_protocol_base_condition_option PRIMARY KEY (protocol_base_condition_option_id)
;

ALTER TABLE dpr_protocol_base_condition_option ADD CONSTRAINT ak_dpr_protocol_base_condition_option_1 UNIQUE (protocol_base_condition_id,external_car_model_option_id)
;

CREATE TRIGGER ti_dpr_protocol_base_condition_option
  BEFORE INSERT
  ON dpr_protocol_base_condition_option
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_base_condition_option
  BEFORE UPDATE
  ON dpr_protocol_base_condition_option
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE epr_external_opportunity(
 external_opportunity_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 protocol_id Integer,
 market_mandant_id Integer,
 external_data_ident Character varying(30) NOT NULL,
 external_data_changed_at Timestamp(3),
 opportunity_type Character(1) NOT NULL,
 opportunity_state Character(1),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_epr_external_opportunity_1 ON epr_external_opportunity (external_system_id)
;

CREATE INDEX idx_epr_external_opportunity_2 ON epr_external_opportunity (customer_id)
;

CREATE INDEX idx_epr_external_opportunity_3 ON epr_external_opportunity (protocol_id)
;

CREATE INDEX idx_epr_external_opportunity_4 ON epr_external_opportunity (market_mandant_id)
;

CREATE UNIQUE INDEX uidx_epr_external_opportunity_1 ON epr_external_opportunity (external_system_id,market_mandant_id,external_data_ident)
;

ALTER TABLE epr_external_opportunity ADD CONSTRAINT pk_epr_external_opportunity PRIMARY KEY (external_opportunity_id)
;

CREATE TRIGGER ti_epr_external_opportunity
  BEFORE INSERT
  ON epr_external_opportunity
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_epr_external_opportunity
  BEFORE UPDATE
  ON epr_external_opportunity
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE VIEW v_financial_approval_email_configuration_for_grid
 AS
select
  faec.financial_approval_email_configuration_id as financial_approval_email_configuration_id,
  faec.financial_approval_email_type as financial_approval_email_type,
  mk.market_id as market_id,
  mk.market_name as market_name, 
  l.language_id as language_id,
  l.language_name as language_name,
  faec.subject as subject,
  faec.body as body,            
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  faec.created_at as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  faec.changed_at as changed_at
 
 from dfa_financial_approval_email_configuration faec  
      left outer join lsy_market mk on (mk.market_id = faec.market_id)
      join lsy_language l on (l.language_id = faec.language_id) 
      join dsy_user cru on (cru.user_id = faec.created_by)
      join dsy_user chu on (chu.user_id = faec.changed_by)
;

CREATE VIEW v_protocol_base_condition_option_for_grid
 AS
select
  pbco.protocol_base_condition_option_id as protocol_base_condition_option_id,   
  pbco.protocol_base_condition_id as protocol_base_condition_id,
  ecmo.car_model_option_code as car_model_option_code, 
  ecmo.car_model_option_name as car_model_option_name, 
  ecmo.car_model_option_type as car_model_option_type,
  ecmoc.car_model_option_category_name as car_model_option_category_name,
  pbco.discount as discount, 
  pbco.discount_amount as discount_amount 
  
from dpr_protocol_base_condition_option pbco
     join eca_external_car_model_option ecmo on (ecmo.external_car_model_option_id = pbco.external_car_model_option_id)
     left outer join eca_external_car_model_option_category ecmoc on (ecmoc.external_car_model_option_category_id = ecmo.external_car_model_option_category_id)  
;


ALTER TABLE dfa_financial_approval_email_configuration ADD CONSTRAINT rel_dfa_financial_approval_email_configuration_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_email_configuration ADD CONSTRAINT rel_dfa_financial_approval_email_configuration_2 FOREIGN KEY (language_id) REFERENCES lsy_language (language_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_email_configuration ADD CONSTRAINT rel_dfa_financial_approval_email_configuration_3 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_email_configuration ADD CONSTRAINT rel_dfa_financial_approval_email_configuration_4 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_option ADD CONSTRAINT rel_dpr_protocol_base_condition_option_1 FOREIGN KEY (protocol_base_condition_id) REFERENCES dpr_protocol_base_condition (protocol_base_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_option ADD CONSTRAINT rel_dpr_protocol_base_condition_option_2 FOREIGN KEY (external_car_model_option_id) REFERENCES eca_external_car_model_option (external_car_model_option_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_opportunity ADD CONSTRAINT rel_epr_external_opportunity_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_opportunity ADD CONSTRAINT rel_epr_external_opportunity_2 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_opportunity ADD CONSTRAINT rel_epr_external_opportunity_3 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_opportunity ADD CONSTRAINT rel_epr_external_opportunity_4 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
