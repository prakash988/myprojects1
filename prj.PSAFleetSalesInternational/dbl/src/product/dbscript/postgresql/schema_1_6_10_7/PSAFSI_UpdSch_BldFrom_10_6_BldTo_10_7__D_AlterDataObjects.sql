/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_payment_term_lead_time_for_grid;

CREATE VIEW v_payment_term_lead_time_for_grid
 AS
select 
  ptlt.payment_term_lead_time_id as payment_term_lead_time_id,
  ptlt.payment_term_lead_time_code as payment_term_lead_time_code,
  ptlt.lead_time_in_days as lead_time_in_days,
  ptlt.active as active,
  (select string_agg(m.market_code, ', ' order by m.market_code)
   from lsy_payment_term_lead_time_restriction ptltr
        join lsy_market m on (m.market_id = ptltr.market_id)
   where ptltr.payment_term_lead_time_id = ptlt.payment_term_lead_time_id) as market_codes,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  ptlt.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  ptlt.changed_at as changed_at 
  
from lsy_payment_term_lead_time ptlt 
     join dsy_user cru on (cru.user_id = ptlt.created_by)
     join dsy_user chu on (chu.user_id = ptlt.changed_by)
;



DROP VIEW v_payment_term_lead_time_type_for_view;

CREATE VIEW v_payment_term_lead_time_type_for_view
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




CREATE VIEW v_customer_payment_term_for_grid
 AS
select 
  cpt.customer_payment_term_id as customer_payment_term_id,
  cpt.customer_id as customer_id,
  ptltt.payment_term_lead_time_type_name as payment_term_lead_time_type_name,
  ptlt.lead_time_in_days as lead_time_in_days,
  cpt.valid_since as valid_since,
  cpt.valid_until as valid_until,
  cpt.state as state,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  cpt.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  cpt.changed_at as changed_at 
  
from dcu_customer_payment_term cpt 
     join lsy_payment_term_lead_time_type ptltt on (ptltt.payment_term_lead_time_type_id = cpt.payment_term_lead_time_type_id)
     left outer join lsy_payment_term_lead_time ptlt on (ptlt.payment_term_lead_time_id = cpt.payment_term_lead_time_id)
     join dsy_user cru on (cru.user_id = cpt.created_by)
     join dsy_user chu on (chu.user_id = cpt.changed_by)

union all

select
  100000000 + c.customer_id as customer_payment_term_id,
  c.customer_id as customer_id,
  ptltt.payment_term_lead_time_type_name as payment_term_lead_time_type_name,
  null as lead_time_in_days,
  c.create_date::date as valid_since,
  '2099-12-31 23:59:59.999' as valid_until,
  'A' as state,
  null as created_by_user_name,
  null as created_at, 
  null as changed_by_user_name,
  null as changed_at   
from dcu_customer c
     left outer join lsy_payment_term_lead_time_type ptltt on (ptltt.is_default = true)
where not exists (select 1 from dcu_customer_payment_term cpt where cpt.customer_id = c.customer_id)

;

