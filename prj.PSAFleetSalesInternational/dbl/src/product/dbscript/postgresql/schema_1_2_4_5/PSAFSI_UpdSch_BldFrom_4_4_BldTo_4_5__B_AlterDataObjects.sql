/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/


CREATE SEQUENCE s_dpr_profitability_study_message
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_profitability_study_message_parameter
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE dpr_profitability_study_message(
 profitability_study_message_id Integer NOT NULL,
 profitability_study_id Integer NOT NULL,
 message_type Character(1) NOT NULL
        CONSTRAINT message_type_check CHECK (message_type in ('I', 'W', 'E')),
 message_code Character varying(30),
 resource_key Character varying(300) NOT NULL,
 default_message Text,
 sort_order Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_profitability_study_message_1 ON dpr_profitability_study_message (profitability_study_id)
;

ALTER TABLE dpr_profitability_study_message ADD CONSTRAINT pk_dpr_profitability_study_message PRIMARY KEY (profitability_study_message_id)
;

ALTER TABLE dpr_profitability_study_message ADD CONSTRAINT ak_dpr_profitability_study_message_1 UNIQUE (profitability_study_id,sort_order)
;

CREATE TRIGGER ti_dpr_profitability_study_message
  BEFORE INSERT
  ON dpr_profitability_study_message
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_profitability_study_message
  BEFORE UPDATE
  ON dpr_profitability_study_message
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_profitability_study_message_parameter(
 profitability_study_message_parameter_id Integer NOT NULL,
 profitability_study_message_id Integer NOT NULL,
 string_value Text,
 integer_value Integer,
 date_value Timestamp(3),
 sort_order Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_profitability_study_message_parameter_1 CHECK ((string_value is not null and integer_value is null and date_value is null) and
(string_value is null and integer_value is not null and date_value is null) and
(string_value is null and integer_value is null and date_value is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_profitability_study_message_parameter_1 ON dpr_profitability_study_message_parameter (profitability_study_message_id)
;

ALTER TABLE dpr_profitability_study_message_parameter ADD CONSTRAINT pk_dpr_profitability_study_message_parameter PRIMARY KEY (profitability_study_message_parameter_id)
;

ALTER TABLE dpr_profitability_study_message_parameter ADD CONSTRAINT ak_dpr_profitability_study_message_parameter_1 UNIQUE (profitability_study_message_id,sort_order)
;

CREATE TRIGGER ti_dpr_profitability_study_message_parameter
  BEFORE INSERT
  ON dpr_profitability_study_message_parameter
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_profitability_study_message_parameter
  BEFORE UPDATE
  ON dpr_profitability_study_message_parameter
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

ALTER TABLE dpr_profitability_study_message ADD CONSTRAINT rel_dpr_profitability_study_message_1 FOREIGN KEY (profitability_study_id) REFERENCES dpr_profitability_study (profitability_study_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_profitability_study_message_parameter ADD CONSTRAINT rel_dpr_profitability_study_message_parameter_1 FOREIGN KEY (profitability_study_message_id) REFERENCES dpr_profitability_study_message (profitability_study_message_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
