/*
  Alter database objects

  (c) 2013 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lcu_customer_origin_group ADD mandant_id Int NOT NULL
go


CREATE INDEX idx_lcu_customer_origin_group_1 ON lcu_customer_origin_group (mandant_id)
go

ALTER TABLE lcu_customer_origin_group DROP CONSTRAINT ak_lcu_customer_origin_group_1
go

ALTER TABLE lcu_customer_origin_group ADD CONSTRAINT ak_lcu_customer_origin_group_1 UNIQUE (mandant_id, customer_origin_group_code)
go

ALTER TABLE lcu_customer_origin DROP CONSTRAINT ak_lcu_customer_origin_1
go

ALTER TABLE lcu_customer_origin ADD CONSTRAINT ak_lcu_customer_origin_1 UNIQUE (customer_origin_group_id, customer_origin_code)
go

ALTER TABLE lcu_customer_origin_group ADD CONSTRAINT rel_lcu_customer_origin_group_1 FOREIGN KEY (mandant_id) REFERENCES [lsy_mandant] (mandant_id)
go


ALTER TABLE lta_task_category DROP CONSTRAINT rel_lsc_task_category_1
go

ALTER TABLE lta_task_category ADD CONSTRAINT rel_lta_task_category_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go



DROP VIEW v_contact_for_grid
go

CREATE VIEW v_contact_for_grid
 AS
  select
  c.contact_id as contact_id,   
  coalesce(d.mandant_id, cud.mandant_id) as mandant_id, 
  d.dealer_id as dealer_id,                                                       
  cu.customer_id as customer_id,  
  case when d.dealer_id is not null then 'D' when cu.customer_id is not null then 'C' else null end as contact_target_type,                                                    
  coalesce(d.dealer_name, cu.customer_name) as contact_target_name,
  coalesce(d.dealer_number, cu.business_customer_number) as contact_target_title,
  c.contact_type as contact_type,
  c.contact_state as contact_state,
  cc.contact_category_name as contact_category_name,
  c.contact_start_date as contact_start_date,
  c.contact_end_date as contact_end_date,    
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
     join dsy_user ccu on (ccu.user_id = c.contact_created_by)    
     join dsy_user cru on (cru.user_id = c.responsible_user_id)
     join dco_contact_category cc on (cc.contact_category_id = c.contact_category_id) 
go

