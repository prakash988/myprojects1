/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

CREATE SEQUENCE s_dpr_protocol_base_condition_car_model_trn
 INCREMENT BY 1
 START WITH 1000000
 NO MAXVALUE
 NO MINVALUE
 CACHE 20
;

ALTER TABLE dsy_system_configuration ADD is_bonus_on_production_year_supported Boolean;

begin transaction;

update dsy_system_configuration
set is_bonus_on_production_year_supported = case when market_mandant_id between 901 and 920 then true else false end;

commit;

ALTER TABLE dsy_system_configuration ALTER COLUMN is_bonus_on_production_year_supported SET NOT NULL;


ALTER TABLE dpr_protocol_base_condition_car_model ADD default_discount Numeric(4,2);
ALTER TABLE dpr_protocol_base_condition_car_model ADD default_dealer_rest_margin Numeric(4,2);
ALTER TABLE dpr_protocol_base_condition_car_model ADD default_dealer_rest_margin_amount Numeric(10,2);

ALTER TABLE dpr_protocol_base_condition_car_model 
  ADD CONSTRAINT check_dpr_protocol_base_condition_car_model_3 CHECK ((protocol_id is null and default_discount is not null) or default_discount is null);

ALTER TABLE dpr_protocol_base_condition_car_model
  ADD CONSTRAINT check_dpr_protocol_base_condition_car_model_4 CHECK ((protocol_id is null and (default_dealer_rest_margin is null or default_dealer_rest_margin_amount is null)) or (default_dealer_rest_margin is null and default_dealer_rest_margin_amount is null));


DROP INDEX IF EXISTS uidx_dpr_protocol_base_condition_car_model_1;

CREATE UNIQUE INDEX uidx_dpr_protocol_base_condition_car_model_1 ON dpr_protocol_base_condition_car_model (protocol_base_condition_id,car_model_id)
WHERE protocol_id is null;

begin transaction;

update dpr_protocol_base_condition_car_model
set default_discount = (select b.dependent_value_from from dpr_protocol_base_condition_car_model_bonus b where b.protocol_base_condition_car_model_id = dpr_protocol_base_condition_car_model.protocol_base_condition_car_model_id and b.is_default),
    default_dealer_rest_margin = (select b.dealer_rest_margin from dpr_protocol_base_condition_car_model_bonus b where b.protocol_base_condition_car_model_id = dpr_protocol_base_condition_car_model.protocol_base_condition_car_model_id and b.is_default),
    default_dealer_rest_margin_amount = (select b.dealer_rest_margin_amount from dpr_protocol_base_condition_car_model_bonus b where b.protocol_base_condition_car_model_id = dpr_protocol_base_condition_car_model.protocol_base_condition_car_model_id and b.is_default)
where protocol_id is null;

commit;

ALTER TABLE dsa_sale ADD production_date Timestamp(3);

ALTER TABLE dbo_bonus ADD production_year Integer
        CONSTRAINT year_check CHECK ((production_year >= 1900) and (production_year <= 2100));
		

ALTER TABLE dfa_financial_approval ADD origin_type Character(1) 
        CONSTRAINT data_origin_type_check CHECK (origin_type in ('A', 'M', 'H'));

begin transaction;

update dfa_financial_approval 
set origin_type = 'A';

commit;

ALTER TABLE dfa_financial_approval ALTER COLUMN origin_type SET NOT NULL;

ALTER TABLE dfa_financial_approval DROP CONSTRAINT check_dfa_financial_approval_2;
ALTER TABLE dfa_financial_approval ADD CONSTRAINT check_dfa_financial_approval_2 CHECK ((origin_type <> 'A' and financing_type is null and additional_f2m_margin is null) or
(financing_type = 'C' and additional_f2m_margin is null) or
(financing_type = 'F' and additional_f2m_margin is not null));

ALTER TABLE dfa_financial_approval ADD CONSTRAINT check_dfa_financial_approval_3 CHECK ((origin_type <> 'A') or (
total_car_count is not null and
ice_car_count is not null and
bev_percentage is not null and
bev_car_count is not null and
phev_percentage is not null and
phev_car_count is not null and
gross_profit_per_car is not null and
gross_profit_ratio is not null and
gross_profit_gap is not null and
exchange_rate is not null and
financial_approval_customer_category_id is not null and
sales_type is not null and
financing_type is not null and
payment_terms_in_days is not null and
price_guarantee_in_months is not null and
discount_guarantee_in_months is not null and
car_utilization_type is not null and
buyback_type is not null and
scheduled_delivery_since is not null and
scheduled_delivery_until is not null and
market_type is not null and
comment is not null));

ALTER TABLE dfa_financial_approval ALTER COLUMN total_car_count DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN ice_car_count DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN bev_percentage DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN bev_car_count DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN phev_percentage DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN phev_car_count DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN gross_profit_per_car DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN gross_profit_ratio DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN gross_profit_gap DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN exchange_rate DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN financial_approval_customer_category_id DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN sales_type DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN financing_type DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN payment_terms_in_days DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN price_guarantee_in_months DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN discount_guarantee_in_months DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN car_utilization_type DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN buyback_type DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN scheduled_delivery_since DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN scheduled_delivery_until DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN market_type DROP NOT NULL;
ALTER TABLE dfa_financial_approval ALTER COLUMN comment DROP NOT NULL;



CREATE TABLE dpr_protocol_base_condition_car_model_trn(
 protocol_base_condition_car_model_trn_id Integer NOT NULL,
 protocol_base_condition_id Integer,
 car_model_id Integer,
 protocol_base_condition_car_model_id Integer,
 transaction_id Integer NOT NULL,
 default_car_model_version_id Integer,
 default_discount Numeric(4,2),
 default_dealer_rest_margin Numeric(4,2),
 default_dealer_rest_margin_amount Numeric(10,2),
 is_deleted Boolean NOT NULL,
 original_change_date Timestamp(3),
 create_date Timestamp(3),
 create_user_id Integer,
 change_date Timestamp(3),
 change_user_id Integer,
  CONSTRAINT check_dpr_protocol_base_condition_car_model_trn_1 CHECK (((protocol_base_condition_id is not null) and (car_model_id is not null) and (protocol_base_condition_car_model_id is null)) or
((protocol_base_condition_id is null) and (car_model_id is null) and (protocol_base_condition_car_model_id is not null))
),
  CONSTRAINT check_dpr_protocol_base_condition_car_model_trn_2 CHECK ((protocol_base_condition_car_model_id is not null) or (is_deleted = false)),
  CONSTRAINT check_dpr_protocol_base_condition_car_model_trn_3 CHECK (default_dealer_rest_margin is null or default_dealer_rest_margin_amount is null )
)
WITH (
 autovacuum_enabled=true)
;

CREATE UNIQUE INDEX uidx_dpr_protocol_base_condition_car_model_trn_1 ON dpr_protocol_base_condition_car_model_trn (protocol_base_condition_id,car_model_id,transaction_id)
WHERE protocol_base_condition_id is not null and car_model_id is not null
;

CREATE UNIQUE INDEX uidx_dpr_protocol_base_condition_car_model_trn_2 ON dpr_protocol_base_condition_car_model_trn (protocol_base_condition_car_model_id,transaction_id)
WHERE protocol_base_condition_car_model_id is not null
;

CREATE INDEX idx_dpr_protocol_base_condition_car_model_trn_1 ON dpr_protocol_base_condition_car_model_trn (protocol_base_condition_id)
;

CREATE INDEX idx_dpr_protocol_base_condition_car_model_trn_2 ON dpr_protocol_base_condition_car_model_trn (car_model_id)
;

CREATE INDEX idx_dpr_protocol_base_condition_car_model_trn_3 ON dpr_protocol_base_condition_car_model_trn (protocol_base_condition_car_model_id)
;

CREATE INDEX idx_dpr_protocol_base_condition_car_model_trn_4 ON dpr_protocol_base_condition_car_model_trn (transaction_id)
;

CREATE INDEX idx_dpr_protocol_base_condition_car_model_trn_5 ON dpr_protocol_base_condition_car_model_trn (default_car_model_version_id)
;

ALTER TABLE dpr_protocol_base_condition_car_model_trn ADD CONSTRAINT pk_dpr_protocol_base_condition_car_model_trn PRIMARY KEY (protocol_base_condition_car_model_trn_id)
;

CREATE TRIGGER ti_dpr_protocol_base_condition_car_model_trn
  BEFORE INSERT
  ON dpr_protocol_base_condition_car_model_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_insert()
;

CREATE TRIGGER tu_dpr_protocol_base_condition_car_model_trn
  BEFORE UPDATE
  ON dpr_protocol_base_condition_car_model_trn
 FOR EACH ROW
 EXECUTE PROCEDURE check_before_update()
;


DROP VIEW v_protocol_request_car_model_for_grid
;
CREATE VIEW v_protocol_request_car_model_for_grid
 AS
select
  prcm.protocol_request_car_model_id as protocol_request_car_model_id,
  prcm.protocol_request_id as protocol_request_id,    
  prcm.protocol_request_car_model_code as protocol_request_car_model_code,             
  cm.car_model_code as car_model_code, 
  cm.car_model_name as car_model_name,
  prcm.current_car_count as current_car_count,  
  prcm.current_discount as current_discount,    
  prcm.current_discount_type as current_discount_type,    
  prcm.current_dealer_rest_margin as current_dealer_rest_margin,
  prcm.current_dealer_rest_margin_amount as current_dealer_rest_margin_amount,
  case when prcm.state = 'N' then null else pcm.valid_since end as original_valid_since,
  case when prcm.state = 'N' then null else pcm.valid_until end as original_valid_until,
  prcm.valid_since as valid_since,  
  prcm.valid_until as valid_until,  
  prcm.transform_type as transform_type,  
  prcm.is_car_model_option_data_changed as is_car_model_option_data_changed, 
  prcm.is_car_model_version_data_changed as is_car_model_version_data_changed, 
  prcm.original_requested_car_count as original_requested_car_count,  
  prcm.original_requested_discount as original_requested_discount,
  prcm.requested_car_count as requested_car_count, 
  prcm.requested_discount_type as requested_discount_type, 
  prcm.requested_discount as requested_discount,
  pscm.discount_amount as requested_discount_amount, 
  coalesce(npbccm.default_discount, npbccmb.dependent_value_from) as default_discount,    
  prcm.requested_dealer_rest_margin as requested_dealer_rest_margin,
  prcm.requested_dealer_rest_margin_amount as requested_dealer_rest_margin_amount,   
  pscm.estimated_rbcv_per_car_percentage as estimated_rbcv_per_car_percentage,  
  pscm.estimated_rbcv_per_car_amount as estimated_rbcv_per_car_amount,
  psc.currency_symbol as profitability_study_currency_symbol,    
  (select count(*) from lca_car_model_version cmv where cmv.car_model_id = cm.car_model_id) as car_model_version_count,
  (select count(*) from dpr_protocol_request_car_model_version prcmv where prcmv.protocol_request_car_model_id = prcm.protocol_request_car_model_id and prcmv.is_selected = true) as protocol_request_car_model_version_count,
  (select count(*) from lca_car_model_option cmo where cmo.car_model_id = cm.car_model_id) as car_model_option_count,
  (select count(*) from dpr_protocol_request_car_model_option prcmo where prcmo.protocol_request_car_model_id = prcm.protocol_request_car_model_id and prcmo.is_deleted = false) as protocol_request_car_model_option_count,
  prcm.comment as comment,    
  prcm.is_fleet_sales_inconsistency as is_fleet_sales_inconsistency, 
  prcm.is_profleets_inconsistency as is_profleets_inconsistency, 
  prcm.state as state,
  prcm.change_date  

from dpr_protocol_request_car_model prcm
     join dpr_protocol_request pr on (pr.protocol_request_id = prcm.protocol_request_id)
     left outer join dpr_protocol_car_model pcm on (pcm.protocol_car_model_id = prcm.protocol_car_model_id)
     left outer join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = coalesce(prcm.protocol_base_condition_car_model_id, pcm.protocol_base_condition_car_model_id))
     left outer join lca_car_model cm on (cm.car_model_id = coalesce(prcm.car_model_id, pbccm.car_model_id))        
     left outer join dpr_protocol_base_condition_car_model npbccm on (npbccm.protocol_base_condition_id = pr.protocol_base_condition_id and npbccm.car_model_id = cm.car_model_id and (npbccm.protocol_id is null or npbccm.protocol_id = pr.protocol_id))
     left outer join dpr_protocol_base_condition_car_model_bonus npbccmb on (npbccmb.protocol_base_condition_car_model_id = npbccm.protocol_base_condition_car_model_id and npbccmb.is_default = true)
     left outer join dpr_profitability_study_car_model pscm on (pscm.profitability_study_car_model_id = prcm.profitability_study_car_model_id)
     left outer join dpr_profitability_study ps on (ps.profitability_study_id = pscm.profitability_study_id)
     left outer join lsy_currency psc on (psc.currency_id = ps.currency_id)  
   
;



DROP VIEW v_protocol_request_for_grid
;
CREATE VIEW v_protocol_request_for_grid
 AS
select
  pr.protocol_request_id as protocol_request_id,
  mm.market_id as market_id,
  mm.mandant_id as mandant_id,
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  pr.protocol_request_code as protocol_request_code,
  pr.protocol_request_type as protocol_request_type,  
  p.protocol_id as protocol_id, 
  pt.protocol_type_name as  protocol_type_name,
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as protocol_sales_type,
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_codes,
  (select string_agg(pc.promo_code_name, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_code_names,     
  p.kam_district_id as kam_district_id,  
  p.sales_area_id as sales_area_id,
  sa.sales_area_type as sales_area_type,
  resolveProtocolOwnerUserId(p.kam_district_id, p.sales_area_id) as owner_user_id,
  resolveProtocolOwnerUserName(p.kam_district_id, p.sales_area_id) as owner_user_name,   
  resolveProtocolOwnerAreaName(p.kam_district_id, p.sales_area_id) as owner_area_name,  
  resolveProtocolOwnerAreaType(p.kam_district_id, p.sales_area_id) as owner_area_type,
  c.customer_id as customer_id,           
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,
  d.dealer_id as dealer_id,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  (select count(*) from dpr_protocol_request_car_model prcm where prcm.protocol_request_id = pr.protocol_request_id and prcm.state in ('P', 'A')) as car_model_count,
  ccpp.total_annual_demand as total_annual_demand,
  pr.comment as comment,
  pr.protocol_request_state as protocol_request_state,
  (case when pr.protocol_request_state in ('A', 'R') then true else false end) as is_processed,
  coalesce(prs.financing_type, p.financing_type) as financing_type,       
  resolveProtocolProfitabilityStudyState(cps.profitability_study_id, cps.state) as current_profitability_study_state, 
  resolveDisplayName(cu.first_name, cu.last_name) as created_by_user_name,
  pr.created_at as created_at,                 
  pr.responsible_user_id as responsible_user_id, 
  resolveDisplayName(ru.first_name, ru.last_name) as responsible_user_name,
  pr.responsible_user_group

from dpr_protocol_request pr
     join dpr_protocol p on (p.protocol_id = pr.protocol_id)
     join dcu_customer c on (c.customer_id = p.customer_id)     
	 left outer join dpr_protocol_request_solicitation prs on (prs.protocol_request_id = pr.protocol_request_id)
     left outer join dcu_customer_car_pool_profile ccpp on (ccpp.customer_id = c.customer_id and ccpp.year = date_part('year', currentTimestamp()))
     left outer join dsy_dealer d on (d.dealer_id = pr.dealer_id)  
     left outer join lsy_sales_area sa on (sa.sales_area_id = p.sales_area_id)
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)         
     left outer join dpr_profitability_study cps on (cps.profitability_study_id = pr.current_profitability_study_id)        
     join dsy_user cu on (cu.user_id = pr.created_by)
     left outer join dsy_user ru on (ru.user_id = pr.responsible_user_id) 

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
  case when s.deal_number is null then
    case when exists (select 1 from dpr_promo_code pc  
                    where pc.market_mandant_id = s.market_mandant_id and pc.promo_code = s.promo_code_1) then true else false 
    end
  else
    case when exists (select 1 from dpr_protocol_promo_code ppc 
                                  join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
                    where ppc.protocol_id = s.protocol_id and pc.promo_code = s.promo_code_1) then true else false 
    end
  end as is_promo_code_1_matching,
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
  s.car_discount as car_discount,
  s.catalogue_price as catalogue_price,  
  s.catalogue_price_including_vat as catalogue_price_including_vat,
  s.invoice_amount as invoice_amount,  
  s.invoice_amount_including_vat as invoice_amount_including_vat,   
  (select sum(scmo.catalogue_price) from dsa_sale_car_model_option scmo where scmo.sale_id = s.sale_id) as option_catalogue_price,
  (select sum(scmo.invoice_amount) from dsa_sale_car_model_option scmo where scmo.sale_id = s.sale_id) as option_invoice_amount,
  (select count(*) from dsa_sale_car_model_option scmo where scmo.sale_id = s.sale_id) as option_count,
  s.car as car,
  s.caf as caf,
  s.vin as vin,
  s.vehicle_status as vehicle_status,
  s.lcdv_code as lcdv_code,
  s.registration_number as registration_number,
  s.registration_date as registration_date,  
  s.production_date as production_date,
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
  ve1x.date_ecom as production_date,
  case when cf1x.num_aff is null then ve1x.date_vente else lo1x.date_liv_lot end as sales_date,
  case when cf1x.num_aff is null then cf1x.date_annul else af1x.date_annulation end as sales_cancellation_date,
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
     left outer join ( 
       select x.market_mandant_id, x.dt_od_number, x.dt_dl_number, x.dt_code, max(x.dt_id) as dt_id 
       from esy_cronos_dt1x x
       group by x.market_mandant_id, x.dt_od_number, x.dt_dl_number, x.dt_code
     ) dtxx on (dtxx.market_mandant_id = la1x.market_mandant_id and dtxx.dt_od_number = la1x.num_aff and dtxx.dt_dl_number = la1x.num_lig_aff and dtxx.dt_code = ti1x.version)
     left outer join esy_cronos_dt1x dt1x on (dt1x.market_mandant_id = la1x.market_mandant_id and dt1x.dt_id = dtxx.dt_id)
     left outer join esy_cronos_lo1x lo1x on (lo1x.market_mandant_id = cf1x.market_mandant_id and lo1x.num_aff = cf1x.num_aff and lo1x.num_lot_aff = cf1x.num_lot)


;



DROP VIEW v_protocol_authorization_inconsistency_for_grid
;
CREATE VIEW v_protocol_authorization_inconsistency_for_grid
 AS
select 
  par.protocol_authorization_restriction_id || '_' || pbccmb.protocol_base_condition_car_model_bonus_id as protocol_authorization_inconsistency_ident,       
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
  pc.promo_code as promo_code,
  coalesce(pbccm.default_discount, pbccmb.dependent_value_from) as discount_by_protocol_base_condition,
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
     join dpr_protocol_base_condition_car_model_bonus pbccmb on (pbccmb.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id and pbccmb.is_default)
where pa.protocol_authorization_type = 'D' and par.restriction_value < pbccmb.dependent_value_from     
;



DROP VIEW v_protocol_base_condition_car_model_for_grid
;
CREATE VIEW v_protocol_base_condition_car_model_for_grid
 AS
select 
  pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id,
  pbccm.protocol_base_condition_id as protocol_base_condition_id,
  cm.car_model_id as car_model_id,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  coalesce(pbccm.default_discount, pbccmb.dependent_value_from) as default_discount,
  coalesce(pbccm.default_dealer_rest_margin, pbccmb.dealer_rest_margin) as default_dealer_rest_margin,
  coalesce(pbccm.default_dealer_rest_margin_amount, pbccmb.dealer_rest_margin_amount) as default_dealer_rest_margin_amount,
  dcmv.car_model_version_id as default_car_model_version_id,
  ecmv.lcdv_code as default_lcdv_code,  
  ecmv.car_model_version_name as default_car_model_version_name, 
  pbccm.sort_order as sort_order
  
from dpr_protocol_base_condition_car_model pbccm
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)
     left outer join dpr_protocol_base_condition_car_model_bonus pbccmb on (pbccmb.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id and pbccmb.is_default = true)
     left outer join lca_car_model_version dcmv on (dcmv.car_model_version_id = coalesce(pbccm.default_car_model_version_id, cm.default_car_model_version_id))
     left outer join eca_external_car_model_version ecmv on (ecmv.external_car_model_version_id = dcmv.external_car_model_version_id)
where pbccm.protocol_id is null    
;


ALTER TABLE dpr_protocol_base_condition_car_model_trn ADD CONSTRAINT rel_dpr_protocol_base_condition_car_model_trn_3 FOREIGN KEY (protocol_base_condition_car_model_id) REFERENCES dpr_protocol_base_condition_car_model (protocol_base_condition_car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_car_model_trn ADD CONSTRAINT rel_dpr_protocol_base_condition_car_model_trn_1 FOREIGN KEY (protocol_base_condition_id) REFERENCES dpr_protocol_base_condition (protocol_base_condition_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_car_model_trn ADD CONSTRAINT rel_dpr_protocol_base_condition_car_model_trn_2 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_car_model_trn ADD CONSTRAINT rel_dpr_protocol_base_condition_car_model_trn_4 FOREIGN KEY (transaction_id) REFERENCES dsy_transaction (transaction_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
ALTER TABLE dpr_protocol_base_condition_car_model_trn ADD CONSTRAINT rel_dpr_protocol_base_condition_car_model_trn_5 FOREIGN KEY (default_car_model_version_id) REFERENCES lca_car_model_version (car_model_version_id) ON DELETE NO ACTION ON UPDATE NO ACTION
;
