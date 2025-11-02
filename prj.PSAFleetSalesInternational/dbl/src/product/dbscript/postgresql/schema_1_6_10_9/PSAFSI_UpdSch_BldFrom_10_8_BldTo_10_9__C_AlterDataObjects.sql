/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

CREATE VIEW v_customer_payment_term_approval_item_for_grid
 AS
select 
  cptai.customer_payment_term_approval_item_id as customer_payment_term_approval_item_id,
  cpta.customer_payment_term_approval_id as customer_payment_term_approval_id,
  cpt.customer_payment_term_id as customer_payment_term_id,
  c.customer_id as customer_id,    
  c.market_id as market_id,       
  mk.market_name as market_name, 
  cpta.customer_payment_term_approval_code as customer_payment_term_approval_code,
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_vat_ident as customer_vat_ident,
  c.customer_legal_name as customer_legal_name,   
  c.city as city,
  c.zip as zip,
  cptai.customer_relation_type as customer_relation_type,
  mc.customer_id as master_customer_id,
  mc.customer_national_ident as master_customer_national_ident,
  ptltt.payment_term_lead_time_type_name as payment_term_lead_time_type_name,
  ptlt.lead_time_in_days as lead_time_in_days,
  cpt.valid_since as valid_since,
  cpt.valid_until as valid_until,
  cptai.state as state
  
from dcu_customer_payment_term_approval_item cptai
     join dcu_customer_payment_term_approval cpta on (cpta.customer_payment_term_approval_id = cptai.customer_payment_term_approval_id)
     join dcu_customer_payment_term cpt on (cpt.customer_payment_term_id = cptai.customer_payment_term_id)
     join dcu_customer c on (c.customer_id = cpt.customer_id)
     join lsy_market mk on (mk.market_id = c.market_id)
     left outer join dcu_customer mc on (mc.customer_id = c.master_customer_id)
     join lsy_payment_term_lead_time_type ptltt on (ptltt.payment_term_lead_time_type_id = cpt.payment_term_lead_time_type_id)
     left outer join lsy_payment_term_lead_time ptlt on (ptlt.payment_term_lead_time_id = cpt.payment_term_lead_time_id)
;
