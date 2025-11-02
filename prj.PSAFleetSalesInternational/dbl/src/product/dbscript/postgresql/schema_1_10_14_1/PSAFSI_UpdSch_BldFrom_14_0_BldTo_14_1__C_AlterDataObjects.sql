/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_protocol_creation_descriptor_for_grid;
DROP VIEW v_protocol_authorization_inconsistency_for_grid;

ALTER TABLE dpr_protocol_creation_descriptor ADD added_by Integer;
ALTER TABLE dpr_protocol_creation_descriptor ADD added_at Timestamp(3);
ALTER TABLE dpr_protocol_creation_descriptor ADD execution_result Text;
ALTER TABLE dpr_protocol_creation_descriptor ADD protocol_type_id Integer;
ALTER TABLE dpr_protocol_creation_descriptor ADD customer_change_date Timestamp(3);
ALTER TABLE dpr_protocol_creation_descriptor ADD protocol_mass_operation_definition_change_date Timestamp(3);

begin transaction;

update dpr_protocol_creation_descriptor pcd
set added_by = x.created_by,
    added_at = x.created_at,
    protocol_type_id = x.protocol_type_id,
    customer_change_date = (select x.change_date from dcu_customer x where x.customer_id = pcd.customer_id),
    protocol_mass_operation_definition_change_date = x.definition_change_date 

from (
  select 
	pmo.protocol_mass_operation_id,
	pmo.created_by,
	pmo.created_at,
	pbc.protocol_type_id,
	pmo.definition_change_date
  from dpr_protocol_mass_operation pmo	
	   join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = pmo.protocol_base_condition_id) 
) x
where x.protocol_mass_operation_id = pcd.protocol_mass_operation_id;

commit;

ALTER TABLE dpr_protocol_creation_descriptor ALTER COLUMN added_by SET NOT NULL;
ALTER TABLE dpr_protocol_creation_descriptor ALTER COLUMN added_at SET NOT NULL;
ALTER TABLE dpr_protocol_creation_descriptor ALTER COLUMN protocol_type_id SET NOT NULL;

ALTER TABLE dpr_protocol_creation_descriptor ADD CONSTRAINT check_dpr_protocol_creation_descriptor_2 CHECK (data_consistency_state = 'U' or customer_id is null or customer_change_date is not null);
ALTER TABLE dpr_protocol_creation_descriptor ADD CONSTRAINT check_dpr_protocol_creation_descriptor_3 CHECK (execution_state in ('D', 'E') or execution_result is null);

CREATE INDEX idx_dpr_protocol_creation_descriptor_7 ON dpr_protocol_creation_descriptor (protocol_type_id);
CREATE INDEX idx_dpr_protocol_creation_descriptor_8 ON dpr_protocol_creation_descriptor (added_by);



CREATE VIEW v_protocol_authorization_inconsistency_for_grid AS
  select 
    par.protocol_authorization_restriction_id || '_' || pbccm.protocol_base_condition_car_model_id as protocol_authorization_inconsistency_ident,       
    mm.market_id as market_id, 
    mm.mandant_id as mandant_id,  
    mm.market_mandant_id as market_mandant_id,
    mk.market_name as market_name,
    md.mandant_code as mandant_code,
    pa.protocol_authorization_id as protocol_authorization_id,
    pa.protocol_authorization_level as protocol_authorization_level, 
    cm.car_model_id as car_model_id, 
    cm.car_model_code as car_model_code,
    cm.car_model_name as car_model_name,  
    pc.promo_code_id as promo_code_id, 
    pc.promo_code as promo_code,
    pbc.protocol_base_condition_id as protocol_base_condition_id,
    pbccm.default_discount as discount_by_protocol_base_condition,
    pbc.protocol_base_condition_name as protocol_base_condition_name,
    par.protocol_authorization_restriction_id as protocol_authorization_restriction_id,       
    par.restriction_value as discount_by_protocol_authorization
    
  from dpr_protocol_authorization pa
       join lsy_market_mandant mm on (mm.market_mandant_id = pa.market_mandant_id)
       join lsy_market mk on (mk.market_id = mm.market_id)
       join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
       join dpr_protocol_authorization_car_model pacm on (pacm.protocol_authorization_id = pa.protocol_authorization_id)
       join lca_car_model cm on (cm.car_model_id = pacm.car_model_id)
       join dpr_protocol_authorization_restriction par on (par.protocol_authorization_car_model_id = pacm.protocol_authorization_car_model_id)
       join dpr_promo_code pc on (pc.promo_code_id = par.promo_code_id)
       join dpr_protocol_base_condition_promo_code pbcpc on (pbcpc.promo_code_id = pc.promo_code_id)
       join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = pbcpc.protocol_base_condition_id)
       join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id and pbccm.car_model_id = pacm.car_model_id)
  where pa.protocol_authorization_type = 'D' and par.restriction_value < pbccm.default_discount 
;

CREATE VIEW v_protocol_creation_descriptor_for_grid AS
  select 
    pod.protocol_creation_descriptor_id as protocol_creation_descriptor_id,
    pod.protocol_mass_operation_id as protocol_mass_operation_id,   
    mm.market_id as market_id, 
    mm.mandant_id as mandant_id,  
    mm.market_mandant_id as market_mandant_id,
    mk.market_name as market_name,
    md.mandant_code as mandant_code,   
    pod.operation_type as operation_type, 
    pod.data_consistency_state as data_consistency_state, 
    pod.customer_id as customer_id,
    case when c.customer_id is not null then c.customer_national_ident else pod.customer_national_ident end as customer_national_ident,  
    case when c.customer_id is not null then c.customer_legal_name else pod.customer_name end as customer_name,
    p.protocol_id as protocol_id,
    p.protocol_code as protocol_code,
    coalesce(pod.protocol_valid_since, p.valid_since) as protocol_valid_since,
    coalesce(pod.protocol_valid_until, p.valid_until) as protocol_valid_until,
    coalesce(pod.protocol_state, p.protocol_state) as protocol_state,
    case when pod.kam_district_id is not null or pod.sales_area_id is not null then resolveProtocolOwnerAreaName(pod.kam_district_id, pod.sales_area_id)
         when pod.owner_area_name is not null then pod.owner_area_name
         when p.kam_district_id is not null or p.sales_area_id is not null then resolveProtocolOwnerAreaName(p.kam_district_id, p.sales_area_id)
         else null 
    end as protocol_owner_area_name,    
    pt.protocol_type_name as protocol_type_name,
    pt.protocol_level as protocol_level,
    pt.protocol_sales_type as protocol_sales_type,   
    coalesce(pod.tco_code, p.tco_code) as tco_code,     
    coalesce(pod.cash_ccb_code, p.cash_ccb_code) as cash_ccb_code,     
    coalesce(pod.leaser_ccb_code, p.leaser_ccb_code) as leaser_ccb_code,  
    coalesce(
     (select string_agg(podpc.promo_code, ', ' order by podpc.promo_code)
      from dpr_protocol_creation_descriptor_promo_code podpc       
      where podpc.protocol_creation_descriptor_id = pod.protocol_creation_descriptor_id),
     (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
      from dpr_protocol_promo_code ppc       
          join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
       where ppc.protocol_id = p.protocol_id)) as promo_codes,       
    coalesce(pod.protocol_dealer_access_type, p.dealer_access_type) as protocol_dealer_access_type, 
    coalesce(
       (select string_agg(podd.dealer_number, ', ' order by podd.dealer_number)
        from dpr_protocol_creation_descriptor_dealer podd       
        where podd.protocol_creation_descriptor_id = pod.protocol_creation_descriptor_id),
       (select string_agg(d.dealer_number, ', ' order by d.dealer_number)
        from dpr_protocol_dealer_access pda
             join dsy_dealer d on (d.dealer_id = pda.dealer_id)
        where pda.protocol_id = p.protocol_id and pda.is_particular_dealer = true and pda.is_deleted = false)) as dealer_numbers,
    coalesce(
       (select string_agg(podl.customer_national_ident, ', ' order by podl.customer_national_ident)
        from dpr_protocol_creation_descriptor_leaser podl       
        where podl.protocol_creation_descriptor_id = pod.protocol_creation_descriptor_id),
       (select string_agg(c.customer_national_ident, ', ' order by c.customer_national_ident)
        from dpr_protocol_leaser pl
             join dcu_customer_leaser cl on (cl.customer_leaser_id = pl.customer_leaser_id)
             join dcu_customer c on (c.customer_id = cl.leaser_customer_id)
        where pl.protocol_id = p.protocol_id and pl.is_deleted = false)) as leasers,
    resolveDisplayName(pau.first_name, pau.last_name) as added_by_user_name,
    pod.added_at as added_at,   
    case when exists (select 1 from dpr_protocol_operation_descriptor_message podm where podm.protocol_creation_descriptor_id = pod.protocol_creation_descriptor_id) then true else false end is_message,
    pod.execution_state as execution_state
    
  from dpr_protocol_creation_descriptor pod
       join dpr_protocol_type pt on (pt.protocol_type_id = pod.protocol_type_id) 
       join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)  
       join lsy_market mk on (mk.market_id = mm.market_id)
       join lsy_mandant md on (md.mandant_id = mm.mandant_id)     
       join dsy_user pau on (pau.user_id = pod.added_by)       
       left outer join dcu_customer c on (c.customer_id = pod.customer_id)    
       left outer join dpr_protocol p on (p.protocol_id = pod.protocol_id)
;

ALTER TABLE dpr_protocol_creation_descriptor
  ADD CONSTRAINT rel_dpr_protocol_creation_descriptor_7
    FOREIGN KEY (protocol_type_id)
    REFERENCES dpr_protocol_type (protocol_type_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;

ALTER TABLE dpr_protocol_creation_descriptor
  ADD CONSTRAINT rel_dpr_protocol_creation_descriptor_8
    FOREIGN KEY (added_by)
    REFERENCES dsy_user (user_id)
      ON DELETE NO ACTION
      ON UPDATE NO ACTION
;
