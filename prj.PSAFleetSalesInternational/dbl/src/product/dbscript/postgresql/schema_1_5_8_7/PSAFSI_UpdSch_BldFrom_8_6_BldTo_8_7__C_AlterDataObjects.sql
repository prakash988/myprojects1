/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/


CREATE SEQUENCE s_dfa_financial_approval_property
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE dfa_financial_approval_property(
 financial_approval_property_id Integer NOT NULL,
 financial_approval_id Integer NOT NULL,
 property_code Character varying(30) NOT NULL,
 integer_value Integer,
 decimal_value Numeric(10,2),
 string_value Character varying(500),
 logical_value Boolean,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dfa_financial_approval_property_1 CHECK ((integer_value is not null and decimal_value is null and string_value is null and logical_value is null) or
(integer_value is null and decimal_value is not null and string_value is null and logical_value is null) or
(integer_value is null and decimal_value is null and string_value is not null and logical_value is null) or
(integer_value is null and decimal_value is null and string_value is null and logical_value is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dfa_financial_approval_property_1 ON dfa_financial_approval_property (financial_approval_id)
;

ALTER TABLE dfa_financial_approval_property ADD CONSTRAINT pk_dfa_financial_approval_property PRIMARY KEY (financial_approval_property_id)
;

ALTER TABLE dfa_financial_approval_property ADD CONSTRAINT ak_dfa_financial_approval_property_1 UNIQUE (financial_approval_id,property_code)
;

CREATE TRIGGER ti_dfa_financial_approval_property
  BEFORE INSERT
  ON dfa_financial_approval_property
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dfa_financial_approval_property
  BEFORE UPDATE
  ON dfa_financial_approval_property
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

ALTER TABLE dfa_financial_approval_property ADD CONSTRAINT rel_dfa_financial_approval_property_1 FOREIGN KEY (financial_approval_id) REFERENCES dfa_financial_approval (financial_approval_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

ALTER TABLE dsy_external_system_log DROP CONSTRAINT external_system_data_export_type_check;
ALTER TABLE dsy_external_system_log ADD CONSTRAINT external_system_data_export_type_check CHECK (data_export_type in ('ECBA', 'EAS', 'EASAP', 'ESB', 'PF', 'RE', 'IFDB', 'SDH', 'BD', 'FT', 'FA', 'DIALOG'));
