/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_protocol_solicitation_car_model_for_grid;

CREATE VIEW v_protocol_solicitation_car_model_for_grid AS
   select
      pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id,
      pscm.protocol_solicitation_car_model_id as protocol_solicitation_car_model_id,
      ps.protocol_solicitation_id as protocol_solicitation_id, 
      cm.car_model_id as car_model_id,   
      cm.car_model_code as car_model_code, 
      cm.car_model_name as car_model_name,
      effcmsi.sort_order as car_model_sort_order,
      pscm.current_car_count as current_car_count,  
      pscm.current_discount as current_discount,    
      pscm.requested_car_count as requested_car_count, 
      pscm.requested_discount as requested_discount,
      pscm.car_model_comment as car_model_comment,
      pscm.change_date as change_date
    
    from dpr_protocol_solicitation ps
         left outer join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_id = ps.protocol_base_condition_id and (pbccm.protocol_id is null or pbccm.protocol_id = ps.protocol_id))
  	   left outer join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = ps.protocol_base_condition_id)
         left outer join dpr_scoring_group sg on (sg.scoring_group_id = ps.scoring_group_id and ps.protocol_base_condition_id is null)
         left outer join lca_car_model_set_item cmsi on (cmsi.car_model_set_id = sg.car_model_set_id)
         join lca_car_model cm on (cm.car_model_id = coalesce(pbccm.car_model_id, cmsi.car_model_id))     
  	   join lca_car_model_set_item effcmsi on (effcmsi.car_model_id = cm.car_model_id and effcmsi.car_model_set_id = coalesce(sg.car_model_set_id, pbc.car_model_set_id))
         left outer join dpr_protocol_solicitation_car_model pscm on (pscm.protocol_solicitation_id = ps.protocol_solicitation_id and (pscm.protocol_base_condition_car_model_id = pbccm.protocol_base_condition_car_model_id or pscm.car_model_id = cm.car_model_id))
    
;



DROP VIEW v_protocol_car_model_for_grid;

CREATE VIEW v_protocol_car_model_for_grid AS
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
    cm.car_model_version_code as car_model_version_code,
    pcm.car_count as car_count,  
    pcm.discount_type as discount_type,   
    pcm.discount as discount,           
    pscm.discount_amount as discount_amount, 
    pcm.dealer_rest_margin as dealer_rest_margin, 
    pcm.dealer_rest_margin_amount as dealer_rest_margin_amount, 
    case when pcm.profitability_study_car_model_id is not null then true else false end as is_profitability_study_car_model,
    pscm.estimated_rbcv_per_car_percentage as estimated_rbcv_per_car_percentage,  
    pscm.estimated_rbcv_per_car_amount as estimated_rbcv_per_car_amount,
    psc.currency_symbol as profitability_study_currency_symbol,    
    (select count(*) from lca_car_model_version cmv where cmv.car_model_id = cm.car_model_id) as car_model_version_count,
    (select count(*) from dpr_protocol_car_model_version pcmv where pcmv.protocol_car_model_id = pcm.protocol_car_model_id and pcmv.is_selected = true) as protocol_car_model_version_count,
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


DROP VIEW v_protocol_base_condition_car_model_for_grid;

CREATE VIEW v_protocol_base_condition_car_model_for_grid AS
  select 
      pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id,
      pbccm.protocol_base_condition_id as protocol_base_condition_id,
      cm.car_model_id as car_model_id,
      cm.car_model_code as car_model_code,
      cm.car_model_name as car_model_name,
  	cmsi.sort_order as car_model_sort_order,
      pbccm.default_discount as default_discount,
      pbccm.default_dealer_rest_margin as default_dealer_rest_margin,
      pbccm.default_dealer_rest_margin_amount as default_dealer_rest_margin_amount,  
      pbccm.is_default_car_model_version_defined as is_default_car_model_version_defined,
      dcmv.car_model_version_id as default_car_model_version_id,
      ecmv.car_model_version_code as default_car_model_version_code,  
      ecmv.car_model_version_name as default_car_model_version_name, 
      pbccm.change_date as change_date
      
    from dpr_protocol_base_condition_car_model pbccm
         join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = pbccm.protocol_base_condition_id)
         join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)
  	   left outer join lca_car_model_set_item cmsi on (cmsi.car_model_set_id = pbc.car_model_set_id and cmsi.car_model_id = cm.car_model_id)
         left outer join lca_car_model_version dcmv on (dcmv.car_model_version_id = (case when pbccm.is_default_car_model_version_defined then pbccm.default_car_model_version_id else cm.default_car_model_version_id end))
         left outer join eca_external_car_model_version ecmv on (ecmv.external_car_model_version_id = dcmv.external_car_model_version_id)
    where pbccm.protocol_id is null
;



DROP VIEW v_protocol_base_condition_car_model_trn_for_grid;

CREATE VIEW v_protocol_base_condition_car_model_trn_for_grid AS
  select 
      pbccmt.protocol_base_condition_car_model_trn_id as protocol_base_condition_car_model_trn_id,
      coalesce(pbccm.protocol_base_condition_id, pbccmt.protocol_base_condition_id) as protocol_base_condition_id,
      pbccm.protocol_base_condition_car_model_id as protocol_base_condition_car_model_id,
      pbccmt.transaction_id as transaction_id,
      cm.car_model_id as car_model_id,
      cm.car_model_code as car_model_code,
      cm.car_model_name as car_model_name,
      cmsi.sort_order as car_model_sort_order,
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
       left outer join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = coalesce(pbccm.protocol_base_condition_id, pbccmt.protocol_base_condition_id))
       left outer join lca_car_model cm on (cm.car_model_id = coalesce(pbccmt.car_model_id, pbccm.car_model_id))
       left outer join lca_car_model_set_item cmsi on (cmsi.car_model_set_id = pbc.car_model_set_id and cmsi.car_model_id = cm.car_model_id)       
       left outer join lca_car_model_version dcmv on (dcmv.car_model_version_id = (case when pbccmt.is_default_car_model_version_defined then pbccmt.default_car_model_version_id else cm.default_car_model_version_id end))
       left outer join eca_external_car_model_version ecmv on (ecmv.external_car_model_version_id = dcmv.external_car_model_version_id) 
  
;




