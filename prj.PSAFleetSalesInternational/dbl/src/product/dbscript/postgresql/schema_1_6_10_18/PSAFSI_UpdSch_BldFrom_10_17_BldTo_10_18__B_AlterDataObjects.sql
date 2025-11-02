/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/


CREATE VIEW v_email_notification_configuration_for_grid
 AS
select 
  enc.email_notification_configuration_id,
  enc.market_id as market_id,       
  mk.market_name as market_name, 
  u.user_id as user_id,
  resolveDisplayName(u.first_name, u.last_name) as user_name,
  case when u.user_id is not null then u.email else enc.email end as email,
  case when exists (select 1 from dsy_email_notification_event_type enet where enet.email_notification_configuration_id = enc.email_notification_configuration_id and enet.event_type = 'CPTC') then true else false end as is_customer_payment_term_cancellation,
  case when exists (select 1 from dsy_email_notification_event_type enet where enet.email_notification_configuration_id = enc.email_notification_configuration_id and enet.event_type = 'CPTIV') then true else false end as is_customer_payment_term_invalid_vat,
  case when exists (select 1 from dsy_email_notification_event_type enet where enet.email_notification_configuration_id = enc.email_notification_configuration_id and enet.event_type = 'CPTACR') then true else false end as is_customer_payment_term_approval_creation,
  case when exists (select 1 from dsy_email_notification_event_type enet where enet.email_notification_configuration_id = enc.email_notification_configuration_id and enet.event_type = 'CPTACA') then true else false end as is_customer_payment_term_approval_expiration

from dsy_email_notification_configuration enc
     join lsy_market mk on (mk.market_id = enc.market_id)
     left outer join dsy_user u on (u.user_id = enc.user_id)
;


DROP VIEW v_customer_payment_term_for_grid
;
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
  null as created_by_user_name,
  null as created_at, 
  null as changed_by_user_name,
  null as changed_at   
from dcu_customer c
     left outer join lsy_payment_term_lead_time_type ptltt on (ptltt.is_default = true)
where not exists (select 1 from dcu_customer_payment_term cpt where cpt.customer_id = c.customer_id)

;



DROP VIEW v_customer_payment_term_approval_item_for_grid
;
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
  ptltt.payment_term_lead_time_type_id as payment_term_lead_time_type_id,
  ptltt.payment_term_lead_time_type_name as payment_term_lead_time_type_name,
  ptltt.resource_key_id as payment_term_lead_time_type_resource_key_id,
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

