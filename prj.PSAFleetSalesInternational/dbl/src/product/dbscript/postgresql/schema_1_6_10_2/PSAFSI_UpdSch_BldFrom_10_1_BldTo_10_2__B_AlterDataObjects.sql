/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/


ALTER TABLE esy_fpc_optional_category RENAME COLUMN oprional_category_code TO optional_category_code;


CREATE SEQUENCE s_esy_arcad_webdac_reference
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dsy_application_version
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dsy_security_action
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dsy_security_action_user_role
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dsy_dealer ADD webdac_number Character varying(10);


CREATE TABLE esy_arcad_webdac_reference(
 arcad_webdac_reference_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 rrdi_number Character varying(10) NOT NULL,
 webdac_number Character varying(10) NOT NULL,
 created_at Timestamp(3),
 changed_at Timestamp(3),
 last_external_system_log_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_esy_arcad_webdac_reference_1 ON esy_arcad_webdac_reference (market_mandant_id)
;

CREATE INDEX idx_esy_arcad_webdac_reference_2 ON esy_arcad_webdac_reference (last_external_system_log_id)
;

ALTER TABLE esy_arcad_webdac_reference ADD CONSTRAINT pk_esy_arcad_webdac_reference PRIMARY KEY (arcad_webdac_reference_id)
;

ALTER TABLE esy_arcad_webdac_reference ADD CONSTRAINT ak_esy_arcad_webdac_reference_1 UNIQUE (market_mandant_id,rrdi_number)
;

CREATE TRIGGER ti_esy_arcad_webdac_reference
  BEFORE INSERT
  ON esy_arcad_webdac_reference
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_esy_arcad_webdac_reference
  BEFORE UPDATE
  ON esy_arcad_webdac_reference
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dsy_application_version(
 application_version_id Integer NOT NULL,
 version_number Character varying(30) NOT NULL,
 created_at Timestamp(3) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE dsy_application_version ADD CONSTRAINT pk_dsy_application_version PRIMARY KEY (application_version_id)
;

ALTER TABLE dsy_application_version ADD CONSTRAINT ak_dsy_application_version_1 UNIQUE (version_number)
;

CREATE TRIGGER ti_dsy_application_version
  BEFORE INSERT
  ON dsy_application_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_application_version
  BEFORE UPDATE
  ON dsy_application_version
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dsy_security_action(
 security_action_id Integer NOT NULL,
 application_version_id Integer NOT NULL,
 security_action_class Character varying(200) NOT NULL,
 security_action_code Character varying(100) NOT NULL,
 security_action_name Character varying(200) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dsy_security_action_1 ON dsy_security_action (application_version_id)
;

ALTER TABLE dsy_security_action ADD CONSTRAINT pk_dsy_security_action PRIMARY KEY (security_action_id)
;

ALTER TABLE dsy_security_action ADD CONSTRAINT ak_dsy_security_action_1 UNIQUE (application_version_id,security_action_class,security_action_code)
;

CREATE TRIGGER ti_dsy_security_action
  BEFORE INSERT
  ON dsy_security_action
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_security_action
  BEFORE UPDATE
  ON dsy_security_action
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dsy_security_action_user_role(
 security_action_user_role_id Integer NOT NULL,
 security_action_id Integer NOT NULL,
 user_role_def_id Integer NOT NULL,
 is_enabled Boolean NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dsy_security_action_user_role_1 ON dsy_security_action_user_role (security_action_id)
;

CREATE INDEX idx_dsy_security_action_user_role_2 ON dsy_security_action_user_role (user_role_def_id)
;

ALTER TABLE dsy_security_action_user_role ADD CONSTRAINT pk_dsy_security_action_user_role PRIMARY KEY (security_action_user_role_id)
;

ALTER TABLE dsy_security_action_user_role ADD CONSTRAINT ak_dsy_security_action_user_role_1 UNIQUE (security_action_id,user_role_def_id)
;

CREATE TRIGGER ti_dsy_security_action_user_role
  BEFORE INSERT
  ON dsy_security_action_user_role
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_security_action_user_role
  BEFORE UPDATE
  ON dsy_security_action_user_role
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


DROP VIEW v_dealer_for_grid
;
CREATE VIEW v_dealer_for_grid
 AS
select 
  d.dealer_id as dealer_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  d.dealer_number as dealer_number,   
  d.webdac_number as webdac_number,
  d.dealer_name as dealer_name,
  d.active as active,
  d.city as city,
  d.zip as zip,      
  sa.sales_area_name as sales_area_name, 
  resolveDisplayName(zmu.first_name, zmu.last_name) as responsible_zone_manager_user_name
  
from dsy_dealer d
     join lsy_market_mandant mm on (mm.market_mandant_id = d.market_mandant_id)
	 join lsy_market mk on (mk.market_id = mm.market_id)
	 join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(d.preferred_sales_area_id, d.sales_area_id))   
     left outer join lsy_sales_area_relation sar on (sar.slave_sales_area_id = sa.sales_area_id and sar.master_sales_area_type = 'Z')
     left outer join lsy_sales_area msa on (msa.sales_area_id = sar.master_sales_area_id)
     left outer join dsy_user zmu on (zmu.user_id = msa.responsible_user_id)   

;


ALTER TABLE esy_arcad_webdac_reference ADD CONSTRAINT rel_esy_arcad_webdac_reference_1 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE esy_arcad_webdac_reference ADD CONSTRAINT rel_esy_arcad_webdac_reference_2 FOREIGN KEY (last_external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_security_action ADD CONSTRAINT rel_dsy_security_action_1 FOREIGN KEY (application_version_id) REFERENCES dsy_application_version (application_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_security_action_user_role ADD CONSTRAINT rel_dsy_security_action_user_role_1 FOREIGN KEY (security_action_id) REFERENCES dsy_security_action (security_action_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_security_action_user_role ADD CONSTRAINT rel_dsy_security_action_user_role_2 FOREIGN KEY (user_role_def_id) REFERENCES lsy_user_role_def (user_role_def_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
