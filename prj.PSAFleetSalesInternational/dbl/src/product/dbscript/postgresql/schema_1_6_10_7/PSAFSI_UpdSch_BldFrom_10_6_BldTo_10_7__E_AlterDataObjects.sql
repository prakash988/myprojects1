/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_payment_term_lead_time_type_for_view;

CREATE VIEW v_payment_term_lead_time_type_for_grid
 AS
select 
  ptltt.payment_term_lead_time_type_id as payment_term_lead_time_type_id,
  ptltt.payment_term_lead_time_type_code as payment_term_lead_time_type_code,
  ptltt.payment_term_lead_time_type_name as payment_term_lead_time_type_name,
  ptltt.active as active,
  ptltt.is_default as is_default,
  (select string_agg(m.market_code, ', ' order by m.market_code)
   from lsy_payment_term_lead_time_type_restriction ptlttr
        join lsy_market m on (m.market_id = ptlttr.market_id)
   where ptlttr.payment_term_lead_time_type_id = ptltt.payment_term_lead_time_type_id) as market_codes,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  ptltt.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  ptltt.changed_at as changed_at 
  
from lsy_payment_term_lead_time_type ptltt 
     join dsy_user cru on (cru.user_id = ptltt.created_by)
     join dsy_user chu on (chu.user_id = ptltt.changed_by)
;


