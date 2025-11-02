/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/


CREATE SEQUENCE s_dpr_opportunity
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_opportunity_protocol
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE dpr_opportunity(
 opportunity_id Integer NOT NULL,
 customer_id Integer NOT NULL,
 market_mandant_id Integer NOT NULL,
 opportunity_code Character varying(30) NOT NULL,
 opportunity_type Character(1) NOT NULL,
 opportunity_state Character(1) NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_opportunity_1 ON dpr_opportunity (customer_id)
;

CREATE INDEX idx_dpr_opportunity_2 ON dpr_opportunity (market_mandant_id)
;

ALTER TABLE dpr_opportunity ADD CONSTRAINT pk_dpr_opportunity PRIMARY KEY (opportunity_id)
;

ALTER TABLE dpr_opportunity ADD CONSTRAINT ak_dpr_opportunity_1 UNIQUE (opportunity_code)
;

CREATE TRIGGER ti_dpr_opportunity
  BEFORE INSERT
  ON dpr_opportunity
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_opportunity
  BEFORE UPDATE
  ON dpr_opportunity
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_opportunity_protocol(
 opportunity_protocol_id Integer NOT NULL,
 opportunity_id Integer NOT NULL,
 protocol_id Integer NOT NULL,
 protocol_request_id Integer,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_opportunity_protocol_1 ON dpr_opportunity_protocol (opportunity_id)
;

CREATE INDEX idx_dpr_opportunity_protocol_2 ON dpr_opportunity_protocol (protocol_id)
;

CREATE INDEX idx_dpr_opportunity_protocol_3 ON dpr_opportunity_protocol (protocol_request_id)
;

ALTER TABLE dpr_opportunity_protocol ADD CONSTRAINT pk_dpr_opportunity_protocol PRIMARY KEY (opportunity_protocol_id)
;

ALTER TABLE dpr_opportunity_protocol ADD CONSTRAINT ak_dpr_protocol_opportunity_1 UNIQUE (opportunity_id,protocol_id)
;

CREATE TRIGGER ti_dpr_opportunity_protocol
  BEFORE INSERT
  ON dpr_opportunity_protocol
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_opportunity_protocol
  BEFORE UPDATE
  ON dpr_opportunity_protocol
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


ALTER TABLE dpr_opportunity ADD CONSTRAINT rel_dpr_opportunity_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_opportunity ADD CONSTRAINT rel_dpr_opportunity_2 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_opportunity_protocol ADD CONSTRAINT rel_dpr_opportunity_protocol_1 FOREIGN KEY (opportunity_id) REFERENCES dpr_opportunity (opportunity_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_opportunity_protocol ADD CONSTRAINT rel_dpr_opportunity_protocol_2 FOREIGN KEY (protocol_id) REFERENCES dpr_protocol (protocol_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_opportunity_protocol ADD CONSTRAINT rel_dpr_opportunity_protocol_3 FOREIGN KEY (protocol_request_id) REFERENCES dpr_protocol_request (protocol_request_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
