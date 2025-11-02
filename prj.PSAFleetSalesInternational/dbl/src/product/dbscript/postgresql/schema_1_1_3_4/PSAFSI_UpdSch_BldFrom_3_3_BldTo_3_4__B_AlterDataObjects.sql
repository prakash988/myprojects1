/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

CREATE FUNCTION resolveProtocolBehaviorType(aProcolCarModelSetType Character(1))
RETURNS Character(1)
 LANGUAGE plpgsql
 VOLATILE
AS
$$
BEGIN
  if (aProcolCarModelSetType = 'S') then
    return 'S';
  end if;
  if (aProcolCarModelSetType = 'C') then
    return 'T';
  end if;    
  
  return null;
END
$$
;


ALTER TABLE lsy_market ADD nsc_name Character varying(100);


ALTER TABLE dsa_sale ADD vehicle_status Character varying(1);
ALTER TABLE dsa_sale ADD  leaser_order_number Character varying(30);
ALTER TABLE dsa_sale ADD  c1st_channel Character varying(30);
ALTER TABLE dsa_sale ADD  deal_line_number Character varying(5);
ALTER TABLE dsa_sale ADD  deal_line_ident Character varying(5);
ALTER TABLE dsa_sale ADD  buyback_type_name Character varying(20);
ALTER TABLE dsa_sale ADD  fleet_code Character varying(6);
ALTER TABLE dsa_sale ADD  payment_method_code Character varying(30);
ALTER TABLE dsa_sale ADD  promotional_operation_1 Character varying(10);
ALTER TABLE dsa_sale ADD  promotional_operation_2 Character varying(10);
ALTER TABLE dsa_sale ADD  promotional_operation_3 Character varying(10);
ALTER TABLE dsa_sale ADD  promotional_operation_4 Character varying(10);
ALTER TABLE dsa_sale ADD  promotional_operation_5 Character varying(10);
ALTER TABLE dsa_sale ADD  financing_company_code Character varying(3);
ALTER TABLE dsa_sale ADD  net_price_without_taxes Numeric(10,2);
ALTER TABLE dsa_sale ADD  net_price_including_taxes Numeric(10,2);
ALTER TABLE dsa_sale ADD  price_without_taxes Numeric(10,2);
ALTER TABLE dsa_sale ADD  price_including_taxes Numeric(10,2);
ALTER TABLE dsa_sale ADD  b2b_discount_without_taxes Numeric(10,2);
ALTER TABLE dsa_sale ADD  b2b_discount_including_taxes Numeric(10,2);
ALTER TABLE dsa_sale ADD  global_discount Numeric(5,2);
ALTER TABLE dsa_sale ADD  global_discount_without_taxes Numeric(10,2);
ALTER TABLE dsa_sale ADD  global_discount_including_taxes Numeric(10,2);
ALTER TABLE dsa_sale ADD  benefits Numeric(10,2);
ALTER TABLE dsa_sale ADD  car Character varying(6);
ALTER TABLE dsa_sale ADD  announced_delivery_date Timestamp(3);
ALTER TABLE dsa_sale ADD  expected_delivery_date Timestamp(3);
ALTER TABLE dsa_sale ADD  deal_create_date Timestamp(3);
ALTER TABLE dsa_sale ADD  warranty_valid_since Timestamp(3);
ALTER TABLE dsa_sale ADD  arcad_actor_code Character varying(7);
ALTER TABLE dsa_sale ADD  c1st_customer_ident Character varying(30);
ALTER TABLE dsa_sale ADD  business_customer_number Character varying(6);
ALTER TABLE dsa_sale ADD  salesman_ident Character varying(30);
ALTER TABLE dsa_sale ADD  countermark Character varying(100);
ALTER TABLE dsa_sale ADD  tenant_type Character varying(1);


DROP VIEW v_protocol_base_condition_for_grid
;
CREATE VIEW v_protocol_base_condition_for_grid
 AS
select 
  pbc.protocol_base_condition_id as protocol_base_condition_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,        
  pbc.protocol_base_condition_code as protocol_base_condition_code,
  pbc.protocol_base_condition_name as protocol_base_condition_name,
  pt.protocol_type_name as protocol_type_name,    
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as protocol_sales_type,     
  resolveProtocolBehaviorType(pt.car_model_set_type) as protocol_behavior_type, 
  cms.car_model_set_id as car_model_set_id,
  cms.car_model_set_code as car_model_set_code,
  cms.car_model_set_name as car_model_set_name,
  (select string_agg(pc.promo_code, ', ') from dpr_protocol_base_condition_promo_code pbcpc join dpr_promo_code pc on (pc.promo_code_id = pbcpc.promo_code_id) where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id and pbcpc.is_default = true) as default_promo_codes, 
  (select string_agg(pc.promo_code, ', ') from dpr_protocol_base_condition_promo_code pbcpc join dpr_promo_code pc on (pc.promo_code_id = pbcpc.promo_code_id) where pbcpc.protocol_base_condition_id = pbc.protocol_base_condition_id and pbcpc.is_default = false) as available_promo_codes, 
  pbc.valid_since as valid_since,
  pbc.valid_until as valid_until,
  resolveProtocolBaseConditionLifecycleState(pbc.valid_since, pbc.valid_until, pbc.is_prepared) as state,
  (select count(*) from dpr_protocol_base_condition_car_model pbccm where pbccm.protocol_base_condition_id = pbc.protocol_base_condition_id and pbccm.protocol_id is null) as car_model_count,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name, 
  pbc.create_date as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name, 
  pbc.changed_at as changed_at,
  pbc.document_id as document_id,
  d.name as document_name

from dpr_protocol_base_condition pbc
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join lca_car_model_set cms on (cms.car_model_set_id = pbc.car_model_set_id)
     left outer join dsy_user cru on (cru.user_id = pbc.created_by)  
     left outer join dsy_user chu on (chu.user_id = pbc.changed_by)  
     left outer join dre_document d on (d.document_id = pbc.document_id)

;



DROP VIEW v_protocol_type_for_grid
;
CREATE VIEW v_protocol_type_for_grid
 AS
select 
  pt.protocol_type_id as protocol_type_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,            
  pt.protocol_type_code as protocol_type_code,
  pt.protocol_type_name as protocol_type_name,
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as protocol_sales_type,  
  pt.protocol_buyback_type as protocol_buyback_type,    
  resolveProtocolBehaviorType(pt.car_model_set_type) as protocol_behavior_type, 
  (case pt.active when true then 'A' else 'I' end) as state, 
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  pt.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  pt.changed_at as changed_at   

from dpr_protocol_type pt 
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)
     left outer join dsy_user cru on (cru.user_id = pt.created_by)  
     left outer join dsy_user chu on (chu.user_id = pt.changed_by)  

;



DROP VIEW v_protocol_for_grid
;
CREATE VIEW v_protocol_for_grid
 AS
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
  null as parent_customer_id,
  null as parent_customer_name,  
  p.protocol_code as protocol_code,  
  pt.protocol_type_name as protocol_type_name,
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as protocol_sales_type,   
  resolveProtocolBehaviorType(pt.car_model_set_type) as protocol_behavior_type, 
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_codes,
  (select string_agg(pc.promo_code_name, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_code_names,     
  resolveProtocolOwnerUserId(p.kam_district_id, p.sales_area_id) as owner_user_id,
  resolveProtocolOwnerUserName(p.kam_district_id, p.sales_area_id) as owner_user_name,
  resolveProtocolOwnerAreaName(p.kam_district_id, p.sales_area_id) as owner_area_name,
  p.valid_since as valid_since,
  p.valid_until as valid_until,      
  p.protocol_state as protocol_state,
  resolveDisplayName(psu.first_name, psu.last_name) as protocol_state_changed_by_user_name,
  p.protocol_state_changed_at as protocol_state_changed_at,    
  case when p.protocol_state in ('P', 'B', 'W') then true else false end as is_open_protocol_state, 
  p.responsible_user_group as responsible_user_group, 
  0 as current_car_count,
  0 as target_car_count,
  p.comment as comment,     
  p.dealer_access_type as dealer_access_type, 
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  p.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  p.changed_at as changed_at 
  
from dpr_protocol p
     join dcu_customer c on (c.customer_id = p.customer_id)   
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     join dsy_user psu on (psu.user_id = p.protocol_state_changed_by)
     join dsy_user cru on (cru.user_id = p.created_by)
     join dsy_user chu on (chu.user_id = p.changed_by)

;



DROP VIEW v_sales_analysis_for_grid
;
CREATE VIEW v_sales_analysis_for_grid
 AS
select
  s.sale_id as sale_id,
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  s.customer_id as customer_id,
  s.leaser_customer_id as leaser_customer_id,
  s.protocol_id as protocol_id,
  s.protocol_car_model_id as protocol_car_model_id,
  s.dealer_id as dealer_id,
  case when s.deal_number is null then 'Indirect' else 'Direct' end as sales_type,
  case when s.deal_number is not null or pc.promo_code_id is not null then true else false end as is_b2b_sale,
  s.order_number as order_number,
  s.leaser_order_number as leaser_order_number,
  s.order_date as order_date,
  s.protocol_code as protocol_code,
  s.dealer_number as dealer_number,
  s.promo_code_1 as promo_code_1,
  s.promo_code_2 as promo_code_2,    
  s.c1st_channel as c1st_channel,
  s.channel as channel,
  s.sub_channel as sub_channel,
  s.sub_sub_channel as sub_sub_channel,
  s.deal_number as deal_number,     
  s.deal_line_number as deal_line_number,
  s.deal_line_ident as deal_line_ident,
  s.buyback_type as buyback_type,
  s.buyback_type_name as buyback_type_name,     
  s.fleet_code as fleet_code,
  s.payment_method_code as payment_method_code,
  s.promotional_operation_1 as promotional_operation_1,
  s.promotional_operation_2 as promotional_operation_2,
  s.promotional_operation_3 as promotional_operation_3,
  s.promotional_operation_4 as promotional_operation_4,
  s.promotional_operation_5 as promotional_operation_5,
  s.financing_company_code as financing_company_code,
  s.net_price_without_taxes as net_price_without_taxes,
  s.net_price_including_taxes as net_price_including_taxes,
  s.price_without_taxes as price_without_taxes,
  s.price_including_taxes as price_including_taxes,
  s.b2b_discount as b2b_discount,
  s.b2b_discount_without_taxes as b2b_discount_without_taxes,
  s.b2b_discount_including_taxes as b2b_discount_including_taxes,
  s.global_discount as global_discount,
  s.global_discount_without_taxes as global_discount_without_taxes,
  s.global_discount_including_taxes as global_discount_including_taxes,
  s.benefits as benefits,
  s.car as car,
  s.caf as caf,
  s.vin as vin,
  s.vehicle_status as vehicle_status,
  s.lcdv_code as lcdv_code,
  s.registration_number as registration_number,
  s.registration_date as registration_date,
  s.sales_date as sales_date,
  s.sales_cancellation_date as sales_cancellation_date,
  s.announced_delivery_date as announced_delivery_date,
  s.expected_delivery_date as expected_delivery_date,
  s.deal_create_date as deal_create_date,
  s.warranty_valid_since as warranty_valid_since,

  ecmv.car_model_version_name as car_model_version_name,
  ecmv.car_line_code as car_line_code,
  ecl.car_line_name as car_line_name,
  ecmv.car_body_code as car_body_code,
  ecmv.car_design_code as car_design_code,
  ecmv.car_engine_code as car_engine_code,
  ecmv.car_gear_box_code as car_gear_box_code,
  ecmv.car_country_code as car_country_code,
  ecmv.car_customer_segment_code as car_customer_segment_code,
  ecmv.car_model_year_code as car_model_year_code,
  ecmv.car_utilization_code as car_utilization_code,
  ecmv.car_fuel_code as car_fuel_code,
                
  s.arcad_actor_code as arcad_actor_code,
  s.c1st_customer_ident as c1st_customer_ident,
  s.business_customer_number as business_customer_number,
  s.salesman_ident as salesman_ident,
  s.countermark as countermark,
  s.tenant_type as tenant_type,

  s.contact_company_name as contact_company_name,
  s.contact_tva as contact_tva,          
  case when s.contact_customer_id is not null then true else false end as is_contact_customer_exists,
  s.contact_customer_id as contact_customer_id, 
  cc.customer_code as contact_customer_code,
  cc.customer_legal_name as contact_customer_legal_name,
  case when s.contact_protocol_id is not null then true else false end as is_contact_protocol_exists,
  s.contact_protocol_id as contact_protocol_id, 
  cp.protocol_code as contact_protocol_code,
  cpt.protocol_type_name as contact_protocol_type_name,
  case when s.protocol_id = cp.protocol_id then true else false end as is_contact_protocol_matches,
  case when s.contact_protocol_car_model_id is not null then true else false end as is_contact_protocol_car_model_exists,

  s.r_contact_company_name as r_contact_company_name,
  s.r_contact_tva as r_contact_tva,
  case when s.r_contact_customer_id is not null then true else false end as is_r_contact_customer_exists,
  s.r_contact_customer_id as r_contact_customer_id, 
  rcc.customer_code as r_contact_customer_code,
  rcc.customer_legal_name as r_contact_customer_legal_name,
  case when s.r_contact_protocol_id is not null then true else false end as is_r_contact_protocol_exists,
  s.r_contact_protocol_id as r_contact_protocol_id, 
  rcp.protocol_code as r_contact_protocol_code,
  rcpt.protocol_type_name as r_contact_protocol_type_name,
  case when s.protocol_id = rcp.protocol_id then true else false end as is_r_contact_protocol_matches,
  case when s.r_contact_protocol_car_model_id is not null then true else false end as is_r_contact_protocol_car_model_exists,

  s.direct_customer_rrdi as direct_customer_rrdi,
  case when s.direct_customer_id is not null then true else false end as is_direct_customer_exists,
  s.direct_customer_id as direct_customer_id, 
  dc.customer_code as direct_customer_code,
  dc.customer_legal_name as direct_customer_legal_name,
  case when s.direct_protocol_id is not null then true else false end as is_direct_protocol_exists,
  s.direct_protocol_id as direct_protocol_id, 
  dp.protocol_code as direct_protocol_code,
  dpt.protocol_type_name as direct_protocol_type_name,
  case when s.protocol_id = dp.protocol_id then true else false end as is_direct_protocol_matches,
  case when s.direct_protocol_car_model_id is not null then true else false end as is_direct_protocol_car_model_exists,

  s.direct_leaser_customer_rrdi as direct_leaser_customer_rrdi,
  case when s.direct_leaser_customer_id is not null then true else false end as is_direct_leaser_customer_exists,
  s.direct_leaser_customer_id as direct_leaser_customer_id, 
  dlc.customer_code as direct_leaser_customer_code,
  dlc.customer_legal_name as direct_leaser_customer_legal_name,
  case when s.direct_leaser_protocol_id is not null then true else false end as is_direct_leaser_protocol_exists,
  s.direct_leaser_protocol_id as direct_leaser_protocol_id, 
  dlp.protocol_code as direct_leaser_protocol_code,
  dlpt.protocol_type_name as direct_leaser_protocol_type_name,
  case when s.protocol_id = dlp.protocol_id then true else false end as is_direct_leaser_protocol_matches,
  case when s.direct_leaser_protocol_car_model_id is not null then true else false end as is_direct_leaser_protocol_car_model_exists,

  s.subscriber_direct_customer_rrdi as subscriber_direct_customer_rrdi,
  case when s.subscriber_direct_customer_id is not null then true else false end as is_subscriber_direct_customer_exists,
  s.subscriber_direct_customer_id as subscriber_direct_customer_id, 
  sdc.customer_code as subscriber_direct_customer_code,
  sdc.customer_legal_name as subscriber_direct_customer_legal_name,
  case when s.subscriber_direct_protocol_id is not null then true else false end as is_subscriber_direct_protocol_exists,
  s.subscriber_direct_protocol_id as subscriber_direct_protocol_id, 
  sdp.protocol_code as subscriber_direct_protocol_code,
  sdpt.protocol_type_name as subscriber_direct_protocol_type_name,
  case when s.protocol_id = sdp.protocol_id then true else false end as is_subscriber_direct_protocol_matches,
  case when s.subscriber_direct_protocol_car_model_id is not null then true else false end as is_subscriber_direct_protocol_car_model_exists,
  
  case when s.direct_customer_rrdi = s.subscriber_direct_customer_rrdi then true else false end as subscriber_direct_is_customer,
  case when s.direct_leaser_customer_rrdi = s.subscriber_direct_customer_rrdi then true else false end as subscriber_direct_is_leaser

from dsa_sale s
     join lsy_market_mandant mm on (mm.market_mandant_id = s.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     left outer join dpr_promo_code pc on (pc.market_mandant_id = s.market_mandant_id and pc.promo_code = s.promo_code_1 and s.order_date between pc.valid_since and pc.valid_until)
     left outer join eca_external_car_model_version ecmv on (ecmv.market_mandant_id = s.market_mandant_id and ecmv.lcdv_code = s.lcdv_code)
     left outer join eca_external_car_line ecl on (ecl.market_mandant_id = ecmv.market_mandant_id and ecl.car_line_code = ecmv.car_line_code)
     left outer join dcu_customer cc on (cc.customer_id = s.contact_customer_id)
     left outer join dpr_protocol cp on (cp.protocol_id = s.contact_protocol_id)
     left outer join dpr_protocol_base_condition cpbc on (cpbc.protocol_base_condition_id = cp.protocol_base_condition_id)
     left outer join dpr_protocol_type cpt on (cpt.protocol_type_id = cpbc.protocol_type_id)
     left outer join dcu_customer rcc on (rcc.customer_id = s.r_contact_customer_id)
     left outer join dpr_protocol rcp on (rcp.protocol_id = s.r_contact_protocol_id)
     left outer join dpr_protocol_base_condition rcpbc on (rcpbc.protocol_base_condition_id = rcp.protocol_base_condition_id)
     left outer join dpr_protocol_type rcpt on (rcpt.protocol_type_id = rcpbc.protocol_type_id)
     left outer join dcu_customer dc on (dc.customer_id = s.direct_customer_id)
     left outer join dpr_protocol dp on (dp.protocol_id = s.direct_protocol_id)
     left outer join dpr_protocol_base_condition dpbc on (dpbc.protocol_base_condition_id = dp.protocol_base_condition_id)
     left outer join dpr_protocol_type dpt on (dpt.protocol_type_id = dpbc.protocol_type_id)
     left outer join dcu_customer dlc on (dlc.customer_id = s.direct_leaser_customer_id)
     left outer join dpr_protocol dlp on (dlp.protocol_id = s.direct_leaser_protocol_id)
     left outer join dpr_protocol_base_condition dlpbc on (dlpbc.protocol_base_condition_id = dlp.protocol_base_condition_id)
     left outer join dpr_protocol_type dlpt on (dlpt.protocol_type_id = dlpbc.protocol_type_id)
     left outer join dcu_customer sdc on (sdc.customer_id = s.subscriber_direct_customer_id)
     left outer join dpr_protocol sdp on (sdp.protocol_id = s.subscriber_direct_protocol_id)
     left outer join dpr_protocol_base_condition sdpbc on (sdpbc.protocol_base_condition_id = sdp.protocol_base_condition_id)
     left outer join dpr_protocol_type sdpt on (sdpt.protocol_type_id = sdpbc.protocol_type_id)

;



DROP VIEW v_external_cronos_sale
;
CREATE VIEW v_external_cronos_sale
 AS
select 
  cf1x.cronos_cf1x_id as cronos_cf1x_id,
  cf1x.market_mandant_id as market_mandant_id,
  case when cf1x.num_aff is null then 'Indirect' else 'Direct' end as sales_type,
  cf1x.ccf as order_number,
  case when cf1x.num_aff is null then cf1x.co_cdc_commde_leaser else af1x.ref_cli end as leaser_order_number,
  case when cf1x.num_aff is null then cf1x.date_creation_bdc else af1x.date_bdc end as order_date,
  case when cf1x.num_aff is null then cf1x.co_cdc_proto_id_prt else af1x.code_proto end as protocol_code,
  case when cf1x.num_aff is null then ecdc.co_en_code else null end as dealer_number,
  case when cf1x.num_aff is null then cf1x.promo1 else af1x.ope_promo1 end as promo_code_1,
  case when cf1x.num_aff is null then cf1x.promo2 else af1x.ope_promo2 end as promo_code_2,
  case when cf1x.num_aff is null then cf1x.co_trn_codigo_out else null end as c1st_channel,
  case when cf1x.num_aff is null then cf1x.canal else af1x.canal end as channel,
  case when cf1x.num_aff is null then cf1x.ss_canal else af1x.ss_canal end as sub_channel,
  case when cf1x.num_aff is null then cf1x.ss_ss_canal else af1x.ss_ss_canal end as sub_sub_channel,
  cf1x.num_aff as deal_number,
  cf1x.num_ligne_aff as deal_line_number,
  la1x.num_lig_aff as deal_line_ident,
  case when cf1x.num_aff is null then null else af1x.pt_buyback_type end as buyback_type,
  case when cf1x.num_aff is null then null else af1x.rd_label end as buyback_type_name,
  case when cf1x.num_aff is null then cf1x.flotte else af1x.code_flotte end as fleet_code,
  case when cf1x.num_aff is null then cf1x.mode_paiement else null end as payment_method_code,
  case when cf1x.num_aff is null then ecdc.fecc_codop1 else null end as promotional_operation_1,
  case when cf1x.num_aff is null then ecdc.fecc_codop2 else null end as promotional_operation_2,
  case when cf1x.num_aff is null then ecdc.fecc_codop3 else null end as promotional_operation_3,
  case when cf1x.num_aff is null then ecdc.fecc_codop4 else null end as promotional_operation_4,
  case when cf1x.num_aff is null then ecdc.fecc_codop5 else null end as promotional_operation_5,
  case when cf1x.num_aff is null then cf1x.co_sfi_codsocfinan else null end as financing_company_code,
  case when cf1x.num_aff is null then cf1x.co_pai_prixnetht else dt1x.dt_price end as net_price_without_taxes,
  case when cf1x.num_aff is null then cf1x.co_pai_prixnetttc else null end as net_price_including_taxes,
  case when cf1x.num_aff is null then cf1x.co_pai_prixcataloht else null end as price_without_taxes,
  case when cf1x.num_aff is null then cf1x.co_pai_prixcatalottc else null end as price_including_taxes,
  case when cf1x.num_aff is null then cf1x.co_cdc_rem_por_b2b else dt1x.dt_discount end as b2b_discount,
  case when cf1x.num_aff is null then cf1x.co_cdc_mont_ht_b2b else null end as b2b_discount_without_taxes,
  case when cf1x.num_aff is null then cf1x.co_cdc_mont_ttc_b2b else null end as b2b_discount_including_taxes,
  case when cf1x.num_aff is null then cf1x.co_cdc_rem_por_glob else null end as global_discount,
  case when cf1x.num_aff is null then cf1x.co_cdc_mont_ht_glob else null end as global_discount_without_taxes,
  case when cf1x.num_aff is null then cf1x.co_cdc_mont_ttc_glob else null end as global_discount_including_taxes,
  case when cf1x.num_aff is null then cf1x.co_oxc_avantage else null end as benefits,
  ve1x.car as car,
  ve1x.caf as caf,
  ve1x.vin as vin,
  ve1x.statut_vin as vehicle_status,
  ti1x.version as lcdv_code,
  ve1x.num_immat as registration_number,
  ve1x.date_immat as registration_date,
  case when cf1x.num_aff is null then ve1x.date_vente else lo1x.date_liv_lot end as sales_date,
  case when cf1x.num_aff is null then ve1x.date_annul_vente else af1x.date_annulation end as sales_cancellation_date,
  case when cf1x.num_aff is null then cf1x.date_liv_annoncee else af1x.date_liv_ann end as announced_delivery_date,
  case when cf1x.num_aff is null then cr1x.date_liv_prevue else lo1x.date_liv_lot end as expected_delivery_date,
  case when cf1x.num_aff is null then null else af1x.date_creation end as deal_create_date,
  case when cf1x.num_aff is null then null else ve1x.ddg end as warranty_valid_since,
  cf1x.titre as ti1x_id, 
  case when cf1x.num_aff is null then null else la1x.psv_demandeur end as arcad_actor_code,
  case when cf1x.num_aff is null then cf1x.co_cli_c1st_id else null end as c1st_customer_ident,
  case when cf1x.num_aff is null then cf1x.co_cli_numero_ra else null end as business_customer_number,
  case when cf1x.num_aff is null then cf1x.code_vendeur else null end as salesman_ident,
  case when cf1x.num_aff is null then cf1x.co_cdc_contremarque else null end as countermark,
  case when cf1x.num_aff is null then cf1x.co_renter_cust_type else null end as tenant_type,
  c_cf2x.entreprise as contact_company_name,
  c_cf2x.tva as contact_tva,
  rc_cf2x.entreprise as r_contact_company_name,
  rc_cf2x.tva as r_contact_tva,
  case when cf1x.num_aff is null then null else af1x.client end as direct_customer_rrdi,
  case when cf1x.num_aff is null then null else af1x.od_leaser_en_code end as direct_leaser_customer_rrdi,
  case when cf1x.num_aff is null then null else af1x.psv_souscrip_proto end as subscriber_direct_customer_rrdi,
  cf1x.last_external_system_log_id as cf1x_last_external_system_log_id,
  c_cf2x.last_external_system_log_id as contact_cf2x_last_external_system_log_id,
  rc_cf2x.last_external_system_log_id as r_contact_cf2x_last_external_system_log_id,
  af1x.last_external_system_log_id as af1x_last_external_system_log_id,
  ecdc.last_external_system_log_id as ecdc_last_external_system_log_id,
  ve1x.last_external_system_log_id as ve1x_last_external_system_log_id,
  cr1x.last_external_system_log_id as cr1x_last_external_system_log_id,
  la1x.last_external_system_log_id as la1x_last_external_system_log_id,
  dt1x.last_external_system_log_id as dt1x_last_external_system_log_id,
  lo1x.last_external_system_log_id as lo1x_last_external_system_log_id

from esy_cronos_cf1x cf1x
     left outer join esy_cronos_cf2x c_cf2x on (c_cf2x.market_mandant_id = cf1x.market_mandant_id and c_cf2x.ccf = cf1x.ccf and c_cf2x.type = 'CONTACT')
     left outer join esy_cronos_cf2x rc_cf2x on (rc_cf2x.market_mandant_id = cf1x.market_mandant_id and rc_cf2x.ccf = cf1x.ccf and rc_cf2x.type = 'R_CONTACT')
     left outer join esy_cronos_af1x af1x on (af1x.market_mandant_id = cf1x.market_mandant_id and af1x.num_aff = cf1x.num_aff)
     left outer join esy_cronos_ecdc ecdc on (ecdc.market_mandant_id = cf1x.market_mandant_id and ecdc.co_number = cf1x.ccf)     
     left outer join esy_cronos_ve1x ve1x on (ve1x.market_mandant_id = cf1x.market_mandant_id and ve1x.car = cf1x.car)
     left outer join esy_cronos_cr1x cr1x on (cr1x.market_mandant_id = cf1x.market_mandant_id and cr1x.numcar = cf1x.car)
     left outer join 
      (select x.market_mandant_id, x.id, x.version 
       from esy_cronos_ti1x x
       group by x.market_mandant_id, x.id, x.version) ti1x on (ti1x.market_mandant_id = cf1x.market_mandant_id and ti1x.id = cf1x.titre)
     left outer join esy_cronos_la1x la1x on (la1x.market_mandant_id = cf1x.market_mandant_id and la1x.num_aff = cf1x.num_aff and la1x.num_lig_aff = cf1x.num_ligne_aff)
     left outer join esy_cronos_dt1x dt1x on (dt1x.market_mandant_id = la1x.market_mandant_id and dt1x.dt_od_number = la1x.num_aff and dt1x.dt_dl_number = la1x.num_lig_aff and dt1x.dt_code = ti1x.version)
     left outer join esy_cronos_lo1x lo1x on (lo1x.market_mandant_id = cf1x.market_mandant_id and lo1x.num_aff = cf1x.num_aff and lo1x.num_lot_aff = cf1x.num_lot)


;


