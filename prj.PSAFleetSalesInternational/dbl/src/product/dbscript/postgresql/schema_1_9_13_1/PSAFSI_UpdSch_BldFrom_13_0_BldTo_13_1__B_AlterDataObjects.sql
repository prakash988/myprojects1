/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_protocol_mass_operation_for_grid;

ALTER TABLE dpr_protocol_base_condition DROP CONSTRAINT ak_dpr_protocol_base_condition_3;
ALTER TABLE dpr_protocol_base_condition DROP CONSTRAINT ak_dpr_protocol_base_condition_2;
ALTER TABLE dpr_protocol_base_condition DROP CONSTRAINT ak_dpr_protocol_base_condition_1;
ALTER TABLE dpr_protocol_base_condition ADD CONSTRAINT ak_dpr_protocol_base_condition_1 UNIQUE (protocol_base_condition_code);


ALTER TABLE dpr_protocol_mass_operation ADD operation_name Character varying(100);

begin transaction;

update dpr_protocol_mass_operation
set operation_name = (select pbc.protocol_base_condition_name from dpr_protocol_base_condition pbc where pbc.protocol_base_condition_id = dpr_protocol_mass_operation.protocol_base_condition_id);

commit;

ALTER TABLE dpr_protocol_mass_operation DROP CONSTRAINT protocol_mass_operation_type_check;
ALTER TABLE dpr_protocol_mass_operation DROP CONSTRAINT check_dpr_protocol_mass_operation_1;

ALTER TABLE dpr_protocol_mass_operation ADD CONSTRAINT protocol_mass_operation_type_check CHECK (operation_type in ('PC', 'PU', 'AL', 'TP'));

ALTER TABLE dpr_protocol_mass_operation ADD CONSTRAINT check_dpr_protocol_mass_operation_1 CHECK ((market_id is not null and protocol_base_condition_id is null and operation_type in ('AL', 'TP')) or
(market_id is null and protocol_base_condition_id is not null and operation_type in ('PC', 'PU')));

ALTER TABLE dpr_protocol_mass_operation ALTER COLUMN operation_name SET NOT NULL;



ALTER TABLE dpr_protocol_operation_descriptor_message DROP CONSTRAINT ak_dpr_protocol_operation_descriptor_message_1;

ALTER TABLE dpr_protocol_operation_descriptor_message ALTER COLUMN protocol_operation_descriptor_id DROP NOT NULL;
ALTER TABLE dpr_protocol_operation_descriptor_message ADD protocol_modification_descriptor_id Integer;

ALTER TABLE dpr_protocol_operation_descriptor_message ADD CONSTRAINT check_dpr_protocol_operation_descriptor_message_2 CHECK ((protocol_operation_descriptor_id is not null and protocol_modification_descriptor_id is null) or
(protocol_operation_descriptor_id is null and protocol_modification_descriptor_id is not null));

CREATE UNIQUE INDEX uidx_dpr_protocol_operation_descriptor_message_1 ON dpr_protocol_operation_descriptor_message (protocol_operation_descriptor_id,sort_order)
  WHERE protocol_operation_descriptor_id is not null;

CREATE UNIQUE INDEX uidx_dpr_protocol_operation_descriptor_message_2 ON dpr_protocol_operation_descriptor_message (protocol_modification_descriptor_id,sort_order)
  WHERE protocol_modification_descriptor_id is not null;

CREATE INDEX idx_dpr_protocol_operation_descriptor_message_3 ON dpr_protocol_operation_descriptor_message (protocol_modification_descriptor_id);


ALTER TABLE dpr_protocol_modification_descriptor ADD added_by Integer NOT NULL;
ALTER TABLE dpr_protocol_modification_descriptor ADD added_at Timestamp(3) NOT NULL;
ALTER TABLE dpr_protocol_modification_descriptor ADD data_consistency_state Character(1) NOT NULL;
ALTER TABLE dpr_protocol_modification_descriptor ADD CONSTRAINT protocol_operation_data_consistency_state_check CHECK (data_consistency_state in ('U', 'O', 'I', 'W', 'E'));
ALTER TABLE dpr_protocol_modification_descriptor ADD protocol_change_date Timestamp(3);

ALTER TABLE dpr_protocol_modification_descriptor ADD CONSTRAINT check_dpr_protocol_modification_descriptor_1 CHECK (data_consistency_state = 'U' or protocol_change_date is not null);

CREATE INDEX idx_dpr_protocol_modification_descriptor_3 ON dpr_protocol_modification_descriptor (added_by);



CREATE VIEW v_protocol_mass_operation_for_grid AS
  select
    pmo.protocol_mass_operation_id as protocol_mass_operation_id,
    mk.market_id as market_id,
    mk.market_name as market_name,
    pbc.protocol_base_condition_id as protocol_base_condition_id,
    pbc.protocol_base_condition_name as protocol_base_condition_name,  
    pmo.operation_name as operation_name,
    pmo.operation_type as operation_type, 
    pmo.operation_state as operation_state, 
    resolveDisplayName(osu.first_name, osu.last_name) as operation_state_changed_by_user_name,
    pmo.operation_state_changed_at as operation_state_changed_at,
    pmo.document_id as document_id,                                             
    (select count(*) from dpr_protocol_modification_descriptor pmd where pmd.protocol_mass_operation_id = pmo.protocol_mass_operation_id) as protocol_count,
    (select count(*) from dpr_protocol_modification_descriptor pmd where pmd.protocol_mass_operation_id = pmo.protocol_mass_operation_id and pmd.data_consistency_state = 'E') as protocol_with_errors_count,
    (select count(*) from dpr_protocol_modification_descriptor pmd where pmd.protocol_mass_operation_id = pmo.protocol_mass_operation_id and pmd.data_consistency_state = 'W') as protocol_with_warnings_count,
    resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
    pmo.created_at as created_at,
    resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
    pmo.changed_at as changed_at,
    resolveDisplayName(che.first_name, che.last_name) as executed_by_user_name,
    pmo.executed_at as executed_at
    
  from dpr_protocol_mass_operation pmo
       left outer join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = pmo.protocol_base_condition_id)
       left outer join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
       left outer join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)
       join lsy_market mk on (mk.market_id = coalesce(pmo.market_id, mm.market_id)) 
       join dsy_user osu on (osu.user_id = pmo.operation_state_changed_by)
       join dsy_user cru on (cru.user_id = pmo.created_by)
       join dsy_user chu on (chu.user_id = pmo.changed_by)
       left outer join dsy_user che on (che.user_id = pmo.executed_by)
  
  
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
    resolveDisplayName(pau.first_name, pau.last_name) as added_by_user_name,
    pmd.added_at as added_at,
    pmd.data_consistency_state as data_consistency_state,
    case when pmd.data_consistency_state = 'U' then false
         else case when p.change_date = pmd.protocol_change_date then true else false end 
    end as is_protocol_up_to_date,
    case when exists (select 1 from dpr_protocol_operation_descriptor_message podm where podm.protocol_modification_descriptor_id = pmd.protocol_modification_descriptor_id) then true else false end is_message
    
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

CREATE VIEW v_available_protocol_mass_modification_protocol_for_grid AS
  select 
    p.protocol_id as protocol_id,       
    mm.market_id as market_id, 
    mm.mandant_id as mandant_id,  
    mm.market_mandant_id as market_mandant_id,
    mk.market_name as market_name,
    md.mandant_code as mandant_code,   
    c.customer_id as customer_id,           
    c.customer_code as customer_code,
    c.customer_national_ident as customer_national_ident,
    c.customer_legal_name as customer_legal_name,
    p.protocol_code as protocol_code,  
    pt.protocol_type_name as protocol_type_name,
    pt.protocol_level as protocol_level,
    pt.protocol_sales_type as protocol_sales_type,   
    (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
     from dpr_protocol_promo_code ppc       
          join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
     where ppc.protocol_id = p.protocol_id) as promo_codes,
    resolveProtocolOwnerUserName(p.kam_district_id, p.sales_area_id) as owner_user_name,
    p.valid_since as valid_since,
    p.valid_until as valid_until,      
    p.protocol_state as protocol_state,
    p.is_confidential as is_confidential,
    resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
    p.changed_at as changed_at
    
  from dpr_protocol p
       join dcu_customer c on (c.customer_id = p.customer_id)   
       join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
       join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id) 
       join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)  
       join lsy_market mk on (mk.market_id = mm.market_id)
       join lsy_mandant md on (md.mandant_id = mm.mandant_id)
       join dsy_user chu on (chu.user_id = p.changed_by)    
            
;


ALTER TABLE dpr_protocol_modification_descriptor
  ADD CONSTRAINT rel_dpr_protocol_modification_descriptor_3
    FOREIGN KEY (added_by)
    REFERENCES dsy_user (user_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_operation_descriptor_message
  ADD CONSTRAINT rel_dpr_protocol_operation_descriptor_message_3
    FOREIGN KEY (protocol_modification_descriptor_id)
    REFERENCES dpr_protocol_modification_descriptor (protocol_modification_descriptor_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;
