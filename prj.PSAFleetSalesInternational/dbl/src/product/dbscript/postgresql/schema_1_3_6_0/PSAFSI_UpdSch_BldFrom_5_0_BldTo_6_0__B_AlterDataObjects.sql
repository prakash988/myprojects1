/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE eca_external_car_lcdv_code DROP CONSTRAINT rel_eca_external_car_lcdv_code_1;

DROP TRIGGER tu_eca_external_car_lcdv_code ON eca_external_car_lcdv_code;
DROP TRIGGER ti_eca_external_car_lcdv_code ON eca_external_car_lcdv_code;

DROP INDEX idx_eca_external_car_lcdv_code_1;

ALTER TABLE eca_external_car_lcdv_code DROP CONSTRAINT ak_eca_external_car_lcdv_code_1;
ALTER TABLE eca_external_car_lcdv_code DROP CONSTRAINT pk_eca_external_car_lcdv_code;

DROP TABLE eca_external_car_lcdv_code;

DROP SEQUENCE s_eca_external_car_lcdv_code;


CREATE SEQUENCE s_lca_car_model_option
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_car_model_option
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dpr_protocol_car_model_option_trn
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


CREATE TABLE lca_car_model_option(
 car_model_option_id Integer NOT NULL,
 car_model_id Integer,
 car_model_trn_id Integer,
 car_model_option_code Character varying(4) NOT NULL,
 car_model_option_name Character varying(200) NOT NULL,
 car_model_option_type Character(1) NOT NULL
        CONSTRAINT car_model_option_type_check CHECK (car_model_option_type in ('O', 'C', 'P')),
 price Numeric(10,2),
 sort_order Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_lca_car_model_option_1 CHECK ((car_model_id is not null and car_model_trn_id is null) or
(car_model_id is null and car_model_trn_id is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_lca_car_model_option_1 ON lca_car_model_option (car_model_id,car_model_option_code)
WHERE car_model_id is not null
;

CREATE UNIQUE INDEX uidx_lca_car_model_option_2 ON lca_car_model_option (car_model_id,sort_order)
WHERE car_model_id is not null
;

CREATE UNIQUE INDEX uidx_lca_car_model_option_3 ON lca_car_model_option (car_model_trn_id,car_model_option_code)
WHERE car_model_trn_id is not null
;

CREATE UNIQUE INDEX uidx_lca_car_model_option_4 ON lca_car_model_option (car_model_trn_id,sort_order)
WHERE car_model_trn_id is not null
;

CREATE INDEX idx_lca_car_model_option_1 ON lca_car_model_option (car_model_id)
;

CREATE INDEX idx_lca_car_model_option_2 ON lca_car_model_option (car_model_trn_id)
;

ALTER TABLE lca_car_model_option ADD CONSTRAINT pk_lca_car_model_option PRIMARY KEY (car_model_option_id)
;

CREATE TRIGGER ti_lca_car_model_option
  BEFORE INSERT
  ON lca_car_model_option
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_lca_car_model_option
  BEFORE UPDATE
  ON lca_car_model_option
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_car_model_option(
 protocol_car_model_option_id Integer NOT NULL,
 protocol_car_model_id Integer NOT NULL,
 car_model_option_id Integer NOT NULL,
 discount Numeric(4,2),
 discount_amount Numeric(10,2),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_car_model_option_1 CHECK ((discount is not null and discount_amount is null) or
(discount is null and discount_amount is not null))
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_dpr_protocol_car_model_option_1 ON dpr_protocol_car_model_option (protocol_car_model_id)
;

CREATE INDEX idx_dpr_protocol_car_model_option_2 ON dpr_protocol_car_model_option (car_model_option_id)
;

ALTER TABLE dpr_protocol_car_model_option ADD CONSTRAINT pk_dpr_protocol_car_model_option PRIMARY KEY (protocol_car_model_option_id)
;

ALTER TABLE dpr_protocol_car_model_option ADD CONSTRAINT ak_dpr_protocol_car_model_option_1 UNIQUE (protocol_car_model_id,car_model_option_id)
;

CREATE TRIGGER ti_dpr_protocol_car_model_option
  BEFORE INSERT
  ON dpr_protocol_car_model_option
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_car_model_option
  BEFORE UPDATE
  ON dpr_protocol_car_model_option
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE dpr_protocol_car_model_option_trn(
 protocol_car_model_option_trn_id Integer NOT NULL,
 protocol_car_model_id Integer,
 protocol_car_model_trn_id Integer,
 car_model_option_id Integer,
 protocol_car_model_option_id Integer,
 transaction_id Integer NOT NULL,
 discount Numeric(4,2),
 discount_amount Numeric(10,2),
 is_deleted Boolean NOT NULL,
 original_change_date Timestamp(3),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_car_model_option_trn_1 CHECK ((protocol_car_model_id is not null and protocol_car_model_trn_id is null and car_model_option_id is not null and protocol_car_model_option_id is null) or
(protocol_car_model_id is null and protocol_car_model_trn_id is not null and car_model_option_id is not null and protocol_car_model_option_id is null) or
(protocol_car_model_id is null and protocol_car_model_trn_id is null and car_model_option_id is null and protocol_car_model_option_id is not null)),
  CONSTRAINT check_dpr_protocol_car_model_option_trn_2 CHECK ((protocol_car_model_option_id is not null) or (is_deleted = false)),
  CONSTRAINT check_dpr_protocol_car_model_option_trn_3 CHECK ((is_deleted = true and discount is null and discount_amount is null) or
(is_deleted = false and ((discount is not null and discount_amount is null) or (discount is null and discount_amount is not null)))))
WITH (
 autovacuum_enabled=true)
;





CREATE UNIQUE INDEX uidx_dpr_protocol_car_model_option_trn_1 ON dpr_protocol_car_model_option_trn (protocol_car_model_id,car_model_option_id,transaction_id)
WHERE protocol_car_model_id is not null and car_model_option_id is not null
;

CREATE INDEX uidx_dpr_protocol_car_model_option_trn_2 ON dpr_protocol_car_model_option_trn (protocol_car_model_trn_id,car_model_option_id,transaction_id)
WHERE protocol_car_model_trn_id is not null and car_model_option_id is not null
;

CREATE UNIQUE INDEX uidx_dpr_protocol_car_model_option_trn_3 ON dpr_protocol_car_model_option_trn (protocol_car_model_option_id,transaction_id)
WHERE protocol_car_model_option_id is not null
;

CREATE INDEX idx_dpr_protocol_car_model_option_trn_1 ON dpr_protocol_car_model_option_trn (protocol_car_model_id)
;

CREATE INDEX idx_dpr_protocol_car_model_option_trn_2 ON dpr_protocol_car_model_option_trn (protocol_car_model_trn_id)
;

CREATE INDEX idx_dpr_protocol_car_model_option_trn_3 ON dpr_protocol_car_model_option_trn (car_model_option_id)
;

CREATE INDEX idx_dpr_protocol_car_model_option_trn_4 ON dpr_protocol_car_model_option_trn (protocol_car_model_option_id)
;

CREATE INDEX idx_dpr_protocol_car_model_option_trn_5 ON dpr_protocol_car_model_option_trn (transaction_id)
;

ALTER TABLE dpr_protocol_car_model_option_trn ADD CONSTRAINT pk_dpr_protocol_car_model_option_trn PRIMARY KEY (protocol_car_model_option_trn_id)
;

CREATE TRIGGER ti_dpr_protocol_car_model_option_trn
  BEFORE INSERT
  ON dpr_protocol_car_model_option_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_car_model_option_trn
  BEFORE UPDATE
  ON dpr_protocol_car_model_option_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;

CREATE VIEW v_protocol_car_model_option_for_grid
 AS
select
  pcmo.protocol_car_model_option_id as protocol_car_model_option_id,
  pcmo.protocol_car_model_id as protocol_car_model_id,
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


DROP VIEW v_protocol_car_model_for_grid
;
CREATE VIEW v_protocol_car_model_for_grid
 AS
select
  pcm.protocol_car_model_id as protocol_car_model_id, 
  pcm.protocol_id as protocol_id,          
  pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id,  
  pcm.protocol_car_model_code as protocol_car_model_code, 
  pcm.valid_since as valid_since,
  pcm.valid_until as valid_until,
  resolveDataLifecycleState(pcm.valid_since, pcm.valid_until, false) as state,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,    
  cm.lcdv_code as lcdv_code,
  pbccm.sort_order as car_model_sort_order,
  pcm.car_count as car_count,  
  pscm.discount_type as discount_type,   
  pcm.discount as discount,           
  pscm.discount_amount as discount_amount,
  pscm.estimated_rbcv_percentage as estimated_rbcv_percentage,  
  pscm.estimated_rbcv_per_car as estimated_rbcv_per_car,
  psc.currency_symbol as currency_symbol,    
  (select count(*) from lca_car_model_option cmo where cmo.car_model_id = cm.car_model_id) as car_model_option_count,
  (select count(*) from dpr_protocol_car_model_option pcmo where pcmo.protocol_car_model_id = pcm.protocol_car_model_id) as protocol_car_model_option_count,
  pcm.car_model_comment as car_model_comment,
  pcm.premium_comment as premium_comment,  
  pcm.is_fleet_sales_inconsistency as is_fleet_sales_inconsistency,   
  pcm.is_profleets_inconsistency as is_profleets_inconsistency,   
  coalesce(
	  (select count(*) 
	   from dpr_protocol_request_car_model prcm 
	        join dpr_protocol_request pr on (pr.protocol_request_id = prcm.protocol_request_id)
	   where prcm.protocol_car_model_id = pcm.protocol_car_model_id and pr.protocol_request_state in ('C', 'W') and prcm.state in ('P', 'A')), 0) as request_count,  
  pcm.change_date as protocol_car_model_change_date                        

from dpr_protocol_car_model pcm
     join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = pcm.protocol_base_condition_car_model_id)
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)
     left outer join dpr_profitability_study_car_model pscm on (pscm.profitability_study_car_model_id = pcm.profitability_study_car_model_id)
     left outer join dpr_profitability_study ps on (ps.profitability_study_id = pscm.profitability_study_id)
     left outer join lsy_currency psc on (psc.currency_id = ps.currency_id)  
where pcm.is_deleted = false
;


ALTER TABLE lca_car_model_option ADD CONSTRAINT rel_lca_car_model_option_1 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE lca_car_model_option ADD CONSTRAINT rel_lca_car_model_option_2 FOREIGN KEY (car_model_trn_id) REFERENCES lca_car_model_trn (car_model_trn_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_option ADD CONSTRAINT rel_dpr_protocol_car_model_option_1 FOREIGN KEY (protocol_car_model_id) REFERENCES dpr_protocol_car_model (protocol_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_option ADD CONSTRAINT rel_dpr_protocol_car_model_option_2 FOREIGN KEY (car_model_option_id) REFERENCES lca_car_model_option (car_model_option_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_option_trn ADD CONSTRAINT rel_dpr_protocol_car_model_option_trn_1 FOREIGN KEY (protocol_car_model_id) REFERENCES dpr_protocol_car_model (protocol_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_option_trn ADD CONSTRAINT rel_dpr_protocol_car_model_option_trn_2 FOREIGN KEY (protocol_car_model_trn_id) REFERENCES dpr_protocol_car_model_trn (protocol_car_model_trn_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_option_trn ADD CONSTRAINT rel_dpr_protocol_car_model_option_trn_3 FOREIGN KEY (car_model_option_id) REFERENCES lca_car_model_option (car_model_option_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_option_trn ADD CONSTRAINT rel_dpr_protocol_car_model_option_trn_4 FOREIGN KEY (protocol_car_model_option_id) REFERENCES dpr_protocol_car_model_option (protocol_car_model_option_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_car_model_option_trn ADD CONSTRAINT rel_dpr_protocol_car_model_option_trn_5 FOREIGN KEY (transaction_id) REFERENCES dsy_transaction (transaction_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
