/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

CREATE OR REPLACE FUNCTION resolveDisplayName(aFirstName character varying(50), 
aLastName character varying(50))
RETURNS character varying(100)
 LANGUAGE plpgsql
 IMMUTABLE
 PARALLEL SAFE
AS
$$
declare
  locName character varying(100);

begin
  if (aFirstName is null) and (aLastName is null) then
    return null;
  end if;
  
  locName := trim(both ' ' from aFirstName);
  if (locName <> '') then
    locName := locName || ' ';
  end if;
  locName := locName || trim(both ' ' from aLastName);
  locName := trim(both ' ' from locName);
  
  return locName;
end;
$$
;

ALTER FUNCTION resolveContactParticipants( Integer)
  STABLE
;


ALTER FUNCTION resolveCustomerRelationType( Integer)
  STABLE
;


ALTER FUNCTION resolveCustomerInterests( Integer,  Integer)
  STABLE
;


CREATE OR REPLACE FUNCTION resolveQuarterMonths(aDate timestamp without time zone)
RETURNS int[]
 LANGUAGE plpgsql
 STABLE
 PARALLEL SAFE
AS
$$
declare
  locMonth int;

begin
  locMonth := date_part('month', aDate);
  if (locMonth in (1,2,3)) then
    return array[1,2,3];
  elsif (locMonth in (4,5,6)) then  
    return array[4,5,6];
  elsif (locMonth in (7,8,9)) then  
    return array[7,8,9];
  else 
    return array[10,11,12];
  end if;  
end;
$$
;

ALTER FUNCTION resolveCarModelAttributeValues( Integer,  character(1))
  STABLE
;


ALTER FUNCTION resolveIsCarModelAttributeIncluded( Integer,  character(1))
  STABLE
;


CREATE OR REPLACE FUNCTION resolveDataLifecycleState(aValidSince timestamp without time zone,
aValidUntil timestamp without time zone,
aUseCreated boolean)
RETURNS Character(1)
 LANGUAGE plpgsql
 VOLATILE
AS
$$
declare 
  loc_current_timestamp TIMESTAMP(3);  
  
begin 
  loc_current_timestamp := currentTimestamp(); 
  if (aValidUntil < loc_current_timestamp) then 
    return 'I'; 
  end if; 

  if (aValidSince > loc_current_timestamp) then 
    if (aUseCreated = true) then
      return 'C';
    else
      return 'I';
    end if;     
  end if; 
 
  return 'A';
end;
$$
;

ALTER FUNCTION resolveCustomerOwnerUserName( Integer,  character(1),  Integer)
  STABLE
;


CREATE OR REPLACE FUNCTION resolveProtocolBaseConditionLifecycleState(aValidSince timestamp without time zone,
aValidUntil timestamp without time zone,
aIsPrepared boolean)
RETURNS Character(1)
 LANGUAGE plpgsql
 VOLATILE
AS
$$
begin
  if (aIsPrepared is null or aIsPrepared = false) then
      return 'C'; 
  end if;
 
  return resolveDataLifecycleState(aValidSince, aValidUntil, true);
end;
$$
;

CREATE OR REPLACE FUNCTION resolveProtocolOwnerUserName(aKamDistrictId Integer,
aSalesAreaId Integer)
RETURNS Text
 LANGUAGE plpgsql
 STABLE
AS
$$
DECLARE
  userName Text;     
       
BEGIN
  if (aSalesAreaId is not null) then

    select resolveDisplayName(u.first_name, u.last_name)
    into userName
    from lsy_sales_area sa
         join dsy_user u on (u.user_id = sa.responsible_user_id)   
    where sa.sales_area_id = aSalesAreaId;
  elsif (aKamDistrictId is not null) then

    select resolveDisplayName(kamu.first_name, kamu.last_name)      
    into userName
    from lsy_kam_district kamd
         join dsy_user kamu on (kamu.user_id = kamd.responsible_user_id)   
    where kamd.kam_district_id = aKamDistrictId;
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

CREATE OR REPLACE FUNCTION resolveProtocolOwnerUserId(aKamDistrictId Integer,
aSalesAreaId Integer)
RETURNS Integer
 LANGUAGE plpgsql
 STABLE
AS
$$
DECLARE
  userId Integer;     
       
BEGIN
  if (aSalesAreaId is not null) then

    select sa.responsible_user_id
    into userId
    from lsy_sales_area sa
    where sa.sales_area_id = aSalesAreaId;
  elsif (aKamDistrictId is not null) then

    select kamd.responsible_user_id      
    into userId
    from lsy_kam_district kamd
    where kamd.kam_district_id = aKamDistrictId;
  else 
    return null;  
  end if;

  if (not FOUND) then
    return null;
  end if;
  
  return userId;
END
$$
;

ALTER FUNCTION resolveProtocolOwnerAreaName( Integer,  Integer)
  STABLE
;


ALTER FUNCTION resolveCarModelHistoryAttributeValues( Integer,  character(1))
  STABLE
;


ALTER FUNCTION resolveIsCarModelHistoryAttributeIncluded( Integer,  character(1))
  STABLE
;


CREATE OR REPLACE FUNCTION resolveProtocolBehaviorType(aProcolCarModelSetType Character(1))
RETURNS Character(1)
 LANGUAGE plpgsql
 IMMUTABLE
 PARALLEL SAFE
AS
$$
BEGIN
  if (aProcolCarModelSetType = 'S') then
    return 'S';
  end if;
  if (aProcolCarModelSetType = 'C') then
    return 'T';
  end if;    
  
  return null;
END
$$
;



DROP VIEW v_customer_for_grid;

CREATE VIEW v_customer_for_grid
 AS
select 
  c.customer_id as customer_id,    
  c.market_id as market_id,       
  mk.market_name as market_name, 
  c.customer_code as customer_code,
  c.customer_national_ident as customer_national_ident,
  c.customer_legal_name as customer_legal_name,   
  c.duns_number as duns_number,
  c.street as street,
  c.street_number as street_number,
  c.city as city,
  c.zip as zip,     
  c.customer_care_type as customer_care_type, 
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_kam_user_name,
  kamd.kam_district_name as kam_district_name,  
  c.customer_type as customer_type,  
  c.is_leaser as is_leaser,  
  c.leaser_type as leaser_type, 
  cbt.customer_business_type_name as customer_business_type_name, 
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then true else false end as is_direct_customer_care,
  c.customer_relation_type as customer_relation_type, 
  ccpp.total_annual_demand as total_annual_demand, 
  ccpp.peugeot_annual_demand as peugeot_annual_demand,  
  ccpp.citroen_annual_demand as citroen_annual_demand,  
  ccpp.ds_annual_demand as ds_annual_demand,  
  ccpp.opel_annual_demand as opel_annual_demand,
  ccpp.car_pool_car_count as car_count,
  pcps.last_protocol_remaining_days as peugeot_protocol_remaining_days, 
  ccps.last_protocol_remaining_days as citroen_protocol_remaining_days, 
  dcps.last_protocol_remaining_days as ds_protocol_remaining_days, 
  ocps.last_protocol_remaining_days as opel_protocol_remaining_days, 
  vcps.last_protocol_remaining_days as vauxhall_protocol_remaining_days, 
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  c.create_date as created_at, 
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  c.change_date as changed_at 
  
from dcu_customer c 
     join lsy_market mk on (mk.market_id = c.market_id)
     left outer join lsy_kam_district kamd on (kamd.kam_district_id = coalesce(c.preferred_kam_district_id, c.kam_district_id))
     left outer join dsy_user kamu on (kamu.user_id = kamd.responsible_user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)
     left outer join lcu_customer_business_type cbt on (cbt.customer_business_type_id = c.customer_business_type_id)
     left outer join dcu_customer_car_pool_profile ccpp on (ccpp.customer_id = c.customer_id and ccpp.year = date_part('year', currentTimestamp()))
     left outer join lsy_market_mandant pmm on (pmm.market_id = c.market_id and pmm.mandant_id = 1)
     left outer join dcu_customer_protocol_statistics pcps on (pcps.customer_id = c.customer_id and pcps.market_mandant_id = pmm.market_mandant_id) 
     left outer join lsy_market_mandant cmm on (cmm.market_id = c.market_id and cmm.mandant_id = 2)
     left outer join dcu_customer_protocol_statistics ccps on (ccps.customer_id = c.customer_id and ccps.market_mandant_id = cmm.market_mandant_id) 
     left outer join lsy_market_mandant dmm on (dmm.market_id = c.market_id and dmm.mandant_id = 3)
     left outer join dcu_customer_protocol_statistics dcps on (dcps.customer_id = c.customer_id and dcps.market_mandant_id = dmm.market_mandant_id) 
     left outer join lsy_market_mandant omm on (omm.market_id = c.market_id and omm.mandant_id = 4)
     left outer join dcu_customer_protocol_statistics ocps on (ocps.customer_id = c.customer_id and ocps.market_mandant_id = omm.market_mandant_id) 
     left outer join lsy_market_mandant vmm on (omm.market_id = c.market_id and vmm.mandant_id = 5)
     left outer join dcu_customer_protocol_statistics vcps on (vcps.customer_id = c.customer_id and vcps.market_mandant_id = vmm.market_mandant_id) 
     left outer join dsy_user cru on (cru.user_id = c.create_user_id)
     left outer join dsy_user chu on (chu.user_id = c.change_user_id)
;


