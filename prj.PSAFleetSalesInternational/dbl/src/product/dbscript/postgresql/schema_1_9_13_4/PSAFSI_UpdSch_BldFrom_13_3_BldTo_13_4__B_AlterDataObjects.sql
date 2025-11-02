/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_protocol_modification_descriptor_for_grid;

CREATE SEQUENCE s_dpr_protocol_mass_modification_car_model_trn
  INCREMENT BY 1
  START WITH 1000000
  NO MAXVALUE
  NO MINVALUE
  CACHE 20
;

ALTER TABLE dpr_protocol_mass_operation ADD definition_change_date Timestamp(3);


ALTER TABLE dpr_protocol_operation_descriptor ADD execution_state Character(1) 
    CONSTRAINT protocol_operation_execution_state_check CHECK (execution_state in ('N', 'P', 'D', 'E'));

begin transaction;

update dpr_protocol_operation_descriptor
set execution_state = case when (select pmo.operation_state from dpr_protocol_mass_operation pmo where pmo.protocol_mass_operation_id = dpr_protocol_operation_descriptor.protocol_mass_operation_id) in ('E', 'C') then 'D' else 'N' end; 

commit;

ALTER TABLE dpr_protocol_operation_descriptor ALTER COLUMN execution_state SET NOT NULL;


ALTER TABLE dpr_protocol_modification_descriptor ADD execution_state Character(1) 
    CONSTRAINT protocol_operation_execution_state_check CHECK (execution_state in ('N', 'P', 'D', 'E'));

ALTER TABLE dpr_protocol_modification_descriptor ADD protocol_mass_operation_definition_change_date Timestamp(3);
ALTER TABLE dpr_protocol_modification_descriptor ADD is_rejected Boolean;
ALTER TABLE dpr_protocol_modification_descriptor ADD rejection_comment Text;

begin transaction;

update dpr_protocol_modification_descriptor
set execution_state = 'N', is_rejected = false;

commit;

ALTER TABLE dpr_protocol_modification_descriptor ALTER COLUMN execution_state SET NOT NULL;
ALTER TABLE dpr_protocol_modification_descriptor ALTER COLUMN is_rejected SET NOT NULL;
ALTER TABLE dpr_protocol_modification_descriptor ADD CONSTRAINT check_dpr_protocol_modification_descriptor_2 CHECK ((is_rejected = true or rejection_comment is not null) or
(is_rejected = false or rejection_comment is null));



CREATE UNIQUE INDEX uidx_dpr_protocol_modification_descriptor_1 ON dpr_protocol_modification_descriptor_trn (protocol_modification_descriptor_id,transaction_id)
  WHERE protocol_modification_descriptor_id is not null
;

CREATE UNIQUE INDEX uidx_dpr_protocol_modification_descriptor_2 ON dpr_protocol_modification_descriptor_trn (protocol_mass_operation_id,protocol_id,transaction_id)
  WHERE protocol_mass_operation_id is not null and protocol_id is not null
;


ALTER TABLE dpr_protocol_update_mass_modification ADD original_valid_since Timestamp(3);

begin transaction;

update dpr_protocol_update_mass_modification
set original_valid_since = valid_since;

commit;

ALTER TABLE dpr_protocol_update_mass_modification ALTER COLUMN original_valid_since SET NOT NULL;




CREATE TABLE dpr_protocol_mass_modification_car_model_trn
(
  protocol_mass_modification_car_model_trn_id Integer NOT NULL,
  protocol_mass_modification_car_model_id Integer NOT NULL,
  transaction_id Integer NOT NULL,
  car_model_update_rule Character(1)
    CONSTRAINT protocol_mass_modification_car_model_update_rule_check CHECK (car_model_update_rule in ('R', 'C', 'B', 'T', 'N')),
  discount_basis_type Character(1)
    CONSTRAINT protocol_mass_modification_discount_basis_type_check CHECK (discount_basis_type in ('P', 'C', 'A')),
  discount Numeric(5,2),
  original_change_date Timestamp(3),
  create_date Timestamp(3),
  create_user_id Integer,
  change_date Timestamp(3),
  change_user_id Integer
)
WITH (
  autovacuum_enabled=true)
;


CREATE INDEX idx_dpr_protocol_mass_modification_car_model_trn_1 ON dpr_protocol_mass_modification_car_model_trn (protocol_mass_modification_car_model_id)
;


CREATE INDEX idx_dpr_protocol_mass_modification_car_model_trn_2 ON dpr_protocol_mass_modification_car_model_trn (transaction_id)
;


ALTER TABLE dpr_protocol_mass_modification_car_model_trn ADD CONSTRAINT pk_dpr_protocol_mass_modification_car_model_trn PRIMARY KEY (protocol_mass_modification_car_model_trn_id)
;


ALTER TABLE dpr_protocol_mass_modification_car_model_trn ADD CONSTRAINT ak_dpr_protocol_mass_modification_car_model_trn_1 UNIQUE (protocol_mass_modification_car_model_id,transaction_id)
;


CREATE TRIGGER ti_dpr_protocol_mass_modification_car_model_trn
  BEFORE INSERT
  ON dpr_protocol_mass_modification_car_model_trn
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_insert()
;


CREATE TRIGGER tu_dpr_protocol_mass_modification_car_model_trn
  BEFORE UPDATE
  ON dpr_protocol_mass_modification_car_model_trn
  FOR EACH ROW
  EXECUTE PROCEDURE check_before_update()
;



CREATE VIEW v_protocol_modification_descriptor_for_grid AS
  select 
    pmd.protocol_modification_descriptor_id as protocol_modification_descriptor_id,
    pmd.protocol_mass_operation_id as protocol_mass_operation_id,
    mm.market_id as market_id, 
    mm.mandant_id as mandant_id,  
    mm.market_mandant_id as market_mandant_id,
    mk.market_name as market_name,
    md.mandant_code as mandant_code,   
    c.customer_id as customer_id,           
    c.customer_code as customer_code,
    c.customer_national_ident as customer_national_ident,
    c.customer_legal_name as customer_legal_name,
    p.protocol_id as protocol_id,       
    p.protocol_code as protocol_code,  
    pt.protocol_type_name as protocol_type_name,
    pt.protocol_level as protocol_level,
    pt.protocol_sales_type as protocol_sales_type,   
    (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
     from dpr_protocol_promo_code ppc       
          join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
     where ppc.protocol_id = p.protocol_id) as promo_codes,
    p.valid_since as valid_since,
    p.valid_until as valid_until,      
    p.protocol_state as protocol_state,
    false as is_financial_approval,
    false as is_profitability_study,
    null as estimated_rbcv_percentage,
    resolveDisplayName(pau.first_name, pau.last_name) as added_by_user_name,
    pmd.added_at as added_at,
    pmd.protocol_validity_change_type as protocol_validity_change_type,
    pmd.is_car_model_overlapping as is_car_model_overlapping,
    pmd.data_consistency_state as data_consistency_state,
    case when pmd.data_consistency_state = 'U' then false
         else case when p.change_date = pmd.protocol_change_date then true else false end 
    end as is_protocol_up_to_date,
    case when exists (select 1 from dpr_protocol_operation_descriptor_message podm where podm.protocol_modification_descriptor_id = pmd.protocol_modification_descriptor_id) then true else false end is_message,
    pmd.is_rejected as is_rejected,
    pmd.rejection_comment as rejection_comment 
    
  from dpr_protocol_modification_descriptor pmd
       join dpr_protocol p on (p.protocol_id = pmd.protocol_id) 
       join dcu_customer c on (c.customer_id = p.customer_id)   
       join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
       join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id) 
       join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)  
       join lsy_market mk on (mk.market_id = mm.market_id)
       join lsy_mandant md on (md.mandant_id = mm.mandant_id)
       join dsy_user pau on (pau.user_id = pmd.added_by)    
            
;


ALTER TABLE dpr_protocol_mass_modification_car_model_trn
  ADD CONSTRAINT rel_dpr_protocol_mass_modification_car_model_trn_1
    FOREIGN KEY (protocol_mass_modification_car_model_id)
    REFERENCES dpr_protocol_mass_modification_car_model (protocol_mass_modification_car_model_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_mass_modification_car_model_trn
  ADD CONSTRAINT rel_dpr_protocol_mass_modification_car_model_trn_2
    FOREIGN KEY (transaction_id)
    REFERENCES dsy_transaction (transaction_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;


