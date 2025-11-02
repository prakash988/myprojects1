/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_user_role ADD is_confidential_data_accessible Boolean;

begin transaction;

update dsy_user_role 
set is_confidential_data_accessible = false;

commit;

ALTER TABLE dsy_user_role ALTER COLUMN is_confidential_data_accessible SET NOT NULL;


ALTER TABLE dpr_protocol ADD is_confidential Boolean;

begin transaction;

update dpr_protocol 
set is_confidential = false;

commit;

ALTER TABLE dpr_protocol ALTER COLUMN is_confidential SET NOT NULL;



ALTER TABLE dpr_protocol_history ADD is_confidential Boolean;

begin transaction;

update dpr_protocol_history 
set is_confidential = false;

commit;

ALTER TABLE dpr_protocol_history ALTER COLUMN is_confidential SET NOT NULL;



ALTER TABLE dfa_financial_approval ADD is_confidential Boolean;

begin transaction;

update dfa_financial_approval 
set is_confidential = false
where customer_id is not null;

commit;


ALTER TABLE dfa_financial_approval DROP CONSTRAINT check_dfa_financial_approval_1;

ALTER TABLE dfa_financial_approval ADD CONSTRAINT check_dfa_financial_approval_1 CHECK ((customer_id is not null and market_mandant_id is not null and external_market_mandant_code is null and protocol_id is null and protocol_request_id is null and profitability_study_id is null and profitability_study_code is not null and is_confidential is not null) or
(customer_id is not null and market_mandant_id is null and external_market_mandant_code is not null and protocol_id is null and protocol_request_id is null and profitability_study_id is null and profitability_study_code is not null and is_confidential is not null and origin_type <> 'A') or
(customer_id is null and market_mandant_id is null and external_market_mandant_code is null and protocol_id is not null and protocol_request_id is null and profitability_study_id is null and profitability_study_code is not null and is_confidential is null) or
(customer_id is null and market_mandant_id is null and external_market_mandant_code is null and protocol_id is null and protocol_request_id is not null and profitability_study_id is null and profitability_study_code is not null and is_confidential is null) or
(customer_id is null and market_mandant_id is null and external_market_mandant_code is null and protocol_id is null and protocol_request_id is null and profitability_study_id is not null and profitability_study_code is null and is_confidential is null)
);


DROP VIEW v_user_for_grid
;
CREATE VIEW v_user_for_grid AS
  select 
    u.user_id as user_id,
    u.user_ident as user_ident,
    u.username as username,
    u.external_user_ident as external_user_ident,
    u.first_name as first_name,
    u.last_name as last_name,
    coalesce(u.preferred_email, u.email) as email,
    coalesce(u.preferred_phone, u.phone) as phone,
    u.active as active,
    u.visible as visible,
    case when exists (select 1 from dsy_user_role ur where ur.user_id = u.user_id and ur.is_confidential_data_accessible = true) then true else false end as is_confidential_data_accessible, 
    (select string_agg(coalesce(urd.external_user_role_code, urd.user_role_code) || '.' || mk.market_code || (case when mm.external_mandant_code is not null then '.' || mm.external_mandant_code else '' end), ', ' order by urd.user_role_def_id, mk.market_id, mm.market_mandant_id)
     from dsy_user_role ur
          join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
          join lsy_market mk on (mk.market_id = ur.market_id)
          left outer join lsy_market_mandant mm on (mm.market_id = mk.market_id and mm.mandant_id = ur.mandant_id)
     where ur.user_id = u.user_id) as user_roles
    
  from dsy_user u
;



DROP VIEW v_protocol_for_grid
;
CREATE VIEW v_protocol_for_grid AS
  select
    p.protocol_id as protocol_id,       
    mm.market_id as market_id, 
    mm.mandant_id as mandant_id,  
    mm.market_mandant_id as market_mandant_id,
    mk.market_name as market_name,
    md.mandant_code as mandant_code,   
    p.origin_type as origin_type,             
    p.is_confidential as is_confidential,
    c.customer_id as customer_id,           
    c.customer_code as customer_code,
    c.customer_national_ident as customer_national_ident,
    crn.rrdi_number as customer_rrdi_number,
    c.customer_legal_name as customer_legal_name,
    null as parent_customer_id,
    null as parent_customer_name,  
    p.protocol_code as protocol_code,  
    pt.protocol_type_name as protocol_type_name,
    pt.protocol_level as protocol_level,
    pt.protocol_sales_type as protocol_sales_type,   
    resolveProtocolBehaviorType(pt.car_model_set_type) as protocol_behavior_type, 
    ptltt.payment_term_lead_time_type_id as payment_term_lead_time_type_id,
    ptltt.payment_term_lead_time_type_name as payment_term_lead_time_type_name,
    ptltt.resource_key_id as payment_term_lead_time_type_resource_key_id,
    ptlt.lead_time_in_days as payment_term_lead_time_in_days,  
    (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
     from dpr_protocol_promo_code ppc       
          join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
     where ppc.protocol_id = p.protocol_id) as promo_codes,
    (select string_agg(pc.promo_code_name, ', ' order by pc.promo_code)
     from dpr_protocol_promo_code ppc       
          join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
     where ppc.protocol_id = p.protocol_id) as promo_code_names,  
    p.tco_code as tco_code,
    pbc.tco_usage_type as tco_usage_type,
    p.cash_ccb_code as cash_ccb_code,
    p.leaser_ccb_code as leaser_ccb_code,
    p.kam_district_id as kam_district_id,  
    p.sales_area_id as sales_area_id,
    sa.sales_area_type as sales_area_type,
    resolveProtocolOwnerUserId(p.kam_district_id, p.sales_area_id) as owner_user_id,
    resolveProtocolOwnerUserName(p.kam_district_id, p.sales_area_id) as owner_user_name,
    resolveProtocolOwnerAreaName(p.kam_district_id, p.sales_area_id) as owner_area_name,
    resolveProtocolOwnerAreaType(p.kam_district_id, p.sales_area_id) as owner_area_type,
    p.valid_since as valid_since,
    p.valid_until as valid_until,      
    p.protocol_state as protocol_state,
    resolveDisplayName(psu.first_name, psu.last_name) as protocol_state_changed_by_user_name,
    p.protocol_state_changed_at as protocol_state_changed_at,    
    case when p.protocol_state in ('P', 'B', 'O', 'D', 'W') then true else false end as is_open_protocol_state, 
    p.responsible_user_group as responsible_user_group,  
    p.financing_type as financing_type, 
    resolveProtocolProfitabilityStudyState(cps.profitability_study_id, cps.state) as current_profitability_study_state,
    0 as current_car_count,
    0 as target_car_count,
    p.comment as comment,     
    p.dealer_access_type as dealer_access_type, 
    (select string_agg(d.dealer_number, ', ' order by d.dealer_number)
     from dpr_protocol_dealer_access pda       
          join dsy_dealer d on (d.dealer_id = pda.dealer_id)
     where pda.protocol_id = p.protocol_id and pda.is_deleted = false and pda.is_particular_dealer = true) as protocol_dealers,
    (select string_agg(c.customer_national_ident, ', ' order by c.customer_national_ident)
     from dpr_protocol_leaser pl       
          join dcu_customer_leaser cl on (cl.customer_leaser_id = pl.customer_leaser_id)
          join dcu_customer c on (c.customer_id = cl.leaser_customer_id)
     where pl.protocol_id = p.protocol_id and pl.is_deleted = false) as protocol_leasers,
    resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
    p.created_at as created_at, 
    resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
    p.changed_at as changed_at 
    
  from dpr_protocol p
       join dcu_customer c on (c.customer_id = p.customer_id)   
       left outer join lsy_sales_area sa on (sa.sales_area_id = p.sales_area_id)
       left outer join dcu_customer_payment_term cpt on (cpt.customer_payment_term_id = c.current_customer_payment_term_id)
       left outer join lsy_payment_term_lead_time_type dptltt on (dptltt.is_default = true)
       left outer join lsy_payment_term_lead_time_type ptltt on (ptltt.payment_term_lead_time_type_id = coalesce(cpt.payment_term_lead_time_type_id, dptltt.payment_term_lead_time_type_id))
       left outer join lsy_payment_term_lead_time ptlt on (ptlt.payment_term_lead_time_id = cpt.payment_term_lead_time_id)
       join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
       join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id) 
       join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)  
       join lsy_market mk on (mk.market_id = mm.market_id)
       join lsy_mandant md on (md.mandant_id = mm.mandant_id)
       left outer join dpr_profitability_study cps on (cps.profitability_study_id = p.current_profitability_study_id)   
  	 left outer join dcu_customer_rrdi_number crn on (crn.customer_id = c.customer_id and crn.market_mandant_id = mm.market_mandant_id and crn.active = true)
       join dsy_user psu on (psu.user_id = p.protocol_state_changed_by)
       join dsy_user cru on (cru.user_id = p.created_by)
       join dsy_user chu on (chu.user_id = p.changed_by)    
       
;



DROP VIEW v_protocol_request_for_grid
;
CREATE VIEW v_protocol_request_for_grid AS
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
    p.is_confidential as is_confidential, 
    ptltt.payment_term_lead_time_type_id as payment_term_lead_time_type_id,
    ptltt.payment_term_lead_time_type_name as payment_term_lead_time_type_name,
    ptltt.resource_key_id as payment_term_lead_time_type_resource_key_id,
    ptlt.lead_time_in_days as payment_term_lead_time_in_days,  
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
       left outer join dcu_customer_payment_term cpt on (cpt.customer_payment_term_id = c.current_customer_payment_term_id)
       left outer join lsy_payment_term_lead_time_type dptltt on (dptltt.is_default = true)             
       left outer join lsy_payment_term_lead_time_type ptltt on (ptltt.payment_term_lead_time_type_id = coalesce(cpt.payment_term_lead_time_type_id, dptltt.payment_term_lead_time_type_id))
       left outer join lsy_payment_term_lead_time ptlt on (ptlt.payment_term_lead_time_id = cpt.payment_term_lead_time_id)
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



DROP VIEW v_financial_approval_for_grid
;
CREATE VIEW v_financial_approval_for_grid AS
  select 
    fa.financial_approval_id as financial_approval_id,
    mk.market_id as market_id, 
    mm.mandant_id as mandant_id,  
    mm.market_mandant_id as market_mandant_id,
    mk.market_name as market_name,
    coalesce(md.mandant_code, fa.external_market_mandant_code) as mandant_code,  
    fa.origin_type as origin_type,       
    coalesce(p.is_confidential, fa.is_confidential) as is_confidential,
    c.customer_id as customer_id,
    c.customer_code as customer_code,
    c.customer_national_ident as customer_national_ident,
    c.customer_legal_name as customer_legal_name,
    facc.customer_category_name as customer_category_name,
    p.protocol_id as protocol_id,
    p.protocol_code as protocol_code,
    coalesce(ps.profitability_study_code, fa.profitability_study_code) as profitability_study_code,  
    ps.created_at as profitability_study_created_at,  
    fa.financial_approval_code as financial_approval_code,   
    fat.financial_approval_type_name as financial_approval_type_name, 
    fa.financial_approval_state as financial_approval_state,
    fa.responsible_user_id as responsible_user_id, 
    resolveDisplayName(ru.first_name, ru.last_name) as responsible_user_name,
    fa.sales_type as sales_type,
    fa.financing_type as financing_type,
    fa.buyback_type as buyback_type, 
    fa.is_international_validation as is_international,
    case when fa.financial_approval_state = 'R' then 
         (
           select string_agg(fag.authorization_group_name, ', ' order by faa.sort_order) 
           from dfa_financial_approval_authorization_ranking_group faarg
                join dfa_financial_approval_authorization faa ON (faa.financial_approval_authorization_ranking_group_id = faarg.financial_approval_authorization_ranking_group_id)
                join lfa_financial_approval_authorization_group fag ON (fag.financial_approval_authorization_group_id = faa.financial_approval_authorization_group_id)
           where faa.authorization_state = 'P' and fag.authorization_group_type = 'R' and faarg.financial_approval_id = fa.financial_approval_id
         )
         else null
    end as pending_financial_approval_authorization_group_names,  
    resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
    fa.created_at as created_at,
    resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
    fa.changed_at as changed_at
       
  from dfa_financial_approval fa
       left outer join dpr_profitability_study ps on (ps.profitability_study_id = fa.profitability_study_id)         
       left outer join dpr_protocol_request pr on (pr.protocol_request_id = fa.protocol_request_id)         
       left outer join dpr_protocol p on (p.protocol_id = coalesce(ps.protocol_id, pr.protocol_id, fa.protocol_id))
       left outer join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
       left outer join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id) 
       left outer join lsy_market_mandant mm on (mm.market_mandant_id = coalesce(pt.market_mandant_id, fa.market_mandant_id))  
       left outer join lsy_mandant md on (md.mandant_id = mm.mandant_id)   
       join dcu_customer c on (c.customer_id = coalesce(p.customer_id, fa.customer_id))  
       join lsy_market mk on (mk.market_id = c.market_id)
       join dsy_user ru on (ru.user_id = fa.responsible_user_id)
       left outer join dfa_financial_approval_type_version fatv on (fatv.financial_approval_type_version_id = fa.financial_approval_type_version_id)
       left outer join dfa_financial_approval_type fat on (fat.financial_approval_type_id = fatv.financial_approval_type_id)
       join lfa_financial_approval_customer_category facc on (facc.financial_approval_customer_category_id = fa.financial_approval_customer_category_id)     
       join dsy_user cru on (cru.user_id = fa.created_by)
       join dsy_user chu on (chu.user_id = fa.changed_by)
  
;



DROP VIEW v_user_role_for_grid
;
CREATE VIEW v_user_role_for_grid AS
  select 
    ur.user_role_id as user_role_id,  
    mk.market_id as market_id,
    mk.market_name as market_name,
    u.user_id as user_id,
    u.user_ident as user_ident,
    u.username as username,
    u.first_name as first_name,
    u.last_name as last_name,
    urd.user_role_code as user_role_code,
    (select string_agg(md.mandant_name, ', ' order by md.mandant_id)
     from lsy_mandant md
     where md.mandant_id = ur.mandant_id or md.mandant_id in (
         select urmmr.mandant_id
         from dsy_user_role_market_mandant_restriction  urmmr
              join dsy_user_role_market_restriction urmr on (urmr.user_role_market_restriction_id = urmmr.user_role_market_restriction_id)
         where urmr.user_role_id = ur.user_role_id and urmr.market_id = ur.market_id)) as mandant_names,
    coalesce(u.preferred_email, u.email) as email,
    coalesce(u.preferred_phone, u.phone) as phone,
    u.active as active,
    u.visible as visible,
    ur.is_confidential_data_accessible as is_confidential_data_accessible
    
  from dsy_user_role ur
       join dsy_user u on (u.user_id = ur.user_id)
       join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
       join lsy_market mk on (mk.market_id = ur.market_id)
  
;


