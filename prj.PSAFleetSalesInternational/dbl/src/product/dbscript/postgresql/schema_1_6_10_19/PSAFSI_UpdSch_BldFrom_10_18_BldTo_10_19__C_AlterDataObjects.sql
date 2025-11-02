/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/


CREATE VIEW v_protocol_creation_descriptor_for_grid
 AS
select 
  pod.protocol_operation_descriptor_id as protocol_operation_descriptor_id,
  pod.protocol_mass_operation_id as protocol_mass_operation_id,
  pod.operation_type as operation_type, 
  pod.data_consistency_state as data_consistency_state, 
  pod.customer_id as customer_id,
  case when c.customer_id is not null then c.customer_national_ident else pod.customer_national_ident end as customer_national_ident,  
  case when c.customer_id is not null then c.customer_legal_name else pod.customer_name end as customer_name,
  pod.protocol_valid_since as protocol_valid_since,
  pod.protocol_valid_until as protocol_valid_until,
  pod.protocol_state as protocol_state,
  case when pod.kam_district_id is not null or pod.sales_area_id is not null then resolveProtocolOwnerAreaName(pod.kam_district_id, pod.sales_area_id)
       else pod.owner_area_name end as protocol_owner_area_name,
  (select string_agg(podpc.promo_code, ', ' order by podpc.promo_code)
   from dpr_protocol_operation_descriptor_promo_code podpc       
   where podpc.protocol_operation_descriptor_id = pod.protocol_operation_descriptor_id) as promo_codes,	   
  pod.protocol_dealer_access_type as protocol_dealer_access_type, 
  (select string_agg(podd.dealer_number, ', ' order by podd.dealer_number)
   from dpr_protocol_operation_descriptor_dealer podd       
   where podd.protocol_operation_descriptor_id = pod.protocol_operation_descriptor_id) as dealer_numbers,
  (select string_agg(podl.customer_national_ident, ', ' order by podl.customer_national_ident)
   from dpr_protocol_operation_descriptor_leaser podl       
   where podl.protocol_operation_descriptor_id = pod.protocol_operation_descriptor_id) as leasers,
  case when exists (select 1 from dpr_protocol_operation_descriptor_message podm where podm.protocol_operation_descriptor_id = pod.protocol_operation_descriptor_id) then true else false end is_message 

from dpr_protocol_operation_descriptor pod
     left outer join dcu_customer c on (c.customer_id = pod.customer_id)
where pod.operation_type = 'N'     
;

