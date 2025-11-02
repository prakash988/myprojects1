/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_lsy_payment_term_lead_time
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lsy_payment_term_lead_time_restriction
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lsy_payment_term_lead_time_type
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_lsy_payment_term_lead_time_type_restriction
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dcu_customer_payment_term
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;



ALTER TABLE dcu_customer ADD current_customer_payment_term_id Integer;
CREATE INDEX idx_dcu_customer_22 ON dcu_customer (current_customer_payment_term_id);


CREATE TABLE lsy_payment_term_lead_time(
 payment_term_lead_time_id Integer NOT NULL,
 payment_term_lead_time_code Character varying(3) NOT NULL,
 lead_time_in_days Integer NOT NULL,
 active Boolean NOT NULL,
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

CREATE INDEX idx_lsy_payment_term_lead_time_1 ON lsy_payment_term_lead_time (created_by)
;

CREATE INDEX idx_lsy_payment_term_lead_time_2 ON lsy_payment_term_lead_time (changed_by)
;

ALTER TABLE lsy_payment_term_lead_time ADD CONSTRAINT pk_lsy_payment_term_lead_time PRIMARY KEY (payment_term_lead_time_id)
;

ALTER TABLE lsy_payment_term_lead_time ADD CONSTRAINT ak_lsy_payment_term_lead_time_1 UNIQUE (payment_term_lead_time_code)
;

ALTER TABLE lsy_payment_term_lead_time ADD CONSTRAINT ak_lsy_payment_term_lead_time_2 UNIQUE (lead_time_in_days)
;

CREATE TRIGGER ti_lsy_payment_term_lead_time
  BEFORE INSERT
  ON lsy_payment_term_lead_time
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_payment_term_lead_time
  BEFORE UPDATE
  ON lsy_payment_term_lead_time
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lsy_payment_term_lead_time_restriction(
 payment_term_lead_time_restriction_id Integer NOT NULL,
 payment_term_lead_time_id Integer NOT NULL,
 market_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_lsy_payment_term_lead_time_restriction_1 ON lsy_payment_term_lead_time_restriction (payment_term_lead_time_id)
;

CREATE INDEX idx_lsy_payment_term_lead_time_restriction_2 ON lsy_payment_term_lead_time_restriction (market_id)
;

ALTER TABLE lsy_payment_term_lead_time_restriction ADD CONSTRAINT pk_lsy_payment_term_lead_time_restriction PRIMARY KEY (payment_term_lead_time_restriction_id)
;

ALTER TABLE lsy_payment_term_lead_time_restriction ADD CONSTRAINT ak_lsy_payment_term_lead_time_restriction_1 UNIQUE (payment_term_lead_time_id,market_id)
;

CREATE TRIGGER ti_lsy_payment_term_lead_time_restriction
  BEFORE INSERT
  ON lsy_payment_term_lead_time_restriction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_payment_term_lead_time_restriction
  BEFORE UPDATE
  ON lsy_payment_term_lead_time_restriction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lsy_payment_term_lead_time_type(
 payment_term_lead_time_type_id Integer NOT NULL,
 payment_term_lead_time_type_code Character varying(3) NOT NULL,
 payment_term_lead_time_type_name Character varying(50) NOT NULL,
 active Boolean NOT NULL,
 is_default Boolean NOT NULL,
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

CREATE INDEX idx_lsy_payment_term_lead_time_type_1 ON lsy_payment_term_lead_time_type (created_by)
;

CREATE INDEX idx_lsy_payment_term_lead_time_type_2 ON lsy_payment_term_lead_time_type (changed_by)
;

ALTER TABLE lsy_payment_term_lead_time_type ADD CONSTRAINT pk_lsy_payment_term_lead_time_type PRIMARY KEY (payment_term_lead_time_type_id)
;

ALTER TABLE lsy_payment_term_lead_time_type ADD CONSTRAINT ak_lsy_payment_term_lead_time_type_1 UNIQUE (payment_term_lead_time_type_code)
;

ALTER TABLE lsy_payment_term_lead_time_type ADD CONSTRAINT ak_lsy_payment_term_lead_time_type_2 UNIQUE (payment_term_lead_time_type_name)
;

CREATE TRIGGER ti_lsy_payment_term_lead_time_type
  BEFORE INSERT
  ON lsy_payment_term_lead_time_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_payment_term_lead_time_type
  BEFORE UPDATE
  ON lsy_payment_term_lead_time_type
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE lsy_payment_term_lead_time_type_restriction(
 payment_term_lead_time_type_restriction_id Integer NOT NULL,
 payment_term_lead_time_type_id Integer NOT NULL,
 market_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_lsy_payment_term_lead_time_type_restriction_1 ON lsy_payment_term_lead_time_type_restriction (payment_term_lead_time_type_id)
;

CREATE INDEX idx_lsy_payment_term_lead_time_type_restriction_2 ON lsy_payment_term_lead_time_type_restriction (market_id)
;

ALTER TABLE lsy_payment_term_lead_time_type_restriction ADD CONSTRAINT pk_lsy_payment_term_lead_time_type_restriction PRIMARY KEY (payment_term_lead_time_type_restriction_id)
;

ALTER TABLE lsy_payment_term_lead_time_type_restriction ADD CONSTRAINT ak_lsy_payment_term_lead_time_type_restriction_1 UNIQUE (payment_term_lead_time_type_id,market_id)
;

CREATE TRIGGER ti_lsy_payment_term_lead_time_type_restriction
  BEFORE INSERT
  ON lsy_payment_term_lead_time_type_restriction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lsy_payment_term_lead_time_type_restriction
  BEFORE UPDATE
  ON lsy_payment_term_lead_time_type_restriction
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dcu_customer_payment_term(
 customer_payment_term_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 payment_term_lead_time_type_id Integer NOT NULL,
 payment_term_lead_time_id Integer,
 valid_since Timestamp(3) NOT NULL,
 valid_until Timestamp(3) NOT NULL,
 state Character(1) NOT NULL
        CONSTRAINT customer_payment_term_state_check CHECK (state in ('P', 'R', 'L', 'A', 'E', 'C')),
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

CREATE INDEX idx_dcu_customer_payment_term_1 ON dcu_customer_payment_term (customer_id)
;

CREATE INDEX idx_dcu_customer_payment_term_2 ON dcu_customer_payment_term (payment_term_lead_time_type_id)
;

CREATE INDEX idx_dcu_customer_payment_term_3 ON dcu_customer_payment_term (payment_term_lead_time_id)
;

CREATE INDEX idx_dcu_customer_payment_term_4 ON dcu_customer_payment_term (created_by)
;

CREATE INDEX idx_dcu_customer_payment_term_5 ON dcu_customer_payment_term (changed_by)
;

ALTER TABLE dcu_customer_payment_term ADD CONSTRAINT pk_dcu_customer_payment_term PRIMARY KEY (customer_payment_term_id)
;

CREATE TRIGGER ti_dcu_customer_payment_term
  BEFORE INSERT
  ON dcu_customer_payment_term
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dcu_customer_payment_term
  BEFORE UPDATE
  ON dcu_customer_payment_term
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE lsy_payment_term_lead_time ADD CONSTRAINT rel_lsy_payment_term_lead_time_1 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lsy_payment_term_lead_time ADD CONSTRAINT rel_lsy_payment_term_lead_time_2 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lsy_payment_term_lead_time_restriction ADD CONSTRAINT rel_lsy_payment_term_lead_time_restriction_1 FOREIGN KEY (payment_term_lead_time_id) REFERENCES lsy_payment_term_lead_time (payment_term_lead_time_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lsy_payment_term_lead_time_restriction ADD CONSTRAINT rel_lsy_payment_term_lead_time_restriction_2 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lsy_payment_term_lead_time_type ADD CONSTRAINT rel_lsy_payment_term_lead_time_type_1 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lsy_payment_term_lead_time_type ADD CONSTRAINT rel_lsy_payment_term_lead_time_type_2 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lsy_payment_term_lead_time_type_restriction ADD CONSTRAINT rel_lsy_payment_term_lead_time_type_restriction_1 FOREIGN KEY (payment_term_lead_time_type_id) REFERENCES lsy_payment_term_lead_time_type (payment_term_lead_time_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lsy_payment_term_lead_time_type_restriction ADD CONSTRAINT rel_lsy_payment_term_lead_time_type_restriction_2 FOREIGN KEY (market_id) REFERENCES lsy_market (market_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_payment_term ADD CONSTRAINT rel_dcu_customer_payment_term_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_payment_term ADD CONSTRAINT rel_dcu_customer_payment_term_2 FOREIGN KEY (payment_term_lead_time_type_id) REFERENCES lsy_payment_term_lead_time_type (payment_term_lead_time_type_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_payment_term ADD CONSTRAINT rel_dcu_customer_payment_term_3 FOREIGN KEY (payment_term_lead_time_id) REFERENCES lsy_payment_term_lead_time (payment_term_lead_time_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_payment_term ADD CONSTRAINT rel_dcu_customer_payment_term_4 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer_payment_term ADD CONSTRAINT rel_dcu_customer_payment_term_5 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_22 FOREIGN KEY (current_customer_payment_term_id) REFERENCES dcu_customer_payment_term (customer_payment_term_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
