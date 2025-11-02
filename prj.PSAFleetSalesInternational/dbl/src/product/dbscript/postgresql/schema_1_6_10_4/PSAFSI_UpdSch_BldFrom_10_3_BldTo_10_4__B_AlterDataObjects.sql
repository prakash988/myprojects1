/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/


DROP VIEW v_protocol_base_condition_car_model_version_for_grid;
DROP VIEW v_protocol_base_condition_car_model_trn_for_grid;
DROP VIEW v_protocol_base_condition_car_model_for_grid;

CREATE SEQUENCE s_efa_external_financial_approval
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_efa_external_financial_approval_document
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_dfa_financial_approval_property
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_efa_external_financial_approval_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;
CREATE SEQUENCE s_efa_external_financial_approval_document_log
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;


ALTER TABLE dpr_protocol_base_condition_car_model DROP CONSTRAINT check_dpr_protocol_base_condition_car_model_2;
ALTER TABLE dpr_protocol_base_condition_car_model ADD is_default_car_model_version_defined Boolean;

begin transaction;

update dpr_protocol_base_condition_car_model 
set is_default_car_model_version_defined = case when default_car_model_version_id is not null then true else false end;

commit;

ALTER TABLE dpr_protocol_base_condition_car_model ALTER COLUMN is_default_car_model_version_defined SET NOT NULL;

ALTER TABLE dpr_protocol_base_condition_car_model ADD CONSTRAINT check_dpr_protocol_base_condition_car_model_2 CHECK ((protocol_id is null and (is_default_car_model_version_defined = true or default_car_model_version_id is null)) or 
(is_default_car_model_version_defined = false and default_car_model_version_id is null) );


ALTER TABLE dpr_protocol_base_condition_car_model_trn ADD is_default_car_model_version_defined Boolean;

ALTER TABLE dpr_protocol_base_condition_car_model_trn 
  ADD CONSTRAINT check_dpr_protocol_base_condition_car_model_trn_4 CHECK (is_default_car_model_version_defined = true or default_car_model_version_id is null);


CREATE TABLE efa_external_financial_approval(
 external_financial_approval_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 financial_approval_id Integer NOT NULL,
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

CREATE UNIQUE INDEX uidx_efa_external_financial_approval_1 ON efa_external_financial_approval (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_efa_external_financial_approval_1 ON efa_external_financial_approval (external_system_id)
;

CREATE INDEX idx_efa_external_financial_approval_2 ON efa_external_financial_approval (financial_approval_id)
;

CREATE INDEX idx_efa_external_financial_approval_3 ON efa_external_financial_approval (last_external_export_log_id)
;

CREATE INDEX idx_efa_external_financial_approval_4 ON efa_external_financial_approval (market_mandant_id)
;

ALTER TABLE efa_external_financial_approval ADD CONSTRAINT pk_efa_external_financial_approval PRIMARY KEY (external_financial_approval_id)
;

ALTER TABLE efa_external_financial_approval ADD CONSTRAINT ak_efa_external_financial_approval_1 UNIQUE (external_system_id,financial_approval_id)
;

CREATE TRIGGER ti_efa_external_financial_approval
  BEFORE INSERT
  ON efa_external_financial_approval
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_efa_external_financial_approval
  BEFORE UPDATE
  ON efa_external_financial_approval
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE efa_external_financial_approval_log(
 external_financial_approval_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_financial_approval_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_efa_external_financial_approval_log_1 ON efa_external_financial_approval_log (external_system_log_id)
;

CREATE INDEX idx_efa_external_financial_approval_log_2 ON efa_external_financial_approval_log (external_financial_approval_id)
;

ALTER TABLE efa_external_financial_approval_log ADD CONSTRAINT pk_efa_external_financial_approval_log PRIMARY KEY (external_financial_approval_log_id)
;

ALTER TABLE efa_external_financial_approval_log ADD CONSTRAINT ak_efa_external_financial_approval_log_1 UNIQUE (external_system_log_id,external_financial_approval_id)
;

CREATE TRIGGER ti_efa_external_financial_approval_log
  BEFORE INSERT
  ON efa_external_financial_approval_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_efa_external_financial_approval_log
  BEFORE UPDATE
  ON efa_external_financial_approval_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE efa_external_financial_approval_document_log(
 external_financial_approval_document_log_id Integer NOT NULL,
 external_system_log_id Integer NOT NULL,
 external_financial_approval_document_id Integer NOT NULL,
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer
)
WITH (
 autovacuum_enabled=true)
;

CREATE INDEX idx_efa_external_financial_approval_document_log_1 ON efa_external_financial_approval_document_log (external_system_log_id)
;

CREATE INDEX idx_efa_external_financial_approval_document_log_2 ON efa_external_financial_approval_document_log (external_financial_approval_document_id)
;

ALTER TABLE efa_external_financial_approval_document_log ADD CONSTRAINT pk_efa_external_financial_approval_document_log PRIMARY KEY (external_financial_approval_document_log_id)
;

ALTER TABLE efa_external_financial_approval_document_log ADD CONSTRAINT ak_efa_external_financial_approval_document_log_1 UNIQUE (external_system_log_id,external_financial_approval_document_id)
;

CREATE TRIGGER ti_efa_external_financial_approval_document_log
  BEFORE INSERT
  ON efa_external_financial_approval_document_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_efa_external_financial_approval_document_log
  BEFORE UPDATE
  ON efa_external_financial_approval_document_log
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;



CREATE TABLE efa_external_financial_approval_document(
 external_financial_approval_document_id Integer NOT NULL,
 external_system_id Integer NOT NULL,
 financial_approval_document_id Integer NOT NULL,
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

CREATE UNIQUE INDEX uidx_efa_external_financial_approval_document_1 ON efa_external_financial_approval_document (external_system_id,market_mandant_id,external_data_ident)
WHERE external_data_ident is not null
;

CREATE INDEX idx_efa_external_financial_approval_document_1 ON efa_external_financial_approval_document (external_system_id)
;

CREATE INDEX idx_efa_external_financial_approval_document_2 ON efa_external_financial_approval_document (financial_approval_document_id)
;

CREATE INDEX idx_efa_external_financial_approval_document_3 ON efa_external_financial_approval_document (last_external_export_log_id)
;

CREATE INDEX idx_efa_external_financial_approval_document_4 ON efa_external_financial_approval_document (market_mandant_id)
;

ALTER TABLE efa_external_financial_approval_document ADD CONSTRAINT pk_efa_external_financial_approval_document PRIMARY KEY (external_financial_approval_document_id)
;

ALTER TABLE efa_external_financial_approval_document ADD CONSTRAINT ak_efa_external_financial_approval_document_1 UNIQUE (external_system_id,financial_approval_document_id)
;

CREATE TRIGGER ti_efa_external_financial_approval_document
  BEFORE INSERT
  ON efa_external_financial_approval_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_efa_external_financial_approval_document
  BEFORE UPDATE
  ON efa_external_financial_approval_document
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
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


CREATE VIEW v_protocol_base_condition_car_model_for_grid
 AS
select 
  pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id,
  pbccm.protocol_base_condition_id as protocol_base_condition_id,
  cm.car_model_id as car_model_id,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  pbccm.default_discount as default_discount,
  pbccm.default_dealer_rest_margin as default_dealer_rest_margin,
  pbccm.default_dealer_rest_margin_amount as default_dealer_rest_margin_amount,  
  pbccm.is_default_car_model_version_defined as is_default_car_model_version_defined,
  dcmv.car_model_version_id as default_car_model_version_id,
  ecmv.car_model_version_code as default_car_model_version_code,  
  ecmv.car_model_version_name as default_car_model_version_name, 
  pbccm.sort_order as sort_order,
  pbccm.change_date as change_date
  
from dpr_protocol_base_condition_car_model pbccm
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)
     left outer join lca_car_model_version dcmv on (dcmv.car_model_version_id = (case when pbccm.is_default_car_model_version_defined then pbccm.default_car_model_version_id else cm.default_car_model_version_id end))
     left outer join eca_external_car_model_version ecmv on (ecmv.external_car_model_version_id = dcmv.external_car_model_version_id)
where pbccm.protocol_id is null    

;


CREATE VIEW v_protocol_base_condition_car_model_version_for_grid
 AS
select
  cmv.car_model_version_id as car_model_version_id,
  pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id, 
  cmv.car_model_id as car_model_id,
  cmv.external_car_model_version_id as external_car_model_version_id,   
  cmv.car_model_version_code as car_model_version_code,
  cmv.car_model_version_name as car_model_version_name,
  cmv.state as state,  
  cmv.is_significant as is_significant,
  case when pbccm.is_default_car_model_version_defined = false then cmv.is_default_version 
       when pbccm.default_car_model_version_id = cmv.car_model_version_id then true 
       else false 
  end as is_default_version,
  cmv.car_line_code as car_line_code,
  cmv.car_body_code as car_body_code,
  cmv.car_design_code as car_design_code,
  cmv.car_engine_code as car_engine_code,
  cmv.car_gear_box_code as car_gear_box_code,
  cmv.car_country_code as car_country_code,
  cmv.car_customer_segment_code as car_customer_segment_code,
  cmv.car_model_year_code as car_model_year_code,
  cmv.car_model_year_version_code as car_model_year_version_code,
  cmv.car_utilization_code as car_utilization_code,
  cmv.car_fuel_code as car_fuel_code,
  cmv.car_tax_code as car_tax_code,  
  cmv.commercial_car_model_code as commercial_car_model_code,
  cmv.commercial_car_model_version_code as commercial_car_model_version_code,
  cmv.car_model_serie_code as car_model_serie_code,
  cmv.car_model_special_serie_code as car_model_special_serie_code,
  cmv.sort_order as sort_order,
  cmv.is_deleted as is_deleted
  
from dpr_protocol_base_condition_car_model pbccm
     join v_car_model_version_for_grid cmv on (cmv.car_model_id = pbccm.car_model_id)
     
;



CREATE VIEW v_protocol_base_condition_car_model_trn_for_grid
 AS
select 
    pbccmt.protocol_base_condition_car_model_trn_id as protocol_base_condition_car_model_trn_id,
    coalesce(pbccm.protocol_base_condition_id, pbccmt.protocol_base_condition_id) as protocol_base_condition_id,
    pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id,
    pbccmt.transaction_id as transaction_id,
    cm.car_model_id as car_model_id,
    cm.car_model_code as car_model_code,
    cm.car_model_name as car_model_name,
    pbccmt.default_discount as default_discount,
    pbccmt.default_dealer_rest_margin as default_dealer_rest_margin,
    pbccmt.default_dealer_rest_margin_amount as default_dealer_rest_margin_amount,  
    pbccmt.is_default_car_model_version_defined as is_default_car_model_version_defined, 
    dcmv.car_model_version_id as default_car_model_version_id,
    ecmv.car_model_version_code as default_car_model_version_code,  
    ecmv.car_model_version_name as default_car_model_version_name,
    pbccmt.is_deleted as is_deleted,
    pbccmt.original_change_date as original_change_date

from dpr_protocol_base_condition_car_model_trn pbccmt
     left join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = pbccmt.protocol_base_condition_car_model_id)
     left outer join lca_car_model cm on (cm.car_model_id = coalesce(pbccmt.car_model_id, pbccm.car_model_id))
     left outer join lca_car_model_version dcmv on (dcmv.car_model_version_id = (case when pbccmt.is_default_car_model_version_defined then pbccmt.default_car_model_version_id else cm.default_car_model_version_id end))
     left outer join eca_external_car_model_version ecmv on (ecmv.external_car_model_version_id = dcmv.external_car_model_version_id)
;



ALTER TABLE efa_external_financial_approval ADD CONSTRAINT rel_efa_external_financial_approval_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval ADD CONSTRAINT rel_efa_external_financial_approval_2 FOREIGN KEY (financial_approval_id) REFERENCES dfa_financial_approval (financial_approval_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval_log ADD CONSTRAINT rel_efa_external_financial_approval_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval_log ADD CONSTRAINT rel_efa_external_financial_approval_log_2 FOREIGN KEY (external_financial_approval_id) REFERENCES efa_external_financial_approval (external_financial_approval_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval ADD CONSTRAINT rel_efa_external_financial_approval_3 FOREIGN KEY (last_external_export_log_id) REFERENCES efa_external_financial_approval_log (external_financial_approval_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval ADD CONSTRAINT rel_efa_external_financial_approval_4 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval_document_log ADD CONSTRAINT rel_efa_external_financial_approval_document_log_2 FOREIGN KEY (external_financial_approval_document_id) REFERENCES efa_external_financial_approval_document (external_financial_approval_document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval_document ADD CONSTRAINT rel_efa_external_financial_approval_document_3 FOREIGN KEY (last_external_export_log_id) REFERENCES efa_external_financial_approval_document_log (external_financial_approval_document_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval_document ADD CONSTRAINT rel_efa_external_financial_approval_document_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval_document ADD CONSTRAINT rel_efa_external_financial_approval_document_2 FOREIGN KEY (financial_approval_document_id) REFERENCES dfa_financial_approval_document (financial_approval_document_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval_document ADD CONSTRAINT rel_efa_external_financial_approval_document_4 FOREIGN KEY (market_mandant_id) REFERENCES lsy_market_mandant (market_mandant_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE efa_external_financial_approval_document_log ADD CONSTRAINT rel_efa_external_financial_approval_document_log_1 FOREIGN KEY (external_system_log_id) REFERENCES dsy_external_system_log (external_system_log_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dfa_financial_approval_property ADD CONSTRAINT rel_dfa_financial_approval_property_1 FOREIGN KEY (financial_approval_id) REFERENCES dfa_financial_approval (financial_approval_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;

