/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_customer_interest_for_grid
;
CREATE VIEW v_customer_interest_for_grid
 AS
select
  ci.customer_interest_id as customer_interest_id,
  cig.market_id as market_id,
  cig.customer_interest_group_name as customer_interest_group_name,
  ci.customer_interest_name as customer_interest_name,
  cig.customer_interest_type as customer_interest_type,
  ci.active as active,            
  resolveDisplayName(u.first_name, u.last_name) as created_by_user_name,
  ci.create_date as created_at 
  
from lcu_customer_interest ci
     join lcu_customer_interest_group cig on (cig.customer_interest_group_id = ci.customer_interest_group_id)
     left outer join dsy_user u on (u.user_id = ci.create_user_id)
;



DROP VIEW v_customer_selection_for_grid
;
CREATE VIEW v_customer_selection_for_grid
 AS
select
  cs.customer_selection_id as customer_selection_id,
  cs.market_id as market_id,
  cs.customer_selection_name as customer_selection_name,
  (select count(*) from dcu_customer_selection_member csm where csm.customer_selection_id = cs.customer_selection_id) as customer_count, 
  (select count(*) from dcu_customer_selection_member csm where csm.customer_selection_id = cs.customer_selection_id and csm.customer_person_id is not null) as customer_person_count,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  cs.create_date as created_at,   
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  cs.change_date as changed_at,   
  resolveDisplayName(ce.first_name, ce.last_name) as exported_by_user_name,
  cs.exported_at as exported_at  
  
from dcu_customer_selection cs
     left outer join dsy_user cru on (cru.user_id = cs.create_user_id)
     left outer join dsy_user chu on (chu.user_id = cs.change_user_id)
     left outer join dsy_user ce on (ce.user_id = cs.exported_by)      
;

