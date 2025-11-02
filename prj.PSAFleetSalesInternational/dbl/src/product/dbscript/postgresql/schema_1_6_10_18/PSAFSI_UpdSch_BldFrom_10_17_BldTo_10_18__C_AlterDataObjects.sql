/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_customer_payment_term_for_grid;

CREATE VIEW v_customer_payment_term_for_grid
 AS
select 
  cpt.customer_payment_term_id as customer_payment_term_id,
  cpt.customer_id as customer_id,
  cpt.customer_national_ident as customer_national_ident, 
  cpt.customer_vat_ident as customer_vat_ident, 
  ptltt.payment_term_lead_time_type_id as payment_term_lead_time_type_id,
  ptltt.payment_term_lead_time_type_name as payment_term_lead_time_type_name,
  ptltt.resource_key_id as payment_term_lead_time_type_resource_key_id,
  ptlt.lead_time_in_days as lead_time_in_days,
  ptltt.is_default as is_default,
  cpt.valid_since as valid_since,
  cpt.valid_until as valid_until,
  cpt.state as state,
  cptai.customer_payment_term_approval_id as customer_payment_term_approval_id,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  cpt.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  cpt.changed_at as changed_at,
  cpt.change_date as change_date  
  
from dcu_customer_payment_term cpt 
     join lsy_payment_term_lead_time_type ptltt on (ptltt.payment_term_lead_time_type_id = cpt.payment_term_lead_time_type_id)
     left outer join lsy_payment_term_lead_time ptlt on (ptlt.payment_term_lead_time_id = cpt.payment_term_lead_time_id)
     left outer join dcu_customer_payment_term_approval_item cptai on (cptai.customer_payment_term_id = cpt.customer_payment_term_id)
     join dsy_user cru on (cru.user_id = cpt.created_by)
     join dsy_user chu on (chu.user_id = cpt.changed_by)

union all

select
  100000000 + c.customer_id as customer_payment_term_id,
  c.customer_id as customer_id, 
  c.customer_national_ident as customer_national_ident, 
  c.customer_vat_ident as customer_vat_ident,      
  ptltt.payment_term_lead_time_type_id as payment_term_lead_time_type_id,
  ptltt.payment_term_lead_time_type_name as payment_term_lead_time_type_name,
  ptltt.resource_key_id as payment_term_lead_time_type_resource_key_id,
  null as lead_time_in_days,
  ptltt.is_default as is_default,
  c.create_date::date as valid_since,
  '2099-12-31 23:59:59.999' as valid_until,
  'A' as state,
  null as customer_payment_term_approval_id,
  null as created_by_user_name,
  null as created_at, 
  null as changed_by_user_name,
  null as changed_at,
  null as change_date   
from dcu_customer c
     left outer join lsy_payment_term_lead_time_type ptltt on (ptltt.is_default = true)
where not exists (select 1 from dcu_customer_payment_term cpt where cpt.customer_id = c.customer_id)

;

