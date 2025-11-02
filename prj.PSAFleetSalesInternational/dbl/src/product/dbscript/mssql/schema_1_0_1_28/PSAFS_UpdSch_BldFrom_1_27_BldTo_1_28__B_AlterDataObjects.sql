/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/



ALTER VIEW v_customer_for_grid
 AS
  select 
  c.customer_id as customer_id, 
  d.dealer_id as dealer_id,   
  d.mandant_id as mandant_id,
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  c.street as street,
  c.street_number as street_number,
  c.city as city,
  c.zip as zip,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  case when d.is_mandant_dealer = 1 then 0 else 1 end as is_local_dealer,
  case when d.is_mandant_dealer = 1 then dbo.resolveDisplayName(u.first_name, u.last_name) else dbo.resolveDisplayName(dp.first_name, dp.last_name) end as responsible_dealer_person_name,
  dbo.resolveDisplayName(u.first_name, u.last_name) as responsible_sales_area_user_name,
  sa.sales_area_name as sales_area_name, 
  c.customer_type as customer_type,
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then 1 else 0 end as is_direct_customer_care,
  dbo.resolveCustomerRelationType(c.customer_id) as customer_relation_type, 
  ct.contract_type_name as contract_type_name,
  ch.contract_state as contract_state,
  co.valid_until as contract_valid_until
  
from dcu_customer c 
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join dsy_dealer_person dp on (dp.dealer_person_id = c.responsible_dealer_person_id)
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(c.preferred_sales_area_id, d.sales_area_id))
     left outer join dsy_user_sales_area usa on (usa.mandant_id = d.mandant_id and usa.sales_area_id = sa.sales_area_id and usa.responsible = 1)
     left outer join dsy_user u on (u.user_id = usa.user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)
     left outer join dcu_customer mc on (mc.customer_id = c.master_customer_id)
     left outer join dcu_contract co on (co.contract_id = (case when mc.customer_id is not null then mc.last_contract_id else c.last_contract_id end))
     left outer join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id)
     left outer join lcu_contract_type ct on (ct.contract_type_id = ch.contract_type_id)
go