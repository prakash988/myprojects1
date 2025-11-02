/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dfa_financial_approval_email_notification ADD is_confidential Boolean;


DROP VIEW v_protocol_history_for_grid;
CREATE VIEW v_protocol_history_for_grid AS
  select 
    'P' || ph.protocol_history_id as protocol_history_ident,
    ph.protocol_id as protocol_id,
    'P' as protocol_change_type,
    resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
    ph.changed_at as changed_at,
    resolveDisplayName(pou.first_name, pou.last_name) as protocol_owner_user_name,
    ph.valid_since as protocol_valid_since,
    ph.valid_until as protocol_valid_until,
    (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
     from dpr_protocol_promo_code_history ppch       
          join dpr_promo_code pc on (pc.promo_code_id = ppch.promo_code_id) 
     where ppch.protocol_history_id = ph.protocol_history_id) as promo_codes,
     ph.protocol_state as protocol_state,
     ph.financing_type as financing_type,
     ph.is_sent_to_customer as is_sent_to_customer,
     ph.is_signed as is_signed,  
     ph.comment as comment,   
     ph.is_confidential as is_confidential, 
  
     pr.protocol_request_id as protocol_request_id,
     pr.protocol_request_code as protocol_request_code,
     null as car_model_code, 
     null as car_model_name,
     null::timestamp as protocol_car_model_valid_since,
     null::timestamp as protocol_car_model_valid_until,
     null as transform_type,
     null::integer as car_count,
     null::numeric as discount,    
     null::numeric as dealer_rest_margin,
     null::numeric as dealer_rest_margin_amount,
     
     ph.dealer_access_type as dealer_access_type,
     null::integer as dealer_id,
     null as dealer_number,
     null as dealer_name,
     null::timestamp as protocol_dealer_valid_since,
     null::timestamp as protocol_dealer_valid_until,
     
     null::integer as customer_id,
     null as customer_national_ident,
     null as customer_legal_name,
     null::timestamp as protocol_leaser_valid_since,
     null::timestamp as protocol_leaser_valid_until,
     
     null as benefit_name,
     null as benefit_description,
     
     false as is_deleted   
    
  from dpr_protocol_history ph
       join dsy_user chu on (chu.user_id = ph.changed_by)
       left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))
       left outer join dpr_protocol_request pr on (pr.protocol_request_id = ph.protocol_request_id)
  
  union all
  
  select 
    'C' || pcmh.protocol_car_model_history_id as protocol_history_ident,
    ph.protocol_id as protocol_id,
    'C' as protocol_change_type,
    resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
    pcmh.changed_at as changed_at,
    resolveDisplayName(pou.first_name, pou.last_name) as protocol_owner_user_name,
    ph.valid_since as protocol_valid_since,
    ph.valid_until as protocol_valid_until,
    (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
     from dpr_protocol_promo_code_history ppch       
          join dpr_promo_code pc on (pc.promo_code_id = ppch.promo_code_id) 
     where ppch.protocol_history_id = ph.protocol_history_id) as promo_codes,
     ph.protocol_state as protocol_state,
     ph.financing_type as financing_type,
     ph.is_sent_to_customer as is_sent_to_customer,
     ph.is_signed as is_signed,          
     ph.comment as comment,
     ph.is_confidential as is_confidential, 
     
     pr.protocol_request_id as protocol_request_id,
     pr.protocol_request_code as protocol_request_code,
     cm.car_model_code as car_model_code, 
     cm.car_model_name as car_model_name,
     pcmh.valid_since as protocol_car_model_valid_since,
     pcmh.valid_until as protocol_car_model_valid_until,
     prcm.transform_type as transform_type,
     pcmh.car_count as car_count,
     pcmh.discount as discount,    
     pcmh.dealer_rest_margin as dealer_rest_margin,
     pcmh.dealer_rest_margin_amount as dealer_rest_margin_amount,
     
     ph.dealer_access_type as dealer_access_type,
     null::integer as dealer_id,
     null as dealer_number,
     null as dealer_name,
     null::timestamp as protocol_dealer_valid_since,
     null::timestamp as protocol_dealer_valid_until,
     
     null::integer as customer_id,
     null as customer_national_ident,
     null as customer_legal_name,
     null::timestamp as protocol_leaser_valid_since,
     null::timestamp as protocol_leaser_valid_until,
  
     null as benefit_name,
     null as benefit_description,
  
     pcmh.is_deleted as is_deleted   
    
  from dpr_protocol_car_model_history pcmh
       join dpr_protocol_history ph on (ph.protocol_history_id = pcmh.protocol_history_id)
       join dsy_user chu on (chu.user_id = pcmh.changed_by)
       left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))
       left outer join dpr_protocol_request_car_model prcm on (prcm.protocol_request_car_model_id = pcmh.protocol_request_car_model_id)
       left outer join dpr_protocol_request pr on (pr.protocol_request_id = coalesce(prcm.protocol_request_id, pcmh.deleted_in_protocol_request_id, ph.protocol_request_id))
       join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = pcmh.protocol_base_condition_car_model_id)
       join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)        
      
  union all
  
  select 
    'D' || pdah.protocol_dealer_access_history_id as protocol_history_ident,
    ph.protocol_id as protocol_id,
    'D' as protocol_change_type,
    resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
    pdah.changed_at as changed_at,
    resolveDisplayName(pou.first_name, pou.last_name) as protocol_owner_user_name,
    ph.valid_since as protocol_valid_since,
    ph.valid_until as protocol_valid_until,
    (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
     from dpr_protocol_promo_code_history ppch       
          join dpr_promo_code pc on (pc.promo_code_id = ppch.promo_code_id) 
     where ppch.protocol_history_id = ph.protocol_history_id) as promo_codes,
     ph.protocol_state as protocol_state,
     ph.financing_type as financing_type,
     ph.is_sent_to_customer as is_sent_to_customer,
     ph.is_signed as is_signed,    
     ph.comment as comment,
     ph.is_confidential as is_confidential, 
     
     null::integer as protocol_request_id,
     null as protocol_request_code,
     null as car_model_code, 
     null as car_model_name,
     null::timestamp as protocol_car_model_valid_since,
     null::timestamp as protocol_car_model_valid_until,
     null as transform_type,
     null::integer as car_count,
     null::numeric as discount,
     null::numeric as dealer_rest_margin,
     null::numeric as dealer_rest_margin_amount,
     
     ph.dealer_access_type as dealer_access_type,
     d.dealer_id as dealer_id,
     d.dealer_number as dealer_number,
     d.dealer_name as dealer_name,
     coalesce(pdah.valid_since, ph.valid_since) as protocol_dealer_valid_since,
     coalesce(pdah.valid_until, ph.valid_until) as protocol_dealer_valid_until,
     
     null::integer as customer_id,
     null as customer_national_ident,
     null as customer_legal_name,
     null::timestamp as protocol_leaser_valid_since,
     null::timestamp as protocol_leaser_valid_until,
     
     null as benefit_name,
     null as benefit_description,
     
     pdah.is_deleted as is_deleted   
    
  from dpr_protocol_dealer_access_history pdah
       join dpr_protocol_history ph on (ph.protocol_history_id = pdah.protocol_history_id)
       join dsy_user chu on (chu.user_id = pdah.changed_by)
       left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))
       join dsy_dealer d on (d.dealer_id = pdah.dealer_id)        
  
  union all
  
  select 
    'L' || plh.protocol_leaser_history_id as protocol_history_ident,
    ph.protocol_id as protocol_id,
    'L' as protocol_change_type,
    resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
    plh.changed_at as changed_at,
    resolveDisplayName(pou.first_name, pou.last_name) as protocol_owner_user_name,
    ph.valid_since as protocol_valid_since,
    ph.valid_until as protocol_valid_until,
    (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
     from dpr_protocol_promo_code_history ppch       
          join dpr_promo_code pc on (pc.promo_code_id = ppch.promo_code_id) 
     where ppch.protocol_history_id = ph.protocol_history_id) as promo_codes,
     ph.protocol_state as protocol_state,
     ph.financing_type as financing_type,
     ph.is_sent_to_customer as is_sent_to_customer,
     ph.is_signed as is_signed,
     ph.comment as comment,
     ph.is_confidential as is_confidential, 
     
     null::integer as protocol_request_id,
     null as protocol_request_code,
     null as car_model_code, 
     null as car_model_name,
     null::timestamp as protocol_car_model_valid_since,
     null::timestamp as protocol_car_model_valid_until,
     null as transform_type,
     null::integer as car_count,
     null::numeric as discount,
     null::numeric as dealer_rest_margin,
     null::numeric as dealer_rest_margin_amount,
     
     ph.dealer_access_type as dealer_access_type,
     null::integer as dealer_id,
     null as dealer_number,
     null as dealer_name,
     null::timestamp as protocol_dealer_valid_since,
     null::timestamp as protocol_dealer_valid_until,
     
     c.customer_id as customer_id,
     c.customer_national_ident as customer_national_ident,
     c.customer_legal_name as customer_legal_name,
     coalesce(plh.valid_since, ph.valid_since) as protocol_leaser_valid_since,
     coalesce(plh.valid_until, ph.valid_until) as protocol_leaser_valid_until,
     
     null as benefit_name,
     null as benefit_description,
  
     plh.is_deleted as is_deleted   
    
  from dpr_protocol_leaser_history plh
       join dpr_protocol_history ph on (ph.protocol_history_id = plh.protocol_history_id)
       join dsy_user chu on (chu.user_id = plh.changed_by)
       left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))
       join dcu_customer c on (c.customer_id = plh.customer_id)     
  
  union all
  
  select 
    'B' || pbh.protocol_benefit_history_id as protocol_history_ident,
    ph.protocol_id as protocol_id,
    'B' as protocol_change_type,
    resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
    pbh.changed_at as changed_at,
    resolveDisplayName(pou.first_name, pou.last_name) as protocol_owner_user_name,
    ph.valid_since as protocol_valid_since,
    ph.valid_until as protocol_valid_until,
    (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
     from dpr_protocol_promo_code_history ppch       
          join dpr_promo_code pc on (pc.promo_code_id = ppch.promo_code_id) 
     where ppch.protocol_history_id = ph.protocol_history_id) as promo_codes,
     ph.protocol_state as protocol_state,
     ph.financing_type as financing_type,
     ph.is_sent_to_customer as is_sent_to_customer,
     ph.is_signed as is_signed,
     ph.comment as comment,
     ph.is_confidential as is_confidential, 
     
     pr.protocol_request_id as protocol_request_id,
     pr.protocol_request_code as protocol_request_code,
     null as car_model_code, 
     null as car_model_name,
     null::timestamp as protocol_car_model_valid_since,
     null::timestamp as protocol_car_model_valid_until,
     null as transform_type,
     null::integer as car_count,
     null::numeric as discount,
     null::numeric as dealer_rest_margin,
     null::numeric as dealer_rest_margin_amount,
     
     ph.dealer_access_type as dealer_access_type,
     null::integer as dealer_id,
     null as dealer_number,
     null as dealer_name,
     null::timestamp as protocol_dealer_valid_since,
     null::timestamp as protocol_dealer_valid_until,
     
     null::integer as customer_id,
     null as customer_national_ident,
     null as customer_legal_name,
     null::timestamp as protocol_leaser_valid_since,
     null::timestamp as protocol_leaser_valid_until,
     
     coalesce(b.benefit_name, pbh.benefit_name) as benefit_name,
     pbh.description as benefit_description,
     
     pbh.is_deleted as is_deleted   
    
  from dpr_protocol_benefit_history pbh
       join dpr_protocol_history ph on (ph.protocol_history_id = pbh.protocol_history_id)
       join dsy_user chu on (chu.user_id = pbh.changed_by)
       left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))
       left outer join dsy_benefit b on (b.benefit_id = pbh.benefit_id)        
       left outer join dpr_protocol_request_benefit prb on (prb.protocol_request_benefit_id = pbh.protocol_request_benefit_id)
       left outer join dpr_protocol_request pr on (pr.protocol_request_id = prb.protocol_request_id)
;



DROP VIEW v_financial_approval_email_notification_for_grid;
CREATE VIEW v_financial_approval_email_notification_for_grid AS
  select 
    faen.financial_approval_email_notification_id as financial_approval_email_notification_id,
    faen.market_id as market_id,
    faen.mandant_id as mandant_id,
    faag.authorization_group_name as authorization_group_name,
    coalesce(mk.market_name, '_all_') as market_name,
    coalesce(md.mandant_code, '_all_') as mandant_code,
    coalesce(facc.customer_category_name, '_all_') as customer_category_name,
    coalesce(facs.car_segment_name, '_all_') as car_segment_name,
    case faen.is_buyback when true then 'Y' when false then 'N' else 'A' end as buyback,
    case faen.is_f2m when true then 'Y' when false then 'N' else 'A' end as f2m,
    case faen.is_confidential when true then 'Y' when false then 'N' else 'A' end as confidential,
    faen.email as email,
    faen.comment as comment
  
  from dfa_financial_approval_email_notification faen
       join lfa_financial_approval_authorization_group faag on (faag.financial_approval_authorization_group_id = faen.financial_approval_authorization_group_id)
       left outer join lsy_market mk on (mk.market_id = faen.market_id)
       left outer join lsy_mandant md on (md.mandant_id = faen.mandant_id)
       left outer join lfa_financial_approval_customer_category facc on (facc.financial_approval_customer_category_id = faen.financial_approval_customer_category_id)
       left outer join lfa_financial_approval_car_segment facs on (facs.financial_approval_car_segment_id = faen.financial_approval_car_segment_id)
;



DROP VIEW v_protocol_solicitation_car_model_for_grid;
CREATE VIEW v_protocol_solicitation_car_model_for_grid AS
  select
    pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id,
    pscm.protocol_solicitation_car_model_id as protocol_solicitation_car_model_id,
    ps.protocol_solicitation_id as protocol_solicitation_id, 
    cm.car_model_id as car_model_id,   
    cm.car_model_code as car_model_code, 
    cm.car_model_name as car_model_name,
    coalesce(pbccm.sort_order, cmsi.sort_order) as car_model_sort_order,
    pscm.current_car_count as current_car_count,  
    pscm.current_discount as current_discount,    
    pscm.requested_car_count as requested_car_count, 
    pscm.requested_discount as requested_discount,
    pscm.car_model_comment as car_model_comment,
    pscm.change_date as change_date
  
  from dpr_protocol_solicitation ps
       left outer join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_id = ps.protocol_base_condition_id and (pbccm.protocol_id is null or pbccm.protocol_id = ps.protocol_id))
       left outer join dpr_scoring_group sg on (sg.scoring_group_id = ps.scoring_group_id and ps.protocol_base_condition_id is null)
       left outer join lca_car_model_set_item cmsi on (cmsi.car_model_set_id = sg.car_model_set_id)
       join lca_car_model cm on (cm.car_model_id = coalesce(pbccm.car_model_id, cmsi.car_model_id))     
  	 left outer join dpr_protocol_solicitation_car_model pscm on (pscm.protocol_solicitation_id = ps.protocol_solicitation_id and (pscm.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id or pscm.car_model_id = cm.car_model_id))
  
;

