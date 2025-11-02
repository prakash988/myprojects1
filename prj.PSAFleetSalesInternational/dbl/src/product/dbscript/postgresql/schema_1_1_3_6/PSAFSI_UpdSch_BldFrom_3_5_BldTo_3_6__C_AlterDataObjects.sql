/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/


CREATE OR REPLACE FUNCTION resolveCarModelAttributeValues(aCarModelId Integer,
aAttributeType character(1))
RETURNS Text
 LANGUAGE plpgsql
 VOLATILE
AS
$$
DECLARE carModelAttributeValues Text;     

BEGIN
  select
    string_agg( cma.value, ', ' order by cma.value) 
  into carModelAttributeValues    
  from lca_car_model_attribute cma
  where cma.car_model_id = aCarModelId and cma.attribute_type = aAttributeType;
         
  return carModelAttributeValues;
END
$$
;

CREATE OR REPLACE FUNCTION resolveCarModelHistoryAttributeValues(aCarModelHistoryId Integer,
aAttributeType character(1))
RETURNS Text
 LANGUAGE plpgsql
 VOLATILE
AS
$$
DECLARE carModelAttributeValues Text;     

BEGIN
  select
    string_agg(cma.value, ', ' order by cma.value) 
  into carModelAttributeValues    
  from lca_car_model_attribute_history cma
  where cma.car_model_history_id = aCarModelHistoryId and cma.attribute_type = aAttributeType;
         
  return carModelAttributeValues;
END
$$
;


DROP VIEW v_protocol_history_for_grid
;
CREATE VIEW v_protocol_history_for_grid
 AS
select 
  'P' || ph.protocol_history_id as protocol_history_ident,
  ph.protocol_id as protocol_id,
  'P' as protocol_change_type,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  ph.changed_at as changed_at,
  resolveDisplayName(pou.first_name, pou.last_name) as protocol_owner_user_name,
  ph.valid_since as protocol_valid_since,
  ph.valid_until as protocol_valid_until,
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code_history ppch       
        join dpr_promo_code pc on (pc.promo_code_id = ppch.promo_code_id) 
   where ppch.protocol_history_id = ph.protocol_history_id) as promo_codes,
   ph.protocol_state as protocol_state,
   ph.is_sent_to_customer as is_sent_to_customer,
   ph.is_signed as is_signed, 
   ph.minimal_retention_in_months as minimal_retention_in_months, 
   ph.maximal_mileage as maximal_mileage, 
   
   null::integer as protocol_request_id,
   null as protocol_request_code,
   null as car_model_code, 
   null as car_model_name,
   null::timestamp as protocol_car_model_valid_since,
   null::timestamp as protocol_car_model_valid_until,
   null as transform_type,
   null::integer as car_count,
   null::numeric as discount,
   
   ph.dealer_access_type as dealer_access_type,
   null::integer as dealer_id,
   null as dealer_number,
   null as dealer_name,
   null::timestamp as protocol_dealer_valid_since,
   null::timestamp as protocol_dealer_valid_until,
   
   null::integer as customer_id,
   null as customer_national_ident,
   null as customer_legal_name,
   null::timestamp as protocol_leaser_valid_since,
   null::timestamp as protocol_leaser_valid_until,
   
   false as is_deleted   
  
from dpr_protocol_history ph
     join dsy_user chu on (chu.user_id = ph.changed_by)
     left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))

union all

select 
  'C' || pcmh.protocol_car_model_history_id as protocol_history_ident,
  ph.protocol_id as protocol_id,
  'C' as protocol_change_type,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  pcmh.changed_at as changed_at,
  resolveDisplayName(pou.first_name, pou.last_name) as protocol_owner_user_name,
  ph.valid_since as protocol_valid_since,
  ph.valid_until as protocol_valid_until,
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code_history ppch       
        join dpr_promo_code pc on (pc.promo_code_id = ppch.promo_code_id) 
   where ppch.protocol_history_id = ph.protocol_history_id) as promo_codes,
   ph.protocol_state as protocol_state,
   ph.is_sent_to_customer as is_sent_to_customer,
   ph.is_signed as is_signed,   
   ph.minimal_retention_in_months as minimal_retention_in_months, 
   ph.maximal_mileage as maximal_mileage, 
   
   pr.protocol_request_id as protocol_request_id,
   pr.protocol_request_code as protocol_request_code,
   cm.car_model_code as car_model_code, 
   cm.car_model_name as car_model_name,
   pcmh.valid_since as protocol_car_model_valid_since,
   pcmh.valid_until as protocol_car_model_valid_until,
   prcm.transform_type as transform_type,
   pcmh.car_count as car_count,
   pcmh.discount as discount,
   
   ph.dealer_access_type as dealer_access_type,
   null::integer as dealer_id,
   null as dealer_number,
   null as dealer_name,
   null::timestamp as protocol_dealer_valid_since,
   null::timestamp as protocol_dealer_valid_until,
   
   null::integer as customer_id,
   null as customer_national_ident,
   null as customer_legal_name,
   null::timestamp as protocol_leaser_valid_since,
   null::timestamp as protocol_leaser_valid_until,
   
   pcmh.is_deleted as is_deleted   
  
from dpr_protocol_car_model_history pcmh
     join dpr_protocol_history ph on (ph.protocol_history_id = pcmh.protocol_history_id)
     join dsy_user chu on (chu.user_id = pcmh.changed_by)
     left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))
     left outer join dpr_protocol_request_car_model prcm on (prcm.protocol_request_car_model_id = pcmh.protocol_request_car_model_id)
     left outer join dpr_protocol_request pr on (pr.protocol_request_id = coalesce(prcm.protocol_request_id, pcmh.deleted_in_protocol_request_id))
     join dpr_protocol_base_condition_car_model pbccm on (pbccm.protocol_base_condition_car_model_id = pcmh.protocol_base_condition_car_model_id)
     join lca_car_model cm on (cm.car_model_id = pbccm.car_model_id)        
    
union all

select 
  'D' || pdah.protocol_dealer_access_history_id as protocol_history_ident,
  ph.protocol_id as protocol_id,
  'D' as protocol_change_type,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  pdah.changed_at as changed_at,
  resolveDisplayName(pou.first_name, pou.last_name) as protocol_owner_user_name,
  ph.valid_since as protocol_valid_since,
  ph.valid_until as protocol_valid_until,
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code_history ppch       
        join dpr_promo_code pc on (pc.promo_code_id = ppch.promo_code_id) 
   where ppch.protocol_history_id = ph.protocol_history_id) as promo_codes,
   ph.protocol_state as protocol_state,
   ph.is_sent_to_customer as is_sent_to_customer,
   ph.is_signed as is_signed,    
   ph.minimal_retention_in_months as minimal_retention_in_months, 
   ph.maximal_mileage as maximal_mileage, 
   
   null::integer as protocol_request_id,
   null as protocol_request_code,
   null as car_model_code, 
   null as car_model_name,
   null::timestamp as protocol_car_model_valid_since,
   null::timestamp as protocol_car_model_valid_until,
   null as transform_type,
   null::integer as car_count,
   null::numeric as discount,
   
   ph.dealer_access_type as dealer_access_type,
   d.dealer_id as dealer_id,
   d.dealer_number as dealer_number,
   d.dealer_name as dealer_name,
   coalesce(pdah.valid_since, ph.valid_since) as protocol_dealer_valid_since,
   coalesce(pdah.valid_until, ph.valid_until) as protocol_dealer_valid_until,
   
   null::integer as customer_id,
   null as customer_national_ident,
   null as customer_legal_name,
   null::timestamp as protocol_leaser_valid_since,
   null::timestamp as protocol_leaser_valid_until,
   
   pdah.is_deleted as is_deleted   
  
from dpr_protocol_dealer_access_history pdah
     join dpr_protocol_history ph on (ph.protocol_history_id = pdah.protocol_history_id)
     join dsy_user chu on (chu.user_id = pdah.changed_by)
     left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))
     join dsy_dealer d on (d.dealer_id = pdah.dealer_id)        

union all

select 
  'L' || plh.protocol_leaser_history_id as protocol_history_ident,
  ph.protocol_id as protocol_id,
  'L' as protocol_change_type,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  plh.changed_at as changed_at,
  resolveDisplayName(pou.first_name, pou.last_name) as protocol_owner_user_name,
  ph.valid_since as protocol_valid_since,
  ph.valid_until as protocol_valid_until,
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code_history ppch       
        join dpr_promo_code pc on (pc.promo_code_id = ppch.promo_code_id) 
   where ppch.protocol_history_id = ph.protocol_history_id) as promo_codes,
   ph.protocol_state as protocol_state,
   ph.is_sent_to_customer as is_sent_to_customer,
   ph.is_signed as is_signed,
   ph.minimal_retention_in_months as minimal_retention_in_months, 
   ph.maximal_mileage as maximal_mileage, 
   
   null::integer as protocol_request_id,
   null as protocol_request_code,
   null as car_model_code, 
   null as car_model_name,
   null::timestamp as protocol_car_model_valid_since,
   null::timestamp as protocol_car_model_valid_until,
   null as transform_type,
   null::integer as car_count,
   null::numeric as discount,
   
   ph.dealer_access_type as dealer_access_type,
   null::integer as dealer_id,
   null as dealer_number,
   null as dealer_name,
   null::timestamp as protocol_dealer_valid_since,
   null::timestamp as protocol_dealer_valid_until,
   
   c.customer_id as customer_id,
   c.customer_national_ident as customer_national_ident,
   c.customer_legal_name as customer_legal_name,
   coalesce(plh.valid_since, ph.valid_since) as protocol_leaser_valid_since,
   coalesce(plh.valid_until, ph.valid_until) as protocol_leaser_valid_until,
   
   plh.is_deleted as is_deleted   
  
from dpr_protocol_leaser_history plh
     join dpr_protocol_history ph on (ph.protocol_history_id = plh.protocol_history_id)
     join dsy_user chu on (chu.user_id = plh.changed_by)
     left outer join dsy_user pou on (pou.user_id = coalesce(ph.protocol_owner_user_id, resolveProtocolOwnerUserId(ph.kam_district_id, ph.sales_area_id)))
     join dcu_customer c on (c.customer_id = plh.customer_id)     



;

