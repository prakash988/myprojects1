/*
  Alter database objects

  (c) 2015 Baader Computer, Roman Kunovsky

*/


ALTER VIEW v_contact_for_grid
 AS
  select
  c.contact_id as contact_id,   
  coalesce(d.mandant_id, cud.mandant_id) as mandant_id, 
  d.dealer_id as dealer_id,                                                       
  cu.customer_id as customer_id,  
  case when d.dealer_id is not null then 'D' when cu.customer_id is not null then 'C' else null end as contact_target_type,                                                    
  cu.business_customer_number as contact_target_number,
  coalesce(d.dealer_name, cu.customer_name) as contact_target_name,
  coalesce(d.dealer_number, coalesce(cu.business_customer_number, substring(cu.customer_name, 1, 3))) as contact_target_title,
  coalesce(d.zip, cu.zip) as contact_target_zip,
  coalesce(d.city, cu.city) as contact_target_city,
  cuc.customer_classification_name as customer_classification_name,   
  dbo.resolveContactTrafficLight(c.contact_state, c.contact_start_date) as traffic_light,
  c.contact_type as contact_type,
  c.contact_state as contact_state,
  cc.contact_category_name as contact_category_name,
  c.contact_start_date as contact_start_date,
  c.contact_end_date as contact_end_date,
  c.responsible_user_id as responsible_user_id,     
  dbo.resolveDisplayName(cru.first_name, cru.last_name) as responsible_user_name,
  dbo.resolveDisplayName(ccu.first_name, ccu.last_name) as contact_created_by_user_name,
  c.contact_created_at as contact_created_at,
  dbo.resolveContactParticipants(c.contact_id) as contact_participants,
  cu.customer_buy_phase_state as customer_buy_phase_state, 
  c.is_confidential as is_confidential
   
from dco_contact c
     left outer join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join dcu_customer cu on (cu.customer_id = c.customer_id)
     left outer join dsy_dealer cud on (cud.dealer_id = cu.dealer_id)
     left outer join lcu_customer_classification cuc on (cuc.customer_classification_id = cu.customer_classification_id)     
     join dsy_user ccu on (ccu.user_id = c.contact_created_by)    
     join dsy_user cru on (cru.user_id = c.responsible_user_id)
     join dco_contact_category cc on (cc.contact_category_id = c.contact_category_id) 
go