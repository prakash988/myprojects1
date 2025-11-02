/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dfa_financial_approval_email_configuration DROP CONSTRAINT rel_dfa_financial_approval_email_configuration_4;
ALTER TABLE dfa_financial_approval_email_configuration DROP CONSTRAINT rel_dfa_financial_approval_email_configuration_3;
ALTER TABLE dfa_financial_approval_email_configuration DROP CONSTRAINT rel_dfa_financial_approval_email_configuration_2;
ALTER TABLE dfa_financial_approval_email_configuration DROP CONSTRAINT rel_dfa_financial_approval_email_configuration_1;

DROP VIEW v_financial_approval_email_configuration_for_grid;

DROP TRIGGER tu_dfa_financial_approval_email_configuration ON dfa_financial_approval_email_configuration;
DROP TRIGGER ti_dfa_financial_approval_email_configuration ON dfa_financial_approval_email_configuration;

DROP INDEX idx_dfa_financial_approval_email_configuration_4;
DROP INDEX idx_dfa_financial_approval_email_configuration_3;
DROP INDEX idx_dfa_financial_approval_email_configuration_2;
DROP INDEX idx_dfa_financial_approval_email_configuration_1;

DROP INDEX uidx_dfa_financial_approval_email_configuration_1;

ALTER TABLE dfa_financial_approval_email_configuration DROP CONSTRAINT pk_dfa_financial_approval_email_configuration;

ALTER SEQUENCE s_dfa_financial_approval_email_configuration RENAME TO s_dsy_email_template_configuration;

CREATE SEQUENCE s_dsy_email_notification_configuration
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dsy_email_notification_event_type
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dpr_protocol_base_condition ADD ccb_code Character varying(7);

ALTER TABLE dfa_financial_approval_email_configuration DROP CONSTRAINT financial_approval_email_type_check;

ALTER TABLE dfa_financial_approval_email_configuration RENAME TO dsy_email_template_configuration;

ALTER TABLE dsy_email_template_configuration RENAME COLUMN financial_approval_email_configuration_id TO email_template_configuration_id;
ALTER TABLE dsy_email_template_configuration RENAME COLUMN financial_approval_email_type TO email_template_type;

ALTER TABLE dsy_email_template_configuration ADD CONSTRAINT email_template_type_check CHECK (email_template_type in ('FANV', 'FAIV', 'FAVA', 'FAC', 'FAA', 'FAR', 'FARC', 'FAPA',
                        'CPTC', 'CPTIV', 'CPTAC', 'CPTAC', 'CPTAA', 'CPTAR', 'CPTAV', 'CPTAIV', 'CPTAVA'));

CREATE UNIQUE INDEX uidx_dsy_email_template_configuration_1 ON dsy_email_template_configuration (email_template_type,market_id,language_id);

CREATE INDEX idx_dsy_email_template_configuration_1 ON dsy_email_template_configuration (market_id);
CREATE INDEX idx_dsy_email_template_configuration_2 ON dsy_email_template_configuration (language_id);
CREATE INDEX idx_dsy_email_template_configuration_3 ON dsy_email_template_configuration (created_by);
CREATE INDEX idx_dsy_email_template_configuration_4 ON dsy_email_template_configuration (changed_by);

ALTER TABLE dsy_email_template_configuration ADD CONSTRAINT pk_dsy_email_template_configuration PRIMARY KEY (email_template_configuration_id);

CREATE TRIGGER ti_dsy_email_template_configuration
  BEFORE INSERT
  ON dsy_email_template_configuration
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_email_template_configuration
  BEFORE UPDATE
  ON dsy_email_template_configuration
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dsy_email_notification_configuration(
 email_notification_configuration_id Integer NOT NULL,
 user_id Integer,
 email Character varying(100),
 market_id Integer NOT NULL,
 comment Text,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dsy_email_notification_configuration_1 CHECK ((user_id is not null and email is null) or
(user_id is null and email is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dsy_email_notification_configuration_1 ON dsy_email_notification_configuration (user_id)
;

CREATE INDEX idx_dsy_email_notification_configuration_2 ON dsy_email_notification_configuration (market_id)
;

CREATE UNIQUE INDEX uidx_dsy_email_notification_configuration_1 ON dsy_email_notification_configuration (user_id,email,market_id)
;

ALTER TABLE dsy_email_notification_configuration ADD CONSTRAINT pk_dsy_email_notification_configuration PRIMARY KEY (email_notification_configuration_id)
;

CREATE TRIGGER ti_dsy_email_notification_configuration
  BEFORE INSERT
  ON dsy_email_notification_configuration
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_email_notification_configuration
  BEFORE UPDATE
  ON dsy_email_notification_configuration
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dsy_email_notification_event_type(
 email_notification_event_type_id Integer NOT NULL,
 email_notification_configuration_id Integer NOT NULL,
 event_type Character varying(10) NOT NULL
        CONSTRAINT email_notification_event_type_check CHECK (event_type in ('CPTC', 'CPTIV', 'CPTAC', 'CPTAC', 'CPTAA', 'CPTAR', 'CPTAV', 'CPTAIV', 'CPTAVA')),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dsy_email_notification_event_type_1 ON dsy_email_notification_event_type (email_notification_configuration_id)
;

ALTER TABLE dsy_email_notification_event_type ADD CONSTRAINT pk_dsy_email_notification_event_type PRIMARY KEY (email_notification_event_type_id)
;

ALTER TABLE dsy_email_notification_event_type ADD CONSTRAINT ak_dsy_email_notification_event_type_1 UNIQUE (email_notification_configuration_id,event_type)
;

CREATE TRIGGER ti_dsy_email_notification_event_type
  BEFORE INSERT
  ON dsy_email_notification_event_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dsy_email_notification_event_type
  BEFORE UPDATE
  ON dsy_email_notification_event_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE VIEW v_email_template_configuration_for_grid
 AS
select
  etc.email_template_configuration_id as email_template_configuration_id,
  etc.email_template_type as email_template_type,
  mk.market_id as market_id,
  mk.market_name as market_name, 
  l.language_id as language_id,
  l.language_name as language_name,
  etc.subject as subject,
  etc.body as body,            
  etc.body_plain_text as body_plain_text,            
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  etc.created_at as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  etc.changed_at as changed_at
 
 from dsy_email_template_configuration etc  
      left outer join lsy_market mk on (mk.market_id = etc.market_id)
      join lsy_language l on (l.language_id = etc.language_id) 
      join dsy_user cru on (cru.user_id = etc.created_by)
      join dsy_user chu on (chu.user_id = etc.changed_by)
;


ALTER TABLE dsy_email_template_configuration ADD CONSTRAINT rel_dsy_email_template_configuration_1 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_email_template_configuration ADD CONSTRAINT rel_dsy_email_template_configuration_2 FOREIGN KEY (language_id) REFERENCES lsy_language (language_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_email_template_configuration ADD CONSTRAINT rel_dsy_email_template_configuration_3 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_email_template_configuration ADD CONSTRAINT rel_dsy_email_template_configuration_4 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_email_notification_configuration ADD CONSTRAINT rel_dsy_email_notification_configuration_1 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_email_notification_configuration ADD CONSTRAINT rel_dsy_email_notification_configuration_2 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dsy_email_notification_event_type ADD CONSTRAINT rel_dsy_email_notification_event_type_1 FOREIGN KEY (email_notification_configuration_id) REFERENCES dsy_email_notification_configuration (email_notification_configuration_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

