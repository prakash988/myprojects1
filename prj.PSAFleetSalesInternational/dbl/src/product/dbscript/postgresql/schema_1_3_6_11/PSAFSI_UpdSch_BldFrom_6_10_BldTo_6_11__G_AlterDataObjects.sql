/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsa_sale ADD effective_delivery_date Timestamp(3);

begin transaction;

update dsa_sale
set effective_delivery_date = sales_date;

commit;


DROP VIEW v_bonus_payment_for_grid;

CREATE VIEW v_bonus_payment_for_grid
 AS
select
  bp.bonus_payment_id as bonus_payment_id,
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code, 
  b.bonus_id as bonus_id,
  b.bonus_code as bonus_code,  
  b.bonus_name as bonus_name,  
  b.bonus_type as bonus_type,                       
  rc.customer_id as customer_id,
  b.bonus_recipient_type as bonus_recipient_type,   
  rc.customer_code as bonus_recipient_code, 
  rc.customer_legal_name as bonus_recipient_name,  
  rc.customer_care_type as bonus_recipient_care_type, 
  p.protocol_id as protocol_id,
  p.protocol_code as protocol_code,
  pt.protocol_type_name as protocol_type_name,
  pt.protocol_level as protocol_level,
  s.promo_code_1 as promo_code,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,      
  pcm.discount as discount,
  case when s.deal_number is null then 'Indirect' else 'Direct' end as sales_type,
  s.vin as vin,
  s.dealer_number as dealer_number,
  s.order_number as order_number,
  s.order_date as order_date,
  s.effective_delivery_date as delivery_date,
  s.registration_date as registration_date,
  case when s.sales_cancellation_date is not null then true else false end as is_sales_cancelled,
  s.sales_cancellation_date as sales_cancellation_date,
  b.reference_date_type as reference_date_type,
  b.valid_since as bonus_valid_since,
  b.valid_until as bonus_valid_until,
  bl.volume_from || ' - ' || bl.volume_to as bonus_level,
  bp.payment_type as payment_type,
  b.bonus_calculation_type as bonus_calculation_type,  
  bp.evaluated_sale_count as evaluated_sale_count,
  bp.bonus_calculation_base_amount as bonus_calculation_base_amount,
  bp.bonus_calculation_base_percentage as bonus_calculation_base_percentage,
  bp.amount as bonus_amount,
  b.bonus_payment_schedule_type as bonus_payment_schedule_type,
  bp.is_paid as is_paid,
  case when ebp.external_bonus_payment_id is not null then true else false end as is_exported,
  resolveDisplayName(eslu.first_name, eslu.last_name) as exported_by_user_name,
  esl.performed_at as exported_at

from dbo_bonus_payment bp
     join lsy_external_system es on (es.external_system_code = 'ESSOR')
     join dbo_bonus b on (b.bonus_id = bp.bonus_id)   
     join lsy_market_mandant mm on (mm.market_mandant_id = b.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id) 
     join dbo_bonus_customer rbc on (rbc.bonus_id = b.bonus_id and rbc.is_bonus_recipient = true)
     join dcu_customer rc on (rc.customer_id = rbc.customer_id)
     join dbo_bonus_sale_evaluation bse on (bse.bonus_sale_evaluation_id = bp.bonus_sale_evaluation_id)
     join dsa_sale s on (s.sale_id = bse.sale_id) 
     join dpr_protocol p on (p.protocol_id = s.effective_protocol_id)
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     left outer join dpr_protocol_car_model pcm on (pcm.protocol_car_model_id = s.effective_protocol_car_model_id)
     left outer join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = pcm.protocol_base_condition_car_model_id)
     left outer join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)
     join dbo_bonus_level bl on (bl.bonus_level_id = bp.bonus_level_id)
     left outer join ebo_external_bonus_payment ebp on (ebp.bonus_payment_id = bp.bonus_payment_id and ebp.external_system_id = es.external_system_id)
	 left outer join ebo_external_bonus_payment_log ebpl on (ebpl.external_bonus_payment_log_id = ebp.last_external_export_log_id)
	 left outer join dsy_external_system_log esl on (esl.external_system_log_id = ebpl.external_system_log_id)
	 left outer join dsy_user eslu on (eslu.user_id = esl.performed_by)     
     
;
