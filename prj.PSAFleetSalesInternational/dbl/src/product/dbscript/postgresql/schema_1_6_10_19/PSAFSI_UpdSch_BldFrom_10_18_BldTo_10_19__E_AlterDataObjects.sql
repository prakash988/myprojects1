/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/


CREATE VIEW v_protocol_mass_operation_for_grid
 AS
select
  pmo.protocol_mass_operation_id as protocol_mass_operation_id,
  pmo.protocol_base_condition_id as protocol_base_condition_id,
  pmo.operation_type as operation_type, 
  pmo.operation_state as operation_state, 
  resolveDisplayName(osu.first_name, osu.last_name) as operation_state_changed_by_user_name,
  pmo.operation_state_changed_at as operation_state_changed_at,
  pmo.document_id as document_id,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  pmo.created_at as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  pmo.changed_at as changed_at
  
from dpr_protocol_mass_operation pmo
     join dsy_user osu on (osu.user_id = pmo.operation_state_changed_by)
     join dsy_user cru on (cru.user_id = pmo.created_by)
     join dsy_user chu on (chu.user_id = pmo.changed_by)


;



CREATE VIEW v_protocol_operation_descriptor_for_grid
 AS
select 
  pod.protocol_operation_descriptor_id as protocol_operation_descriptor_id,
  pod.protocol_mass_operation_id as protocol_mass_operation_id,
  pod.operation_type as operation_type, 
  pod.customer_id as customer_id,
  case when c.customer_id is not null then c.customer_national_ident else pod.customer_national_ident end as customer_national_ident,  
  case when c.customer_id is not null then c.customer_legal_name else pod.customer_name end as customer_name,
  p.protocol_id as protocol_id,
  p.protocol_code as protocol_code

from dpr_protocol_operation_descriptor pod
     left outer join dcu_customer c on (c.customer_id = pod.customer_id)    
     left outer join dpr_protocol p on (p.protocol_id = pod.protocol_id)
;
