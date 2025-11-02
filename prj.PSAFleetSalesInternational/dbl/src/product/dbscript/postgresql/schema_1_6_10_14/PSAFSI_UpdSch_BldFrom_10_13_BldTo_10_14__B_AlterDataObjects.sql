/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_promo_code_sub_sub_channel_ope_eotp DROP CONSTRAINT rel_dpr_promo_code_sub_sub_channel_ope_eotp_4;
ALTER TABLE dpr_promo_code_sub_sub_channel_ope_eotp DROP CONSTRAINT rel_dpr_promo_code_sub_sub_channel_ope_eotp_3;
ALTER TABLE dpr_promo_code_sub_sub_channel_ope_eotp DROP CONSTRAINT rel_dpr_promo_code_sub_sub_channel_ope_eotp_2;
ALTER TABLE dpr_promo_code_sub_sub_channel_ope_eotp DROP CONSTRAINT rel_dpr_promo_code_sub_sub_channel_ope_eotp_1;

DROP TRIGGER tu_dpr_promo_code_sub_sub_channel_ope_eotp ON dpr_promo_code_sub_sub_channel_ope_eotp;
DROP TRIGGER ti_dpr_promo_code_sub_sub_channel_ope_eotp ON dpr_promo_code_sub_sub_channel_ope_eotp;

DROP INDEX idx_dpr_promo_code_sub_sub_channel_ope_eotp_4;
DROP INDEX idx_dpr_promo_code_sub_sub_channel_ope_eotp_3;
DROP INDEX idx_dpr_promo_code_sub_sub_channel_ope_eotp_2;
DROP INDEX idx_dpr_promo_code_sub_sub_channel_ope_eotp_1;

ALTER TABLE dpr_promo_code_sub_sub_channel_ope_eotp DROP CONSTRAINT pk_dpr_promo_code_sub_sub_channel_ope_eotp;
DROP TABLE dpr_promo_code_sub_sub_channel_ope_eotp;

DROP SEQUENCE s_dpr_promo_code_sub_sub_channel_ope_eotp;

CREATE SEQUENCE s_dpr_protocol_accounting_definition
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_epr_external_protocol_accounting_definition
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_epr_external_protocol_accounting_definition_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lsy_locale
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dre_resource_bundle
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dre_resource_key
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dre_localized_value
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE lsy_payment_term_lead_time_type ADD resource_key_id Integer;

CREATE INDEX idx_lsy_payment_term_lead_time_type_3 ON lsy_payment_term_lead_time_type (resource_key_id);


ALTER TABLE dpr_sub_sub_channel ADD CONSTRAINT ak_dpr_sub_sub_channel_2 UNIQUE (market_id,sub_sub_channel_name);


CREATE TABLE dpr_protocol_accounting_definition(
 protocol_accounting_definition_id Integer NOT NULL,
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

CREATE INDEX idx_dpr_protocol_accounting_definition_1 ON dpr_protocol_accounting_definition (promo_code_id)
;

CREATE INDEX idx_dpr_protocol_accounting_definition_2 ON dpr_protocol_accounting_definition (sub_sub_channel_id)
;

CREATE INDEX idx_dpr_protocol_accounting_definition_3 ON dpr_protocol_accounting_definition (created_by)
;

CREATE INDEX idx_dpr_protocol_accounting_definition_4 ON dpr_protocol_accounting_definition (changed_by)
;

ALTER TABLE dpr_protocol_accounting_definition ADD CONSTRAINT pk_dpr_protocol_accounting_definition PRIMARY KEY (protocol_accounting_definition_id)
;

CREATE TRIGGER ti_dpr_protocol_accounting_definition
  BEFORE INSERT
  ON dpr_protocol_accounting_definition
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_accounting_definition
  BEFORE UPDATE
  ON dpr_protocol_accounting_definition
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE epr_external_protocol_accounting_definition(
 external_protocol_accounting_definition_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 protocol_accounting_definition_id Integer NOT NULL,
 market_mandant_id Integer,
 external_data_ident Character varying(30),
 external_data_changed_at Timestamp(3),
 is_export_required Boolean NOT NULL,
 last_external_export_log_id Integer,
 create_date Timestamp(3) DEFAULT CURRENT_TIMESTAMP,
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_epr_external_protocol_accounting_definition_1 ON epr_external_protocol_accounting_definition (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_epr_external_protocol_accounting_definition_1 ON epr_external_protocol_accounting_definition (external_system_id)
;

CREATE INDEX idx_epr_external_protocol_accounting_definition_2 ON epr_external_protocol_accounting_definition (protocol_accounting_definition_id)
;

CREATE INDEX idx_epr_external_protocol_accounting_definition_3 ON epr_external_protocol_accounting_definition (last_external_export_log_id)
;

CREATE INDEX idx_epr_external_protocol_accounting_definition_4 ON epr_external_protocol_accounting_definition (market_mandant_id)
;

ALTER TABLE epr_external_protocol_accounting_definition ADD CONSTRAINT pk_epr_external_protocol_accounting_definition PRIMARY KEY (external_protocol_accounting_definition_id)
;

ALTER TABLE epr_external_protocol_accounting_definition ADD CONSTRAINT ak_epr_external_protocol_accounting_definition_1 UNIQUE (external_system_id,protocol_accounting_definition_id)
;

CREATE TRIGGER ti_epr_external_protocol_accounting_definition
  BEFORE INSERT
  ON epr_external_protocol_accounting_definition
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_epr_external_protocol_accounting_definition
  BEFORE UPDATE
  ON epr_external_protocol_accounting_definition
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE epr_external_protocol_accounting_definition_log(
 external_protocol_accounting_definition_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_protocol_accounting_definition_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_epr_external_protocol_accounting_definition_log_1 ON epr_external_protocol_accounting_definition_log (external_system_log_id)
;

CREATE INDEX idx_epr_external_protocol_accounting_definition_log_2 ON epr_external_protocol_accounting_definition_log (external_protocol_accounting_definition_id)
;

ALTER TABLE epr_external_protocol_accounting_definition_log ADD CONSTRAINT pk_epr_external_protocol_accounting_definition_log PRIMARY KEY (external_protocol_accounting_definition_log_id)
;

ALTER TABLE epr_external_protocol_accounting_definition_log ADD CONSTRAINT ak_epr_external_protocol_accounting_definition_log_1 UNIQUE (external_system_log_id,external_protocol_accounting_definition_id)
;

CREATE TRIGGER ti_epr_external_protocol_accounting_definition_log
  BEFORE INSERT
  ON epr_external_protocol_accounting_definition_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_epr_external_protocol_accounting_definition_log
  BEFORE UPDATE
  ON epr_external_protocol_accounting_definition_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lsy_locale(
 locale_id Integer NOT NULL,
 language_id Integer NOT NULL,
 country_id Integer,
 variant Character varying(30),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_lsy_locale_1 ON lsy_locale (language_id,country_id,variant)
;

CREATE INDEX idx_lsy_locale_1 ON lsy_locale (language_id)
;

CREATE INDEX idx_lsy_locale_2 ON lsy_locale (country_id)
;

ALTER TABLE lsy_locale ADD CONSTRAINT pk_lsy_locale PRIMARY KEY (locale_id)
;

CREATE TRIGGER ti_lsy_locale
  BEFORE INSERT
  ON lsy_locale
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_locale
  BEFORE UPDATE
  ON lsy_locale
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dre_resource_bundle(
 resource_bundle_id Integer NOT NULL,
 resource_bundle_code Character varying(30) NOT NULL,
 resource_bundle_name Character varying(100) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

ALTER TABLE dre_resource_bundle ADD CONSTRAINT pk_dre_resource_bundle PRIMARY KEY (resource_bundle_id)
;

ALTER TABLE dre_resource_bundle ADD CONSTRAINT ak_dre_resource_bundle_1 UNIQUE (resource_bundle_code)
;

ALTER TABLE dre_resource_bundle ADD CONSTRAINT ak_dre_resource_bundle_2 UNIQUE (resource_bundle_name)
;

CREATE TRIGGER ti_dre_resource_bundle
  BEFORE INSERT
  ON dre_resource_bundle
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dre_resource_bundle
  BEFORE UPDATE
  ON dre_resource_bundle
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dre_resource_key(
 resource_key_id Integer NOT NULL,
 resource_bundle_id Integer NOT NULL,
 resource_key_code Character varying(200) NOT NULL,
 resource_key_name Character varying(300) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dre_resource_key_1 ON dre_resource_key (resource_bundle_id)
;

ALTER TABLE dre_resource_key ADD CONSTRAINT pk_dre_resource_key PRIMARY KEY (resource_key_id)
;

ALTER TABLE dre_resource_key ADD CONSTRAINT ak_dre_resource_key_1 UNIQUE (resource_bundle_id,resource_key_code)
;

CREATE TRIGGER ti_dre_resource_key
  BEFORE INSERT
  ON dre_resource_key
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dre_resource_key
  BEFORE UPDATE
  ON dre_resource_key
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dre_localized_value(
 localized_value_id Integer NOT NULL,
 locale_id Integer NOT NULL,
 resource_key_id Integer NOT NULL,
 value Text,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dre_localized_value_1 ON dre_localized_value (locale_id)
;

CREATE INDEX idx_dre_localized_value_2 ON dre_localized_value (resource_key_id)
;

ALTER TABLE dre_localized_value ADD CONSTRAINT pk_dre_localized_value PRIMARY KEY (localized_value_id)
;

ALTER TABLE dre_localized_value ADD CONSTRAINT ak_dre_localized_value_1 UNIQUE (locale_id,resource_key_id)
;

CREATE TRIGGER ti_dre_localized_value
  BEFORE INSERT
  ON dre_localized_value
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dre_localized_value
  BEFORE UPDATE
  ON dre_localized_value
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE dpr_protocol_accounting_definition ADD CONSTRAINT rel_dpr_protocol_accounting_definition_1 FOREIGN KEY (promo_code_id) REFERENCES dpr_promo_code (promo_code_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_accounting_definition ADD CONSTRAINT rel_dpr_protocol_accounting_definition_2 FOREIGN KEY (sub_sub_channel_id) REFERENCES dpr_sub_sub_channel (sub_sub_channel_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_accounting_definition ADD CONSTRAINT rel_dpr_protocol_accounting_definition_3 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_accounting_definition ADD CONSTRAINT rel_dpr_protocol_accounting_definition_4 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_accounting_definition_log ADD CONSTRAINT rel_epr_external_protocol_accounting_definition_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_accounting_definition_log ADD CONSTRAINT rel_epr_external_protocol_accounting_definition_log_2 FOREIGN KEY (external_protocol_accounting_definition_id) REFERENCES epr_external_protocol_accounting_definition (external_protocol_accounting_definition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_accounting_definition ADD CONSTRAINT rel_epr_external_protocol_accounting_definition_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_accounting_definition ADD CONSTRAINT rel_epr_external_protocol_accounting_definition_2 FOREIGN KEY (protocol_accounting_definition_id) REFERENCES dpr_protocol_accounting_definition (protocol_accounting_definition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_accounting_definition ADD CONSTRAINT rel_epr_external_protocol_accounting_definition_4 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE epr_external_protocol_accounting_definition ADD CONSTRAINT rel_epr_external_protocol_accounting_definition_3 FOREIGN KEY (last_external_export_log_id) REFERENCES epr_external_protocol_accounting_definition_log (external_protocol_accounting_definition_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lsy_locale ADD CONSTRAINT rel_lsy_locale_1 FOREIGN KEY (language_id) REFERENCES lsy_language (language_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lsy_locale ADD CONSTRAINT rel_lsy_locale_2 FOREIGN KEY (country_id) REFERENCES lsy_country (country_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dre_resource_key ADD CONSTRAINT rel_dre_resource_key_1 FOREIGN KEY (resource_bundle_id) REFERENCES dre_resource_bundle (resource_bundle_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dre_localized_value ADD CONSTRAINT rel_dre_localized_value_1 FOREIGN KEY (locale_id) REFERENCES lsy_locale (locale_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dre_localized_value ADD CONSTRAINT rel_dre_localized_value_2 FOREIGN KEY (resource_key_id) REFERENCES dre_resource_key (resource_key_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lsy_payment_term_lead_time_type ADD CONSTRAINT rel_lsy_payment_term_lead_time_type_3 FOREIGN KEY (resource_key_id) REFERENCES dre_resource_key (resource_key_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
