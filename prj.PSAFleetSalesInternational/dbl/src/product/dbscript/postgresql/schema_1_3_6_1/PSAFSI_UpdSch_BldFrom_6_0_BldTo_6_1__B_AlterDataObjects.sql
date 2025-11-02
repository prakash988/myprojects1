/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dpr_protocol_request_car_model_option
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_request_car_model_option_trn
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;



ALTER TABLE dsy_transaction ADD parent_transaction_id Integer;

CREATE INDEX idx_dsy_transaction_2 ON dsy_transaction (parent_transaction_id)
;


CREATE TABLE dpr_protocol_request_car_model_option(
 protocol_request_car_model_option_id Integer NOT NULL,
 protocol_request_car_model_id Integer NOT NULL,
 car_model_option_id Integer NOT NULL,
 discount Numeric(4,2),
 discount_amount Numeric(10,2),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_request_car_model_option_1 CHECK ((discount is not null and discount_amount is null) or
(discount is null and discount_amount is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_request_car_model_option_1 ON dpr_protocol_request_car_model_option (protocol_request_car_model_id)
;

CREATE INDEX idx_dpr_protocol_request_car_model_option_2 ON dpr_protocol_request_car_model_option (car_model_option_id)
;

ALTER TABLE dpr_protocol_request_car_model_option ADD CONSTRAINT pk_dpr_protocol_request_car_model_option PRIMARY KEY (protocol_request_car_model_option_id)
;

ALTER TABLE dpr_protocol_request_car_model_option ADD CONSTRAINT ak_dpr_protocol_request_car_model_option_1 UNIQUE (protocol_request_car_model_id,car_model_option_id)
;

CREATE TRIGGER ti_dpr_protocol_request_car_model_option
  BEFORE INSERT
  ON dpr_protocol_request_car_model_option
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_request_car_model_option
  BEFORE UPDATE
  ON dpr_protocol_request_car_model_option
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


CREATE TABLE dpr_protocol_request_car_model_option_trn(
 protocol_request_car_model_option_trn_id Integer NOT NULL,
 protocol_request_car_model_id Integer,
 car_model_option_id Integer,
 protocol_request_car_model_option_id Integer,
 transaction_id Integer NOT NULL,
 discount Numeric(4,2),
 discount_amount Numeric(10,2),
 is_deleted Boolean NOT NULL,
 original_change_date Timestamp(3),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
 CONSTRAINT check_dpr_protocol_car_model_option_trn_1 CHECK ((protocol_request_car_model_id is not null and car_model_option_id is not null and protocol_request_car_model_option_id is null) or
(protocol_request_car_model_id is null and car_model_option_id is null and protocol_request_car_model_option_id is not null)),
  CONSTRAINT check_dpr_protocol_car_model_option_trn_2 CHECK ((protocol_request_car_model_option_id is not null) or (is_deleted = false)),
  CONSTRAINT check_dpr_protocol_car_model_option_trn_3 CHECK ((is_deleted = true and discount is null and discount_amount is null) or
(is_deleted = false and ((discount is not null and discount_amount is null) or (discount is null and discount_amount is not null))))
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_dpr_protocol_request_car_model_option_trn_1 ON dpr_protocol_request_car_model_option_trn (protocol_request_car_model_id,car_model_option_id,transaction_id)
WHERE protocol_request_car_model_id is not null and car_model_option_id is not null
;

CREATE UNIQUE INDEX uidx_dpr_protocol_request_car_model_option_trn_2 ON dpr_protocol_request_car_model_option_trn (protocol_request_car_model_option_id,transaction_id)
WHERE protocol_request_car_model_option_id is not null
;

CREATE INDEX idx_dpr_protocol_request_car_model_option_trn_1 ON dpr_protocol_request_car_model_option_trn (protocol_request_car_model_id)
;

CREATE INDEX idx_dpr_protocol_request_car_model_option_trn_2 ON dpr_protocol_request_car_model_option_trn (car_model_option_id)
;

CREATE INDEX idx_dpr_protocol_request_car_model_option_trn_3 ON dpr_protocol_request_car_model_option_trn (protocol_request_car_model_option_id)
;

CREATE INDEX idx_dpr_protocol_request_car_model_option_trn_4 ON dpr_protocol_request_car_model_option_trn (transaction_id)
;

ALTER TABLE dpr_protocol_request_car_model_option_trn ADD CONSTRAINT pk_dpr_protocol_request_car_model_option_trn PRIMARY KEY (protocol_request_car_model_option_trn_id)
;

CREATE TRIGGER ti_dpr_protocol_request_car_model_option_trn
  BEFORE INSERT
  ON dpr_protocol_request_car_model_option_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_request_car_model_option_trn
  BEFORE UPDATE
  ON dpr_protocol_request_car_model_option_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE VIEW v_car_model_option_for_grid
 AS
select
  cmo.car_model_option_id as car_model_option_id,
  cmo.car_model_option_code as car_model_option_code, 
  cmo.car_model_option_name as car_model_option_name, 
  cmo.car_model_option_type as car_model_option_type,
  cmo.price as price
  
from lca_car_model_option cmo
;


DROP VIEW v_protocol_car_model_option_for_grid
;
CREATE VIEW v_protocol_car_model_option_for_grid
 AS
select
  pcmo.protocol_car_model_option_id as protocol_car_model_option_id,
  pcmo.protocol_car_model_id as protocol_car_model_id,   
  cmo.car_model_option_id as car_model_option_id, 
  cmo.car_model_option_code as car_model_option_code, 
  cmo.car_model_option_name as car_model_option_name, 
  cmo.car_model_option_type as car_model_option_type,
  cmo.price as price,
  pcmo.discount as discount, 
  pcmo.discount_amount as discount_amount,
  pcmo.change_date as protocol_car_model_option_change_date    
  
from dpr_protocol_car_model_option pcmo
     join lca_car_model_option cmo on (cmo.car_model_option_id = pcmo.car_model_option_id)
;



ALTER TABLE dsy_transaction ADD CONSTRAINT rel_dsy_transaction_2 FOREIGN KEY (parent_transaction_id) REFERENCES dsy_transaction (transaction_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_car_model_option ADD CONSTRAINT rel_dpr_protocol_request_car_model_option_1 FOREIGN KEY (protocol_request_car_model_id) REFERENCES dpr_protocol_request_car_model (protocol_request_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_car_model_option ADD CONSTRAINT rel_dpr_protocol_request_car_model_option_2 FOREIGN KEY (car_model_option_id) REFERENCES lca_car_model_option (car_model_option_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_car_model_option_trn ADD CONSTRAINT rel_dpr_protocol_request_car_model_option_trn_1 FOREIGN KEY (protocol_request_car_model_id) REFERENCES dpr_protocol_request_car_model (protocol_request_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_car_model_option_trn ADD CONSTRAINT rel_dpr_protocol_request_car_model_option_trn_2 FOREIGN KEY (car_model_option_id) REFERENCES lca_car_model_option (car_model_option_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_car_model_option_trn ADD CONSTRAINT rel_dpr_protocol_request_car_model_option_trn_3 FOREIGN KEY (protocol_request_car_model_option_id) REFERENCES dpr_protocol_request_car_model_option (protocol_request_car_model_option_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_request_car_model_option_trn ADD CONSTRAINT rel_dpr_protocol_request_car_model_option_trn_4 FOREIGN KEY (transaction_id) REFERENCES dsy_transaction (transaction_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

