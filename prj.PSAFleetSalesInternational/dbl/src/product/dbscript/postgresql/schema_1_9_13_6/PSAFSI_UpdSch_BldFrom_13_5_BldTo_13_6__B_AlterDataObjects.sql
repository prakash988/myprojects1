/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/


CREATE SEQUENCE s_dsy_central_account_system_configuration
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;

CREATE SEQUENCE s_dsy_central_account
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;

CREATE SEQUENCE s_dsy_central_account_protocol_sales_type
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;



CREATE TABLE dsy_central_account_system_configuration
(
  central_account_system_configuration_id Integer NOT NULL,
  system_configuration_id Integer NOT NULL,
  actor_type Character varying(3) NOT NULL,
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer
)
WITH (
  autovacuum_enabled=true)
;


CREATE INDEX idx_dsy_central_account_system_configuration_1 ON dsy_central_account_system_configuration (system_configuration_id)
;


ALTER TABLE dsy_central_account_system_configuration ADD CONSTRAINT pk_dsy_central_account_system_configuration PRIMARY KEY (central_account_system_configuration_id)
;


ALTER TABLE dsy_central_account_system_configuration ADD CONSTRAINT ak_dsy_central_account_system_configuration UNIQUE (system_configuration_id,actor_type)
;


CREATE TRIGGER ti_dsy_central_account_system_configuration
  BEFORE INSERT
  ON dsy_central_account_system_configuration
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dsy_central_account_system_configuration
  BEFORE UPDATE
  ON dsy_central_account_system_configuration
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;




CREATE TABLE dsy_central_account
(
  central_account_id Integer NOT NULL,
  market_mandant_id Integer NOT NULL,
  rrdi_number Character varying(10) NOT NULL,
  webdac_number Character varying(10),
  account_name Character varying(100) NOT NULL,
  actor_type Character varying(3) NOT NULL,
  city Character varying(100),
  zip Character varying(10),
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer
)
WITH (
  autovacuum_enabled=true)
;


CREATE INDEX idx_dsy_central_account_1 ON dsy_central_account (market_mandant_id)
;


ALTER TABLE dsy_central_account ADD CONSTRAINT pk_dsy_central_account PRIMARY KEY (central_account_id)
;


ALTER TABLE dsy_central_account ADD CONSTRAINT ak_dsy_central_account_1 UNIQUE (market_mandant_id,rrdi_number)
;


CREATE TRIGGER ti_dsy_central_account
  BEFORE INSERT
  ON dsy_central_account
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dsy_central_account
  BEFORE UPDATE
  ON dsy_central_account
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;




CREATE TABLE dsy_central_account_protocol_sales_type
(
  central_account_protocol_sales_type_id Integer NOT NULL,
  central_account_id Integer NOT NULL,
  protocol_sales_type Character(1) NOT NULL
    CONSTRAINT protocol_sales_type_check CHECK (protocol_sales_type in ('D', 'I', 'C')),
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer
)
WITH (
  autovacuum_enabled=true)
;


CREATE INDEX idx_dsy_central_account_protocol_sales_type_1 ON dsy_central_account_protocol_sales_type (central_account_id)
;


ALTER TABLE dsy_central_account_protocol_sales_type ADD CONSTRAINT pk_dsy_central_account_protocol_sales_type PRIMARY KEY (central_account_protocol_sales_type_id)
;


ALTER TABLE dsy_central_account_protocol_sales_type ADD CONSTRAINT ak_dsy_central_account_protocol_sales_type_1 UNIQUE (central_account_id,protocol_sales_type)
;


CREATE TRIGGER ti_dsy_central_account_protocol_sales_type
  BEFORE INSERT
  ON dsy_central_account_protocol_sales_type
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dsy_central_account_protocol_sales_type
  BEFORE UPDATE
  ON dsy_central_account_protocol_sales_type
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;


CREATE VIEW v_central_account_for_grid AS
  select 
    ca.central_account_id as central_account_id,
    mm.market_id as market_id,
    mm.mandant_id as mandant_id,
    mm.market_mandant_id as market_mandant_id,
    mk.market_name as market_name,
    md.mandant_code as mandant_code,
    ca.rrdi_number as rrdi_number,   
    ca.webdac_number as webdac_number,   
    ca.account_name as account_name,
    ca.actor_type as actor_type,
    ca.city as city,
    ca.zip as zip      
    
  from dsy_central_account ca
       join lsy_market_mandant mm on (mm.market_mandant_id = ca.market_mandant_id)
       join lsy_market mk on (mk.market_id = mm.market_id)
       join lsy_mandant md on (md.mandant_id = mm.mandant_id)    
  
;

ALTER TABLE dsy_central_account_system_configuration
  ADD CONSTRAINT rel_dsy_central_account_system_configuration_1
    FOREIGN KEY (system_configuration_id)
    REFERENCES dsy_system_configuration (system_configuration_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dsy_central_account
  ADD CONSTRAINT rel_dsy_central_account_1
    FOREIGN KEY (market_mandant_id)
    REFERENCES lsy_market_mandant (market_mandant_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dsy_central_account_protocol_sales_type
  ADD CONSTRAINT rel_dsy_central_account_protocol_sales_type_1
    FOREIGN KEY (central_account_id)
    REFERENCES dsy_central_account (central_account_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

