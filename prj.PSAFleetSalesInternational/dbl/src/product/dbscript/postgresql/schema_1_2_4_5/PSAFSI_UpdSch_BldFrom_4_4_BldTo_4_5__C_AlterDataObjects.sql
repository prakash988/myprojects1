/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/


DROP VIEW v_bonus_for_grid;

CREATE VIEW v_bonus_for_grid
 AS
select
  b.bonus_id as bonus_id,       
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  b.bonus_code as bonus_code,  
  b.bonus_name as bonus_name,  
  b.bonus_short_name as bonus_short_name,  
  b.bonus_type as bonus_type,          
  b.bonus_perimeter as bonus_perimeter,          
  b.bonus_recipient_type as bonus_recipient_type,   
  (select string_agg(c.customer_national_ident, ', ' order by bc.bonus_customer_id) from dbo_bonus_customer bc join dcu_customer c on (c.customer_id = bc.customer_id) where bc.bonus_id = b.bonus_id) as bonus_recipient_codes, 
  (select string_agg(c.customer_legal_name, ', ' order by bc.bonus_customer_id) from dbo_bonus_customer bc join dcu_customer c on (c.customer_id = bc.customer_id) where bc.bonus_id = b.bonus_id) as bonus_recipient_names, 
  b.bonus_calculation_type as bonus_calculation_type,  
  b.reference_date_type as reference_date_type,
  resolveProtocolOwnerUserId(b.kam_district_id, b.sales_area_id) as owner_user_id,
  resolveProtocolOwnerUserName(b.kam_district_id, b.sales_area_id) as owner_user_name,
  resolveProtocolOwnerAreaName(b.kam_district_id, b.sales_area_id) as owner_area_name,
  b.valid_since as valid_since,
  b.valid_until as valid_until,      
  b.bonus_state as bonus_state,
  0 as car_count,
  0.00 as total_amount,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  b.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  b.changed_at as changed_at 
  
from dbo_bonus b
     join lsy_market_mandant mm on (mm.market_mandant_id = b.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     join dsy_user cru on (cru.user_id = b.created_by)
     join dsy_user chu on (chu.user_id = b.changed_by)
;
