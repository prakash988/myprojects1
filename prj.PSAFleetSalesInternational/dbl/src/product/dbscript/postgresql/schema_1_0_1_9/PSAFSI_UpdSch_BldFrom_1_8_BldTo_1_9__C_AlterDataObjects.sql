/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/


DROP VIEW v_protocol_for_grid;
DROP VIEW v_contract_for_grid;


DROP FUNCTION resolveProtocolExtensionType(Integer,  character(1),  Boolean);
DROP FUNCTION resolveCustomerOwnerUserName(Integer,  character(1),  Integer);



CREATE FUNCTION resolveCustomerOwnerUserName(aCustomerId Integer,
aCustomerCareType character(1),
aMarketMandantId Integer)
RETURNS Text
 LANGUAGE plpgsql
 VOLATILE
AS
$$
DECLARE
  userName Text;     
       
BEGIN
  if (aCustomerCareType = 'D') then

    select string_agg(resolveDisplayName(u.first_name, u.last_name), ', ' order by csa.market_mandant_id)
    into userName
    from dcu_customer_sales_area csa
         join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))
         join dsy_user_sales_area usa on (usa.sales_area_id = sa.sales_area_id) 
         join dsy_user u on (u.user_id = usa.user_id)   
    where csa.customer_id = aCustomerId and (aMarketMandantId is null or csa.market_mandant_id = aMarketMandantId);
  elsif (aCustomerCareType = 'K') then

    select resolveDisplayName(kamu.first_name, kamu.last_name)      
    into userName
    from dcu_customer c        
         join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(c.preferred_kam_district_id, c.kam_district_id))
         join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
         join dsy_user kamu on (kamu.user_id = kamud.user_id)   
    where c.customer_id = aCustomerId;
  else 
    return null;  
  end if;

  if (not FOUND) then
    return null;
  end if;
  
  return userName;
END
$$
;


CREATE FUNCTION resolveProtocolProlongationType(aFollowUpProtocolId Integer,
aProtocolState character(1),
aNewProtocolNotRequired Boolean)
RETURNS character(1)
 LANGUAGE plpgsql
 VOLATILE
AS
$$
DECLARE 
  protocolProlongationType character(1);     

BEGIN
  if ((aProtocolState = 'A') or (aProtocolState = 'E')) then
    if (aFollowUpProtocolId is not null) then
      protocolProlongationType = 'E';
    elsif (aNewProtocolNotRequired = true) then
      protocolProlongationType = 'N';
    else
      protocolProlongationType = 'P';
    end if;
  
  else
    protocolProlongationType = null;
  end if;                         

  return protocolProlongationType;
END
$$
;


CREATE VIEW v_contract_for_grid
 AS
select
  c.contract_id as contract_id,       
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id, 
  cu.customer_id as customer_id, 
  cu.business_customer_number as business_customer_number,
  cu.customer_name as customer_name,     
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_kam_user_name,
  (select string_agg(resolveDisplayName(zmu.first_name, zmu.last_name), ', ' order by csa.market_mandant_id) 
   from dcu_customer_sales_area csa 
        left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))
        left outer join dsy_user_sales_area zmusa on (zmusa.sales_area_id = sa.sales_area_id)
        left outer join dsy_user zmu on (zmu.user_id = zmusa.user_id)   
   where csa.customer_id = c.customer_id) as responsible_zone_manager_user_name,
  kamd.kam_district_name as kam_district_name,  
  (select string_agg(sa.sales_area_name, ', ' order by csa.market_mandant_id) 
   from dcu_customer_sales_area csa 
        left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(csa.preferred_sales_area_id, csa.sales_area_id))  
   where csa.customer_id = c.customer_id) as sales_area_names, 
  c.valid_since as valid_since,
  c.valid_until as valid_until,      
  pt.protocol_type_name as contract_type_name,
  ch.contract_usage_type as contract_usage_type, 
  ch.contract_state as contract_state,
  resolveProtocolProlongationType(c.follow_up_contract_id, ch.contract_state, ch.new_contract_not_required) as contract_extension_type,
  resolveDisplayName(csu.first_name, csu.last_name) as contract_state_changed_by_user_name,
  ch.contract_state_changed_at as contract_state_changed_at,
  urd.user_role_code as responsible_user_role_code,
  (select sum(ccmb.car_count) from dcu_contract_car_model_bonus ccmb where ccmb.contract_period_id = 
    (select max(cp.contract_period_id) from dcu_contract_period cp where (cp.contract_id = c.contract_id) and
    ((cp.valid_since <= CURRENT_TIMESTAMP and cp.valid_until <= CURRENT_TIMESTAMP) or 
     (not (cp.valid_since <= CURRENT_TIMESTAMP and cp.valid_until <= CURRENT_TIMESTAMP) and (cp.valid_until = (select max(cpm.valid_until) from dcu_contract_period cpm where cpm.contract_id = c.contract_id )) )))
  )  as car_count   
  
from dcu_contract c
     join dcu_contract_history ch on (ch.contract_history_id = c.last_contract_history_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = ch.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)	
	 join dsy_user csu on (csu.user_id = ch.contract_state_changed_by)
     left outer join lsy_user_role_def urd on (urd.user_role_def_id = ch.responsible_user_role_def_id)
     join dcu_customer cu on (cu.customer_id = c.customer_id)
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(cu.preferred_kam_district_id, cu.kam_district_id))
     left outer join dsy_user_kam_district kamud on (kamud.kam_district_id = kamd.kam_district_id)
     left outer join dsy_user kamu on (kamu.user_id = kamud.user_id)  

;



CREATE VIEW v_protocol_for_grid
 AS
select
  p.protocol_id as protocol_id,       
  mm.market_id as market_id, 
  mm.mandant_id as mandant_id,  
  mm.market_mandant_id as market_mandant_id,
  mk.market_name as market_name,
  md.mandant_code as mandant_code,
  c.customer_id as customer_id, 
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,  
  null as parent_customer_id,
  null as parent_customer_name,  
  p.protocol_code as protocol_code,  
  pt.protocol_type_name as protocol_type_name,
  pt.protocol_level as protocol_level,
  pt.protocol_sales_type as protocol_sales_type,   
  (select string_agg(pc.promo_code, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_codes,
  (select string_agg(pc.promo_code_name, ', ' order by pc.promo_code)
   from dpr_protocol_promo_code ppc       
        join dpr_promo_code pc on (pc.promo_code_id = ppc.promo_code_id) 
   where ppc.protocol_id = p.protocol_id) as promo_code_names,   
  resolveCustomerOwnerUserName(c.customer_id, c.customer_care_type, mm.market_mandant_id) as owner_user_name,
  p.valid_since as valid_since,
  p.valid_until as valid_until,      
  p.protocol_state as protocol_state,
  resolveDisplayName(psu.first_name, psu.last_name) as protocol_state_changed_by_user_name,
  p.protocol_state_changed_at as protocol_state_changed_at,   
  p.responsible_user_group as responsible_user_group, 
  resolveProtocolProlongationType(p.follow_up_protocol_id, p.protocol_state, p.new_protocol_not_required) as protocol_prolongation_type,
  0 as current_car_count,
  0 as target_car_count,
  p.comment as comment,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  p.created_at as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  p.changed_at as changed_at 
  
from dpr_protocol p
     join dcu_customer c on (c.customer_id = p.customer_id)   
     join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = p.protocol_base_condition_id)
     join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
     join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)  
     join lsy_market mk on (mk.market_id = mm.market_id)
     join lsy_mandant md on (md.mandant_id = mm.mandant_id)  
     join dsy_user psu on (psu.user_id = p.protocol_state_changed_by)
     join dsy_user cru on (cru.user_id = p.created_by)
     join dsy_user chu on (chu.user_id = p.changed_by)

;

