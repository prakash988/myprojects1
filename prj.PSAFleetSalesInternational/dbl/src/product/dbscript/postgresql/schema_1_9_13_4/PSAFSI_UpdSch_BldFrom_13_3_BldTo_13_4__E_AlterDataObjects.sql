/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_task_executor ADD executor_name Character varying(100);


DROP VIEW v_protocol_creation_descriptor_for_grid;

CREATE VIEW v_protocol_creation_descriptor_for_grid AS
  select 
    pod.protocol_operation_descriptor_id as protocol_operation_descriptor_id,
    pod.protocol_mass_operation_id as protocol_mass_operation_id,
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
    coalesce(pod.tco_code, p.tco_code) as tco_code,     
    coalesce(pod.cash_ccb_code, p.cash_ccb_code) as cash_ccb_code,     
    coalesce(pod.leaser_ccb_code, p.leaser_ccb_code) as leaser_ccb_code,  
    coalesce(
     (select string_agg(podpc.promo_code, ', ' order by podpc.promo_code)
      from dpr_protocol_operation_descriptor_promo_code podpc       
      where podpc.protocol_operation_descriptor_id = pod.protocol_operation_descriptor_id),
     (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
     from dpr_protocol_promo_code ppc       
          join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
     where ppc.protocol_id = p.protocol_id)) as promo_codes,       
    coalesce(pod.protocol_dealer_access_type, p.dealer_access_type) as protocol_dealer_access_type, 
    coalesce(
     (select string_agg(podd.dealer_number, ', ' order by podd.dealer_number)
      from dpr_protocol_operation_descriptor_dealer podd       
      where podd.protocol_operation_descriptor_id = pod.protocol_operation_descriptor_id),
     (select string_agg(d.dealer_number, ', ' order by d.dealer_number)
      from dpr_protocol_dealer_access pda
           join dsy_dealer d on (d.dealer_id = pda.dealer_id)
      where pda.protocol_id = p.protocol_id and pda.is_particular_dealer = true and pda.is_deleted = false)) as dealer_numbers,
    coalesce(
     (select string_agg(podl.customer_national_ident, ', ' order by podl.customer_national_ident)
      from dpr_protocol_operation_descriptor_leaser podl       
      where podl.protocol_operation_descriptor_id = pod.protocol_operation_descriptor_id),
     (select string_agg(c.customer_national_ident, ', ' order by c.customer_national_ident)
      from dpr_protocol_leaser pl
           join dcu_customer_leaser cl on (cl.customer_leaser_id = pl.customer_leaser_id)
           join dcu_customer c on (c.customer_id = cl.leaser_customer_id)
      where pl.protocol_id = p.protocol_id and pl.is_deleted = false)) as leasers,
    case when exists (select 1 from dpr_protocol_operation_descriptor_message podm where podm.protocol_operation_descriptor_id = pod.protocol_operation_descriptor_id) then true else false end is_message,
    pod.execution_state as execution_state 
  
  from dpr_protocol_operation_descriptor pod
       left outer join dcu_customer c on (c.customer_id = pod.customer_id)    
       left outer join dpr_protocol p on (p.protocol_id = pod.protocol_id)
;



DROP VIEW v_protocol_modification_descriptor_for_grid;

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
    pmd.execution_state as execution_state,  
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
