/*
Created: 15.06.2020
Modified: 16.06.2020
Model: PSA Fleet Sales International (1.0.1.1)
Database: PostgreSQL 10
*/


-- Create functions section -------------------------------------------------


CREATE OR REPLACE FUNCTION resolveDisplayName(aFirstName character varying(50), 
aLastName character varying(50))
RETURNS character varying (100)
 LANGUAGE 'plpgsql'
 VOLATILE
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


CREATE FUNCTION resolveDealerActivity(aDealerStatusCode character varying (30))
RETURNS Boolean
 LANGUAGE plpgsql
 VOLATILE
AS
$$
BEGIN
  return (aDealerStatusCode = '1');  
END
$$
;



CREATE FUNCTION resolveContactParticipants(aContactId Integer)
RETURNS Text
 LANGUAGE plpgsql
 VOLATILE
AS
$$
DECLARE
  contactParticipants Text;     
       
BEGIN
  select 
    string_agg(
     (case 
      when dp.dealer_person_id is not null then resolveDisplayName(dp.first_name, dp.last_name)
      when cp.customer_person_id is not null then resolveDisplayName(cp.first_name, cp.last_name)
      when ctp.contact_person_id is not null then resolveDisplayName(ctp.first_name, ctp.last_name)
      else null
      end), ', ') 
  into contactParticipants 
  from dco_contact_participant cop
       left outer join dsy_dealer_person dp on (dp.dealer_person_id = cop.dealer_person_id)
       left outer join dcu_customer_person cp on (cp.customer_person_id = cop.customer_person_id)
       left outer join dco_contact_person ctp on (ctp.contact_person_id = cop.contact_person_id)
  where cop.contact_id = aContactId;     

  if (not FOUND) then
    return null;
  end if;
  
  return contactParticipants;
END
$$
;


CREATE FUNCTION resolveUserSalesAreas(aUserId Integer, aMandantCode character varying (30))
RETURNS Text
 LANGUAGE plpgsql
 VOLATILE
AS
$$
DECLARE
  salesAreas Text;     
       
BEGIN
  select string_agg(sa.sales_area_name, ', ')
  into salesAreas
  from dsy_user_sales_area usa
       join lsy_sales_area sa on (sa.sales_area_id = usa.sales_area_id)
       join lsy_mandant m on (m.mandant_id = usa.mandant_id) 
  where usa.user_id = aUserId and m.mandant_code = aMandantCode and usa.responsibility_type in ('K', 'B');

  if (not FOUND) then
    return null;
  end if;
  
  return salesAreas;
END
$$
;


CREATE FUNCTION resolveContactTrafficLight(aContactState character(1), 
aContactStartDate timestamp without time zone)
RETURNS character(1)
 LANGUAGE plpgsql
 VOLATILE
AS
$$
declare
  locCurrentTimestamp timestamp without time zone;
  locContactStartDate timestamp without time zone;
  locDayCount int;
  locDayOfWeek int;

begin
  if (aContactState = 'C') then
    return 'N';
  end if;

  locCurrentTimestamp := current_timestamp;
  locCurrentTimestamp := date_trunc('day', locCurrentTimestamp);
    
  locContactStartDate := date_trunc('day', aContactStartDate);

  if (locContactStartDate < locCurrentTimestamp) then
    return 'R';
  end if;

  locDayCount := 0;
  while ((locCurrentTimestamp < locContactStartDate) and (locDayCount <= 3))  loop
    locDayOfWeek := date_part('isodow', locCurrentTimestamp);
    if (locDayOfWeek < 6) then
      locDayCount := locDayCount + 1;
    end if;

    locCurrentTimestamp := locCurrentTimestamp + interval '1 day'; 
  end loop;

  if (locDayCount <= 4) then
    return 'Y';
  else  
    return 'G';
  end if;  
end;
$$
;
  

CREATE OR REPLACE FUNCTION resolveCustomerRelationType(aCustomerId Integer)
RETURNS character(1)
 LANGUAGE plpgsql
 VOLATILE
AS
$$
declare
    locMasterCustomerId Integer;
    locExternalSlaveCustomerDocumentId Integer;
    locCustomerCount int;

begin
  
  select into locMasterCustomerId, locExternalSlaveCustomerDocumentId 
    master_customer_id, external_slave_customer_document_id
  from dcu_customer 
  where customer_id = aCustomerId;

  if (locMasterCustomerId is not null) then
    return 'S';
  end if;

  select count(customer_id) into locCustomerCount from dcu_customer where master_customer_id = aCustomerId;
  if ((locCustomerCount > 0) or (locExternalSlaveCustomerDocumentId is not null)) then
    return 'M';
  end if;
  
  return 'N';
end;
$$
;


CREATE FUNCTION resolveContractExtensionType(aFollowUpContractId Integer,
aContractState character(1),
aNewContractNotRequired Boolean)
RETURNS character(1)
 LANGUAGE plpgsql
 VOLATILE
AS
$$
DECLARE 
  contractExtensionType character(1);     

BEGIN
  if ((aContractState = 'A') or (aContractState = 'E')) then
    if (aFollowUpContractId is not null) then
      contractExtensionType = 'E';
    elsif (aNewContractNotRequired = true) then
      contractExtensionType = 'N';
    else
      contractExtensionType = 'P';
    end if;
  
  else
    contractExtensionType = null;
  end if;                         

  return contractExtensionType;
END
$$
;



CREATE FUNCTION resolveCustomerInterests(aCustomerId Integer,
aCustomerPersonId Integer)
RETURNS Text
 LANGUAGE plpgsql
 VOLATILE
AS
$$
DECLARE customerInterests Text;     

BEGIN
  select string_agg(x.customer_interest_name, ', ')
  into customerInterests
  from (
    select ci.customer_interest_name
    from dcu_customer_customer_interest cci
         join lcu_customer_interest ci on (cci.customer_interest_id = ci.customer_interest_id)
         join lcu_customer_interest_group cig on (cig.customer_interest_group_id = ci.customer_interest_group_id)
    where cci.customer_id = aCustomerId     
    union all
    select ci.customer_interest_name
    from dcu_customer_person_interest cci
         join lcu_customer_interest ci on (cci.customer_interest_id = ci.customer_interest_id)
         join lcu_customer_interest_group cig on (cig.customer_interest_group_id = ci.customer_interest_group_id) 
    where cci.customer_person_id = aCustomerPersonId     
    order by 1
  ) x;    

  return customerInterests;
END
$$
;


CREATE FUNCTION resolveQuarterMonths(aDate timestamp without time zone)
RETURNS int[]
 LANGUAGE plpgsql
 VOLATILE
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



CREATE FUNCTION resolveCarModelAttributeValues(aCarModelId Integer,
aAttributeType character(1))
RETURNS Text
 LANGUAGE plpgsql
 VOLATILE
AS
$$
DECLARE carModelAttributeValues Text;     

BEGIN
  select
    string_agg( cma.value, ', ') 
  into carModelAttributeValues    
  from lca_car_model_attribute cma
  where cma.car_model_id = aCarModelId and cma.attribute_type = aAttributeType;
         
  return carModelAttributeValues;
END
$$
;


CREATE OR REPLACE FUNCTION resolveIsCarModelAttributeIncluded(aCarModelId Integer,
aAttributeType character(1))
RETURNS Boolean
 LANGUAGE plpgsql
 VOLATILE
AS
$$
DECLARE locCount Int;     

BEGIN
  select count(*)
  into locCount
  from lca_car_model_attribute cma
  where cma.car_model_id = aCarModelId and cma.attribute_type = aAttributeType and cma.included = true;
         
  return (locCount > 0);
END
$$
;


CREATE FUNCTION resolveCarBonusApplicationFaults(aCarBonusApplicationId Integer)
RETURNS character varying(200)
 LANGUAGE plpgsql
 VOLATILE
AS
$$
DECLARE 
  carBonusApplicationFaults character varying(200);     

BEGIN
  select
    string_agg((case cbaf.application_fault_type 
      when 'S' then 'KV-Datum falsch'
      when 'L' then 'Modell (LCDV) falsch'
      when 'U' then 'Verwendungstyp unzulässig'
      when 'B' then 'Bankprodukt unzulässig'
      else cbaf.application_fault_type 
    end), ', ')
  into carBonusApplicationFaults   
  from dca_car_bonus_application_fault cbaf
  where cbaf.car_bonus_application_id = aCarBonusApplicationId;
    
  return carBonusApplicationFaults;
END
$$
;


CREATE VIEW v_dealer_for_grid
 AS
select 
  d.dealer_id as dealer_id,   
  d.mandant_id as mandant_id,  
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  resolveDealerActivity(dst.status_code) as active,
  d.city as city,
  d.zip as zip,      
  kamsa.sales_area_name as kam_sales_area_name, 
  sa.sales_area_name as sales_area_name, 
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_sales_area_kam_user_name,
  resolveDisplayName(b2bu.first_name, b2bu.last_name) as responsible_sales_area_b2b_user_name,
  dt.used_car_dealer_type_name as used_car_dealer_type_name
  
from dsy_dealer d
     join lsy_dealer_status dst on (dst.dealer_status_id = d.dealer_status_id)  
     left outer join lsy_sales_area kamsa on (kamsa.sales_area_id = coalesce(d.preferred_kam_sales_area_id, d.kam_sales_area_id))
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(d.preferred_sales_area_id, d.sales_area_id))
     left outer join dsy_user_sales_area kamusa on (kamusa.mandant_id = d.mandant_id and kamusa.sales_area_id = kamsa.sales_area_id and kamusa.responsibility_type = 'K')
     left outer join dsy_user kamu on (kamu.user_id = kamusa.user_id)   
     left outer join dsy_user_sales_area b2busa on (b2busa.mandant_id = d.mandant_id and b2busa.sales_area_id = sa.sales_area_id and b2busa.responsibility_type = 'B')
     left outer join dsy_user b2bu on (b2bu.user_id = b2busa.user_id)   
     left outer join lsy_used_car_dealer_type dt on (dt.used_car_dealer_type_id = d.used_car_dealer_type_id)
;



CREATE VIEW v_dealer_person_for_grid
 AS
select
  dp.dealer_person_id as dealer_person_id,
  dp.dealer_id as dealer_id,
  ssou.user_ident as sso_user_ident,
  j.job_name as job_name,
  s.salutation_name as salutation,
  dp.first_name as first_name,
  dp.last_name as last_name,
  dp.email as email,
  dp.phone as phone,
  dp.mobile as mobile,
  dp.active as active
   
from dsy_dealer_person dp
     left outer join lsy_job j on (j.job_id = dp.job_id)
     left outer join lsy_salutation s on (s.salutation_id = dp.salutation_id)
     left outer join esy_sso_user ssou on (ssou.sso_user_id = dp.sso_user_id)
;


CREATE VIEW v_customer_for_grid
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
  d.broker_for_dealer_id as broker_for_dealer_id, 
  case when d.is_mandant_dealer = true then false else true end as is_local_dealer,
  case when d.is_mandant_dealer = true then resolveDisplayName(kamu.first_name, kamu.last_name) else resolveDisplayName(dp.first_name, dp.last_name) end as responsible_dealer_person_name,
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_sales_area_kam_user_name,
  resolveDisplayName(b2bu.first_name, b2bu.last_name) as responsible_sales_area_b2b_user_name,
  kamsa.sales_area_name as kam_sales_area_name, 
  sa.sales_area_name as sales_area_name, 
  c.customer_type as customer_type,
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then true else false end as is_direct_customer_care,
  resolveCustomerRelationType(c.customer_id) as customer_relation_type, 
  c.vehicle_annual_demand as vehicle_annual_demand, 
  c.vehicle_annual_demand_for_mandant as vehicle_annual_demand_for_mandant,  
  (select sum(cvs.total_vehicle_count) from dcu_customer_vehicle_segment cvs where cvs.customer_id = c.customer_id) as vehicle_count,
  ct.contract_type_name as contract_type_name,
  ch.contract_state as contract_state,
  co.valid_until as contract_valid_until
  
from dcu_customer c 
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join dsy_dealer_person dp on (dp.dealer_person_id = c.responsible_dealer_person_id)
     left outer join lsy_sales_area kamsa on (kamsa.sales_area_id = coalesce(c.preferred_kam_sales_area_id, c.kam_sales_area_id))
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(d.preferred_sales_area_id, d.sales_area_id))
     left outer join dsy_user_sales_area kamusa on (kamusa.mandant_id = d.mandant_id and kamusa.sales_area_id = kamsa.sales_area_id and kamusa.responsibility_type = 'K')
     left outer join dsy_user kamu on (kamu.user_id = kamusa.user_id)   
     left outer join dsy_user_sales_area b2busa on (b2busa.mandant_id = d.mandant_id and b2busa.sales_area_id = sa.sales_area_id and b2busa.responsibility_type = 'B')
     left outer join dsy_user b2bu on (b2bu.user_id = b2busa.user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)
     left outer join dcu_customer mc on (mc.customer_id = c.master_customer_id)
     left outer join dcu_contract co on (co.contract_id = (case when mc.customer_id is not null then mc.last_contract_id else c.last_contract_id end))
     left outer join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id)
     left outer join lcu_contract_type ct on (ct.contract_type_id = ch.contract_type_id)
;


CREATE VIEW v_customer_user_for_grid
 AS
select 
  cu.customer_user_id as customer_user_id,
  u.user_id as user_id,
  cu.customer_id as customer_id,
  d.mandant_id as mandant_id,   
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,  
  s.salutation_name as salutation,
  u.first_name as first_name,
  u.last_name as last_name,
  cu.job_name as job_name,
  cu.street as street,
  cu.street_number as street_number,
  cu.city as city,
  cu.zip as zip,
  cu.business_phone as business_phone,
  cu.fax as fax,
  u.email as email,
  ur.user_role_code as user_role_code,
  resolveDisplayName(cuu.first_name, cuu.last_name) as created_by_user_name,
  cu.create_date as created_at,
  case when u.active = true and cu.first_login_date is not null then true else false end as active
  
from dcu_customer_user cu
     join dsy_user u on (u.user_id = cu.user_id)
     join dcu_customer c on (c.customer_id = cu.customer_id)
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     join lsy_salutation s on (s.salutation_id = cu.salutation_id)
     left outer join (
       select ur.user_id, urd.user_role_code, m.mandant_id
       from dsy_user_role ur
            join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
            join lsy_mandant m on (m.mandant_id = ur.mandant_id)
     ) ur on (ur.user_id = u.user_id and ur.mandant_id = d.mandant_id)
     left outer join dsy_user cuu on (cuu.user_id = cu.create_user_id)
;



CREATE VIEW v_customer_performance_for_grid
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
  d.broker_for_dealer_id as broker_for_dealer_id,
  case when d.is_mandant_dealer = true then false else true end as is_local_dealer,
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_sales_area_kam_user_name,
  kamsa.sales_area_name as kam_sales_area_name, 
  sa.sales_area_name as sales_area_name,
  c.is_new_customer as is_new_customer, 
  c.customer_type as customer_type,
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then true else false end as is_direct_customer_care,
  resolveCustomerRelationType(c.customer_id) as customer_relation_type, 
  ct.contract_type_name as contract_type_name,
  ch.contract_usage_type as contract_usage_type,
  ch.contract_state as contract_state,
  co.valid_until as contract_valid_until,
  coalesce(pyfrcba.application_count, 0) as previous_year_first_registration_date_based_applications,
  coalesce(pysccba.application_count, 0) as previous_year_sales_contract_date_based_applications,
  qcst.sales_target as current_quarter_sales_target,
  coalesce(qfrcba.application_count, 0) as current_quarter_first_registration_date_based_applications,
  coalesce(qsccba.application_count, 0) as current_quarter_sales_contract_date_based_applications,
  cast(case when coalesce(qcst.sales_target, 0) = 0 then 0.00 else coalesce(qfrcba.application_count, 0)*100.0/qcst.sales_target end as numeric(8,2)) as current_quarter_first_registration_date_based_percentage,
  cast(case when coalesce(qcst.sales_target, 0) = 0 then 0.00 else coalesce(qsccba.application_count, 0)*100.0/qcst.sales_target end as numeric(8,2)) as current_quarter_sales_contract_date_based_percentage,
  ycst.sales_target as current_year_sales_target,
  coalesce(yfrcba.application_count, 0) as current_year_first_registration_date_based_applications,
  coalesce(ysccba.application_count, 0) as current_year_sales_contract_date_based_applications,
  cast(case when coalesce(ycst.sales_target, 0) = 0 then 0.00 else coalesce(yfrcba.application_count, 0)*100.0/ycst.sales_target end as numeric(8,2)) as current_year_first_registration_date_based_percentage,
  cast(case when coalesce(ycst.sales_target, 0) = 0 then 0.00 else coalesce(ysccba.application_count, 0)*100.0/ycst.sales_target end as numeric(8,2)) as current_year_sales_contract_date_based_percentage,
  nycst.sales_target as next_year_sales_target
  
from dcu_customer c 
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join lsy_sales_area kamsa on (kamsa.sales_area_id = coalesce(c.preferred_kam_sales_area_id, c.kam_sales_area_id))
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(d.preferred_sales_area_id, d.sales_area_id))
     left outer join dsy_user_sales_area kamusa on (kamusa.mandant_id = d.mandant_id and kamusa.sales_area_id = kamsa.sales_area_id and kamusa.responsibility_type = 'K')
     left outer join dsy_user kamu on (kamu.user_id = kamusa.user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)
     left outer join dcu_customer mc on (mc.customer_id = c.master_customer_id)
     left outer join dcu_contract co on (co.contract_id = (case when mc.customer_id is not null then mc.last_contract_id else c.last_contract_id end))
     left outer join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id)
     left outer join lcu_contract_type ct on (ct.contract_type_id = ch.contract_type_id)

     left outer join (
       select cst.customer_id, sum(cst.sales_target) as sales_target
       from dcu_customer_sales_target cst
       where cst.year = date_part('year', current_date) and cst.month = any(resolveQuarterMonths(current_date))
       group by cst.customer_id
     ) qcst on (c.customer_id = qcst.customer_id)

     left outer join (
       select cba.customer_id, count(cba.car_bonus_application_id) as application_count
       from dca_car_bonus_application cba
            left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)
       where cba.deleted = false and date_part('quarter', coalesce(ec.sales_contract_date, cba.sales_contract_date)) = date_part('quarter', current_date)
       group by cba.customer_id
     ) qsccba on (c.customer_id = qsccba.customer_id)

     left outer join (
       select cba.customer_id, count(cba.car_bonus_application_id) as application_count
       from dca_car_bonus_application cba
            join eca_external_car ec on (ec.external_car_id = cba.external_car_id) 
       where cba.deleted = false and date_part('quarter', ec.registration_date) = date_part('quarter', current_date)
       group by cba.customer_id
     ) qfrcba on (c.customer_id = qfrcba.customer_id)

     left outer join (
       select cst.customer_id, sum(cst.sales_target) as sales_target
       from dcu_customer_sales_target cst
       where cst.year = date_part('year', current_date)
       group by cst.customer_id
     ) ycst on (c.customer_id = ycst.customer_id)

     left outer join (
       select cba.customer_id, count(cba.car_bonus_application_id) as application_count
       from dca_car_bonus_application cba
              left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)
       where cba.deleted = false and date_part('year', coalesce(ec.sales_contract_date, cba.sales_contract_date)) = date_part('year', current_date)
       group by cba.customer_id
     ) ysccba on (c.customer_id = ysccba.customer_id)

     left outer join (
       select cba.customer_id, count(cba.car_bonus_application_id) as application_count
       from dca_car_bonus_application cba
            join eca_external_car ec on (ec.external_car_id = cba.external_car_id) 
       where cba.deleted = false and date_part('year', ec.registration_date) = date_part('year', current_date) 
       group by cba.customer_id
     ) yfrcba on (c.customer_id = yfrcba.customer_id)

      left outer join (
       select cba.customer_id, count(cba.car_bonus_application_id) as application_count
       from dca_car_bonus_application cba
            left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)
       where cba.deleted = false and date_part('year', coalesce(ec.sales_contract_date, cba.sales_contract_date)) = date_part('year', current_date) - 1
       group by cba.customer_id
     ) pysccba on (c.customer_id = pysccba.customer_id)

     left outer join (
       select cba.customer_id, count(cba.car_bonus_application_id) as application_count
       from dca_car_bonus_application cba
            join eca_external_car ec on (ec.external_car_id = cba.external_car_id) 
       where cba.deleted = false and date_part('year', ec.registration_date) = date_part('year', current_date) - 1
       group by cba.customer_id
     ) pyfrcba on (c.customer_id = pyfrcba.customer_id)

     left outer join (
       select cst.customer_id, sum(cst.sales_target) as sales_target
       from dcu_customer_sales_target cst
       where cst.year = date_part('year', current_date) + 1
       group by cst.customer_id
     ) nycst on (c.customer_id = nycst.customer_id)
;



CREATE VIEW v_news_for_grid
 AS
select
  n.news_id as news_id,
  n.mandant_id as mandant_id,
  n.title as title,
  n.description as description,
  n.active as active,
  n.valid_since as valid_since,
  n.valid_until as valid_until,      
  n.create_user_id as created_by_user_id,
  n.change_user_id as changed_by_user_id,
  case when d.document_id is null then false else true end as is_document_attached,
  d.name as document_name
  
from dsy_news n
     left outer join dsy_news_document nd on (nd.news_id = n.news_id)
     left outer join dre_document d on (d.document_id = nd.document_id)
;



CREATE VIEW v_contact_for_grid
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
  resolveContactTrafficLight(c.contact_state, c.contact_start_date) as traffic_light,
  c.contact_type as contact_type,
  c.contact_state as contact_state,
  cc.contact_category_name as contact_category_name,
  c.contact_start_date as contact_start_date,
  c.contact_end_date as contact_end_date,
  c.responsible_user_id as responsible_user_id,     
  resolveDisplayName(cru.first_name, cru.last_name) as responsible_user_name,
  resolveDisplayName(ccu.first_name, ccu.last_name) as contact_created_by_user_name,
  c.contact_created_at as contact_created_at,
  resolveContactParticipants(c.contact_id) as contact_participants,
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
;



CREATE VIEW v_contract_for_grid
 AS
select
  c.contract_id as contract_id,       
  d.mandant_id as mandant_id, 
  cu.customer_id as customer_id, 
  d.dealer_id as dealer_id,    
  cu.business_customer_number as business_customer_number,
  cu.customer_name as customer_name,
  d.dealer_number as dealer_number,  
  d.dealer_name as dealer_name,  
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_sales_area_kam_user_name,
  resolveDisplayName(b2bu.first_name, b2bu.last_name) as responsible_sales_area_b2b_user_name,
  kamsa.sales_area_name as kam_sales_area_name,
  sa.sales_area_name as sales_area_name,
  c.valid_since as valid_since,
  c.valid_until as valid_until,      
  ct.contract_type_name as contract_type_name,
  ch.contract_usage_type as contract_usage_type, 
  ch.contract_state as contract_state,
  resolveContractExtensionType(c.follow_up_contract_id, ch.contract_state, ch.new_contract_not_required) as contract_extension_type,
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
     join lcu_contract_type ct on (ct.contract_type_id = ch.contract_type_id)
     join dsy_user csu on (csu.user_id = ch.contract_state_changed_by)
     left outer join lsy_user_role_def urd on (urd.user_role_def_id = ch.responsible_user_role_def_id)
     join dcu_customer cu on (cu.customer_id = c.customer_id)
     join dsy_dealer d on (d.dealer_id = cu.dealer_id)
     left outer join lsy_sales_area kamsa on (kamsa.sales_area_id = coalesce(cu.preferred_kam_sales_area_id, cu.kam_sales_area_id))
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(d.preferred_sales_area_id, d.sales_area_id))
     left outer join dsy_user_sales_area kamusa on (kamusa.mandant_id = d.mandant_id and kamusa.sales_area_id = kamsa.sales_area_id and kamusa.responsibility_type = 'K')
     left outer join dsy_user kamu on (kamu.user_id = kamusa.user_id)  
     left outer join dsy_user_sales_area b2busa on (b2busa.mandant_id = d.mandant_id and b2busa.sales_area_id = sa.sales_area_id and b2busa.responsibility_type = 'B')
     left outer join dsy_user b2bu on (b2bu.user_id = b2busa.user_id)  
     
where cu.master_customer_id is null     
;



CREATE VIEW v_contract_employee_certificate_for_grid
 AS
select
  cec.contract_employee_certificate_id as contract_employee_certificate_id,
  cec.contract_id as contract_id,
  co.customer_id as customer_id,
  cec.certificate_number as certificate_number,
  cec.valid_until as valid_until,
  resolveDisplayName(cec.first_name, cec.last_name) as employee_name,   
  cec.street as street,
  cec.street_number as street_number,
  cec.city as city,
  cec.zip as zip,  
  resolveDisplayName(gu.first_name, gu.last_name) as generated_by_user_name,
  cec.generated_at as generated_at,
  cec.is_used as is_used
  
from dcu_contract_employee_certificate cec
     join dcu_contract co on (co.contract_id = cec.contract_id)  
     join dsy_user gu on (gu.user_id = cec.generated_by)
;



CREATE VIEW v_car_bonus_application_for_grid
 AS
select
  cba.car_bonus_application_id as car_bonus_application_id,
  cba.mandant_id as mandant_id,
  d.dealer_id as dealer_id,
  c.customer_id as customer_id, 
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_sales_area_kam_user_name,
  resolveDisplayName(b2bu.first_name, b2bu.last_name) as responsible_sales_area_b2b_user_name,
  (select sum(cvs.total_vehicle_count) from dcu_customer_vehicle_segment cvs join lca_vehicle_segment vs on (cvs.vehicle_segment_id = vs.vehicle_segment_id) where cvs.customer_id = c.customer_id and vs.is_estimated_total = false) as total_vehicle_count,
  (select cvs.total_vehicle_count from dcu_customer_vehicle_segment cvs join lca_vehicle_segment vs on (cvs.vehicle_segment_id = vs.vehicle_segment_id) where cvs.customer_id = c.customer_id and vs.is_estimated_total = true) as estimated_total_vehicle_count,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  cba.car_bonus_application_number as application_number,   
  cba.application_state as application_state,
  resolveDisplayName(ascu.first_name, ascu.last_name) as application_state_changed_by_user_name,  
  cba.application_state_changed_at as application_state_changed_at,  
  case cba.application_state
    when 'E' then resolveCarBonusApplicationFaults(cba.car_bonus_application_id)
    else null
  end as application_faults,
  cba.is_charged_back as is_charged_back,    
  esl.performed_at as application_exported_at,
  cba.create_date as application_created_at,   
  resolveDisplayName(u.first_name, u.last_name) as application_created_by_user_name,  
  su.user_ident as application_created_by_user_ident,
  dpd.dealer_number as application_created_by_dealer_number,
  dpdsa.sales_area_name as application_created_by_sales_area_name, 
  ct.contract_type_name as contract_type_name, 
  cba.sales_contract_date as sales_contract_date,
  coalesce(ec.sales_contract_date, cba.sales_contract_date) as current_sales_contract_date,
  cba.short_vin as short_vin,
  cba.order_number as order_number,
  cm.car_model_name as car_model_name,
  cba.discount as discount,
  cba.bonus as bonus,
  cba.employee_certificate_number as employee_certificate_number,   
  cba.bank_product_number as bank_product_number, 
  (select sum(cbap.amount) from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'C') as amount,   
  (select cbap.payment_number from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_payment_id = (select max(cbap2.car_bonus_application_payment_id) from dca_car_bonus_application_payment cbap2 where cbap2.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'C' and 
        (cbap2.payment_date = (select max(cbap3.payment_date) from dca_car_bonus_application_payment cbap3 where cbap3.car_bonus_application_id = cba.car_bonus_application_id and cbap3.payment_type = 'C')))) as payment_number,
  (select max(cbap.payment_date) from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'C') as payment_date,
  case when ((select count(cbap.car_bonus_application_payment_id) from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'C') > 1) then 1 else 0 end as is_more_payments,
  ec.external_car_id as external_car_id,
  ec.order_number as external_order_number,
  ec.production_order_number as external_production_order_number,
  ec.order_date as external_order_date,
  ec.sales_contract_number as external_sales_contract_number,
  ec.sales_contract_date as external_sales_contract_date,
  ec.registration_date as external_registration_date,
  ec.vin as external_vin,
  ec.car_line_code as external_car_line_code,
  ec.car_line_name as external_car_line_name,
  ec.car_body_code as external_car_body_code,
  ec.car_design_code as external_car_design_code,
  ec.car_engine_type as external_car_engine_type,
  ec.car_gear_type as external_car_gear_type,
  ec.car_country_code as external_car_country_code,
  ec.car_customer_segment as external_car_customer_segment,
  ec.car_model_year as external_car_model_year,
  ec.car_model_year_version as external_car_model_year_version,
  ec.car_model_version as external_car_model_version,
  ec.car_external_equipment as external_car_external_equipment,
  ec.car_external_equipment_name as external_car_external_equipment_name,
  ec.car_external_colour_code as external_car_external_colour_code,
  ec.car_external_colour_name as external_car_external_colour_name,
  ec.car_internal_equipment as external_car_internal_equipment,
  ec.car_internal_equipment_name as external_car_internal_equipment_name,
  ec.car_internal_colour_code as external_car_internal_colour_code,
  ec.car_internal_colour_name as external_car_internal_colour_name,
  (ec.car_line_code || ec.car_body_code || ec.car_design_code || ec.car_engine_type || ec.car_gear_type || ec.car_country_code || ec.car_customer_segment || ec.car_model_year || ec.car_model_version) as external_car_version,
  ec.car_licence_plate as external_car_licence_plate,
  ec.customer_contract_usage_type as external_customer_contract_usage_type,
  ec.customer_care_type as external_customer_car_type,
  ec.customer_salutation_type as external_customer_salutation_type,
  resolveDisplayName(ec.customer_name_2, ec.customer_name_1) as external_customer_name,  
  ec.customer_name_1 as external_customer_name_1,
  ec.customer_name_2 as external_customer_name_2,
  ec.street_and_number as external_customer_street_and_number,
  ec.street_and_number_2 as external_customer_street_and_number_2,
  ec.city as external_customer_city,
  ec.zip as external_customer_zip,
  ec.region as external_customer_region,
  ec.country as external_customer_country,
  ec.phone as external_customer_phone,
  ec.birthday as external_customer_birthday,
  ec.dealer_number as external_dealer_number,
  ec.dealer_subsidiary_number as external_dealer_subsidiary_number,
  ec.salesman_number as external_salesman_number
   
from dca_car_bonus_application cba
     join dcu_customer c on (c.customer_id = cba.customer_id)
     join dsy_dealer d on (d.dealer_id = cba.dealer_id)
     join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     join lcu_contract_condition cc on (cc.contract_condition_id = cccm.contract_condition_id)
     join lcu_contract_type ct on (ct.contract_type_id = cc.contract_type_id)
     join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
     left outer join lsy_sales_area kamsa on (kamsa.sales_area_id = coalesce(c.preferred_kam_sales_area_id, c.kam_sales_area_id))
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(d.preferred_sales_area_id, d.sales_area_id))
     left outer join dsy_user_sales_area kamusa on (kamusa.mandant_id = d.mandant_id and kamusa.sales_area_id = kamsa.sales_area_id and kamusa.responsibility_type = 'K')
     left outer join dsy_user kamu on (kamu.user_id = kamusa.user_id)   
     left outer join dsy_user_sales_area b2busa on (b2busa.mandant_id = d.mandant_id and b2busa.sales_area_id = sa.sales_area_id and b2busa.responsibility_type = 'B')
     left outer join dsy_user b2bu on (b2bu.user_id = b2busa.user_id)   
     left outer join dsy_user u on (u.user_id = cba.create_user_id)    
     left outer join esy_sso_user su on (su.user_id = u.user_id)
     left outer join dsy_dealer_person dp on (dp.sso_user_id = su.sso_user_id)
     left outer join dsy_dealer dpd on (dpd.dealer_id = dp.dealer_id)
     left outer join lsy_sales_area dpdsa on (dpdsa.sales_area_id = coalesce(dpd.preferred_sales_area_id, dpd.sales_area_id))
     left outer join dsy_user ascu on (ascu.user_id = cba.application_state_changed_by)      
     left outer join dsy_external_system_log esl on (esl.external_system_log_id = cba.car_bonus_application_export_log_id)
     left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)  

;



CREATE VIEW v_car_bonus_application_advertising_subsidy_for_grid
 AS
select
  cba.car_bonus_application_id as car_bonus_application_id,
  cba.mandant_id as mandant_id,
  d.dealer_id as dealer_id,
  c.customer_id as customer_id, 
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  co.dealer_number_for_customer as dealer_number_for_customer, 
  cba.car_bonus_application_number as application_number,   
  cba.create_date as application_created_at,   
  resolveDisplayName(u.first_name, u.last_name) as application_created_by_user_name,  
  ct.contract_type_name as contract_type_name, 
  cba.discount as discount,
  cba.bonus as bonus,
  case 
    when coalesce((select sum(cbap.amount) from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'A'), 0) > 0 then 'P'
    else 'E'
  end as application_advertising_subsidy_state,
  (select sum(cbap.amount) from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'A') as amount,   
  (select cbap.payment_number from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_payment_id = (select max(cbap2.car_bonus_application_payment_id) from dca_car_bonus_application_payment cbap2 where cbap2.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'A' and 
        (cbap2.payment_date = (select max(cbap3.payment_date) from dca_car_bonus_application_payment cbap3 where cbap3.car_bonus_application_id = cba.car_bonus_application_id and cbap3.payment_type = 'A')))) as payment_number,
  (select max(cbap.payment_date) from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'A') as payment_date,
  case when ((select count(cbap.car_bonus_application_payment_id) from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'A') > 1) then 1 else 0 end as is_more_payments,
  ec.external_car_id as external_car_id,
  ec.sales_contract_number as external_sales_contract_number,
  ec.sales_contract_date as external_sales_contract_date,
  ec.registration_date as external_registration_date,
  ec.vin as external_vin,
  ec.car_line_code as external_car_line_code,
  ec.car_line_name as external_car_line_name,
  ec.car_body_code as external_car_body_code,
  ec.car_design_code as external_car_design_code,
  ec.car_engine_type as external_car_engine_type,
  ec.car_gear_type as external_car_gear_type,
  ec.car_country_code as external_car_country_code,
  ec.car_customer_segment as external_car_customer_segment,
  ec.car_model_year as external_car_model_year,
  ec.car_model_year_version as external_car_model_year_version,
  ec.car_model_version as external_car_model_version,
  ec.car_external_equipment as external_car_external_equipment,
  ec.car_external_equipment_name as external_car_external_equipment_name,
  ec.car_external_colour_code as external_car_external_colour_code,
  ec.car_external_colour_name as external_car_external_colour_name,
  ec.car_internal_equipment as external_car_internal_equipment,
  ec.car_internal_equipment_name as external_car_internal_equipment_name,
  ec.car_internal_colour_code as external_car_internal_colour_code,
  ec.car_internal_colour_name as external_car_internal_colour_name,
  (ec.car_line_code || ec.car_body_code || ec.car_design_code || ec.car_engine_type || ec.car_gear_type || ec.car_country_code || ec.car_customer_segment || ec.car_model_year || ec.car_model_version) as external_car_version,
  ec.car_licence_plate as external_car_licence_plate,
  resolveDisplayName(ec.customer_name_2, ec.customer_name_1) as external_customer_name
   
from dca_car_bonus_application cba
     join dcu_customer c on (c.customer_id = cba.customer_id)
     join dsy_dealer d on (d.dealer_id = cba.dealer_id)
     join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     join lcu_contract_condition cc on (cc.contract_condition_id = cccm.contract_condition_id)
     join lcu_contract_type ct on (ct.contract_type_id = cc.contract_type_id)
     join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
     join dcu_contract co on (co.contract_id = cp.contract_id)
     left outer join dsy_user u on (u.user_id = cba.create_user_id)    
     left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)  
where exists (select 1 from dca_car_bonus_application_advertising_subsidy_export ase where ase.car_bonus_application_id = cba.car_bonus_application_id)
;



CREATE VIEW v_external_car_for_grid
 AS
select
  ec.external_car_id as external_car_id,
  ec.mandant_id as mandant_id,
  cba.car_bonus_application_id as car_bonus_application_id,
  cba.car_bonus_application_number as application_number,   
  cba.application_state as application_state,
  ct.contract_type_name as contract_type_name, 
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  ec.order_number as order_number,
  ec.order_date as order_date,
  ec.production_order_number as production_order_number,
  ec.sales_contract_number as sales_contract_number,
  ec.sales_contract_date as sales_contract_date,
  ec.registration_date as registration_date,
  ec.vin as vin,
  ec.car_line_code as car_line_code,
  ec.car_line_name as car_line_name,
  ec.car_body_code as car_body_code,
  ec.car_design_code as car_design_code,
  ec.car_engine_type as car_engine_type,
  ec.car_gear_type as car_gear_type,
  ec.car_country_code as car_country_code,
  ec.car_customer_segment as car_customer_segment,
  ec.car_model_year as car_model_year,
  ec.car_model_year_version as car_model_year_version,
  ec.car_model_version as car_model_version,
  ec.car_external_equipment as car_external_equipment,
  ec.car_external_equipment_name as car_external_equipment_name,
  ec.car_external_colour_code as car_external_colour_code,
  ec.car_external_colour_name as car_external_colour_name,
  ec.car_internal_equipment as car_internal_equipment,
  ec.car_internal_equipment_name as car_internal_equipment_name,
  ec.car_internal_colour_code as car_internal_colour_code,
  ec.car_internal_colour_name as car_internal_colour_name,
  ecmv.car_fuel_code as car_fuel_code,
  ecmv.car_tax_code as car_tax_code,   
  ecmv.car_utilization_code as car_utilization_code, 
  (ec.car_line_code || ec.car_body_code || ec.car_design_code || ec.car_engine_type || ec.car_gear_type || ec.car_country_code || ec.car_customer_segment || ec.car_model_year || ec.car_model_year_version) as lcdv_code,
  ec.car_licence_plate as car_licence_plate,
  ec.customer_contract_usage_type as customer_contract_usage_type,
  ec.customer_care_type as customer_car_type,
  ec.customer_salutation_type as customer_salutation_type,
  ec.customer_name_1 as customer_name_1,
  ec.customer_name_2 as customer_name_2,
  ec.street_and_number as customer_street_and_number,
  ec.street_and_number_2 as customer_street_and_number_2,
  ec.city as customer_city,
  ec.zip as customer_zip,
  ec.region as customer_region,
  ec.country as customer_country,
  ec.phone as customer_phone,
  ec.birthday as customer_birthday,
  ec.dealer_number as dealer_number,
  ec.dealer_subsidiary_number as dealer_subsidiary_number,
  ec.salesman_number as salesman_number,
  ec.export_date as export_date
   
from eca_external_car ec  
     left outer join dca_car_bonus_application cba on (cba.external_car_id = ec.external_car_id)  
     left outer join dcu_customer c on (c.customer_id = cba.customer_id)
     left outer join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
     left outer join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     left outer join lcu_contract_condition cc on (cc.contract_condition_id = cccm.contract_condition_id)
     left outer join lcu_contract_type ct on (ct.contract_type_id = cc.contract_type_id)
     left outer join eca_external_car_model_version ecmv on (ecmv.mandant_id = ec.mandant_id and ecmv.lcdv_code = (ec.car_line_code || ec.car_body_code || ec.car_design_code || ec.car_engine_type || ec.car_gear_type || ec.car_country_code || ec.car_customer_segment || ec.car_model_year || ec.car_model_year_version))
;



CREATE VIEW v_external_system_log_for_grid
 AS
select 
  esl.external_system_log_id as external_system_log_id,
  esl.external_system_id as external_system_id,
  esl.operation_type as operation_type,
  resolveDisplayName(u.first_name, u.last_name) as performed_by_user_name,
  esl.performed_at as performed_at,
  esl.data_export_type as data_export_type,
  esl.processed_record_count as processed_record_count,
  esl.document_id as document_id
  
from dsy_external_system_log esl
     join dsy_user u on (u.user_id = esl.performed_by)
;



CREATE VIEW v_user_for_grid
 AS
select 
  u.user_id as user_id,
  u.login_name as login_name,
  u.first_name as first_name,
  u.last_name as last_name,
  u.email as email,
  u.active as active,
  u.visible as visible,
  pur.user_role_code as peugeot_user_role_code,
  resolveUserSalesAreas(u.user_id, 'P') as peugeot_sales_areas,
  pssou.user_ident as peugeot_external_user_ident,
  pssou.rrdi_number as peugeot_rrdi_number,
  pssou.dealer_number as peugeot_dealer_number,
  pssou.dealer_name as peugeot_dealer_name,
  cur.user_role_code as citroen_user_role_code,
  resolveUserSalesAreas(u.user_id, 'C') as citroen_sales_areas,
  cssou.user_ident as citroen_external_user_ident,
  cssou.rrdi_number as citroen_rrdi_number,
  cssou.dealer_number as citroen_dealer_number,
  cssou.dealer_name as citroen_dealer_name,
  dur.user_role_code as ds_user_role_code,
  resolveUserSalesAreas(u.user_id, 'D') as ds_sales_areas,
  dssou.user_ident as ds_external_user_ident,
  dssou.rrdi_number as ds_rrdi_number,
  dssou.dealer_number as ds_dealer_number,
  dssou.dealer_name as ds_dealer_name
  
from dsy_user u
     left outer join (
       select ur.user_id, urd.user_role_code, m.mandant_code
       from dsy_user_role ur
            join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
            join lsy_mandant m on (m.mandant_id = ur.mandant_id)
     ) pur on (pur.user_id = u.user_id and pur.mandant_code = 'P')
     left outer join (
       select ssou.user_id, m.mandant_code, ssou.user_ident, ssou.rrdi_number, d.dealer_number, d.dealer_name
       from esy_sso_user ssou
            join lsy_mandant m on (m.mandant_id = ssou.mandant_id)
            left outer join dsy_dealer d on (d.mandant_id = m.mandant_id and d.rrdi_number = ssou.rrdi_number)
     ) pssou on (pssou.user_id = u.user_id and pssou.mandant_code = 'P')
     left outer join (
       select ur.user_id, urd.user_role_code, m.mandant_code
       from dsy_user_role ur
            join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
            join lsy_mandant m on (m.mandant_id = ur.mandant_id)
     ) cur on (cur.user_id = u.user_id and cur.mandant_code = 'C') 
     left outer join (
       select ssou.user_id, m.mandant_code, ssou.user_ident, ssou.rrdi_number, d.dealer_number, d.dealer_name
       from esy_sso_user ssou
            join lsy_mandant m on (m.mandant_id = ssou.mandant_id)
            left outer join dsy_dealer d on (d.mandant_id = m.mandant_id and d.rrdi_number = ssou.rrdi_number)
     ) cssou on (cssou.user_id = u.user_id and cssou.mandant_code = 'C')
     left outer join (
       select ur.user_id, urd.user_role_code, m.mandant_code
       from dsy_user_role ur
            join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
            join lsy_mandant m on (m.mandant_id = ur.mandant_id)
     ) dur on (dur.user_id = u.user_id and dur.mandant_code = 'D') 
      left outer join (
       select ssou.user_id, m.mandant_code, ssou.user_ident, ssou.rrdi_number, d.dealer_number, d.dealer_name
       from esy_sso_user ssou
            join lsy_mandant m on (m.mandant_id = ssou.mandant_id)
            left outer join dsy_dealer d on (d.mandant_id = m.mandant_id and d.rrdi_number = ssou.rrdi_number)
     ) dssou on (dssou.user_id = u.user_id and dssou.mandant_code = 'D')
     
;



CREATE VIEW v_customer_selection_for_grid
 AS
select
  cs.customer_selection_id as customer_selection_id,
  cs.mandant_id as mandant_id,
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



CREATE VIEW v_customer_selection_member_for_grid
 AS
select
  csm.customer_selection_member_id as customer_selection_member_id, 
  csm.customer_selection_id as customer_selection_id,
  csm.customer_id as customer_id, 
  csm.customer_person_id as customer_person_id,
  d.dealer_number as dealer_number, 
  d.dealer_name as dealer_name,
  c.business_customer_number as business_customer_number, 
  c.customer_name as customer_name,    
  resolveDisplayName(cp.first_name, cp.last_name) as customer_person_name,
  case when csm.is_preferred_customer_person_address = true then cp.street else c.street end as street,
  case when csm.is_preferred_customer_person_address = true then cp.street_number else c.street_number end as street_number,
  case when csm.is_preferred_customer_person_address = true then cp.city else c.city end as city,
  case when csm.is_preferred_customer_person_address = true then cp.zip else c.zip end as zip,
  case when csm.is_preferred_customer_person_address = true then coalesce(cp.business_phone, cp.mobile) else c.phone end as phone,
  case when csm.is_preferred_customer_person_address = true then cp.email else c.email end as email,
  cb.customer_branch_name as customer_branch_name,
  case when csm.is_preferred_customer_person_interest = true then resolveCustomerInterests(null, cp.customer_person_id) else resolveCustomerInterests(c.customer_id, null) end as customer_interests
   
from dcu_customer_selection_member csm
     join dcu_customer c on (c.customer_id = csm.customer_id)
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join dcu_customer_person cp on (cp.customer_person_id = csm.customer_person_id) 
     left outer join lcu_customer_branch cb on (cb.customer_branch_id = c.customer_branch_id)
;



CREATE VIEW v_customer_interest_for_grid
 AS
select
  ci.customer_interest_id as customer_interest_id,
  cig.mandant_id as mandant_id,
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



CREATE VIEW v_car_model_set_for_grid
 AS
select
  cms.car_model_set_id as car_model_set_id,
  cms.mandant_id as mandant_id,
  cms.year as year,
  cms.car_model_set_code,
  cms.car_model_set_name as car_model_set_name,
  cms.car_model_set_description as car_model_set_description, 
  cms.car_model_set_type as car_model_set_type, 
  cms.active as active, 
  case when exists (select 1 from lcu_contract_condition cc where cc.car_model_set_id = cms.car_model_set_id) then true else false end as is_used,   
  (select count(*) from lca_car_model_set_item cmsi where cmsi.car_model_set_id = cms.car_model_set_id) as car_model_count,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  cms.created_at as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  cms.changed_at as changed_at
 
 from lca_car_model_set cms   
      join dsy_user cru on (cru.user_id = cms.created_by)
      join dsy_user chu on (chu.user_id = cms.changed_by)
where cms.car_model_set_type in ('I', 'M')      
      
;




CREATE VIEW v_car_model_for_grid
 AS
select
  cm.car_model_id as car_model_id,
  cm.mandant_id as mandant_id,
  cm.year as year,
  cm.car_model_code as car_model_code,
  cm.car_model_name as car_model_name,
  cm.car_model_description as car_model_description,
  cm.car_model_type as car_model_type,
  cm.active as active,   
  case when exists (select 1 from lca_car_model_set_item cmsi where cmsi.car_model_id = cm.car_model_id) then true else false end as is_used,
  resolveCarModelAttributeValues(cm.car_model_id, 'L') as car_line_code,
  (select ecl.car_line_name from eca_external_car_line ecl where ecl.mandant_id = cm.mandant_id and ecl.car_line_code = resolveCarModelAttributeValues(cm.car_model_id, 'L')) as car_line_name,
  resolveCarModelAttributeValues(cm.car_model_id, 'B') as body_condition,
  resolveIsCarModelAttributeIncluded(cm.car_model_id, 'B') as is_body_condition_included,
  resolveCarModelAttributeValues(cm.car_model_id, 'D') as design_condition,
  resolveIsCarModelAttributeIncluded(cm.car_model_id, 'D') as is_design_condition_included,
  resolveCarModelAttributeValues(cm.car_model_id, 'E') as engine_condition,
  resolveIsCarModelAttributeIncluded(cm.car_model_id, 'E') as is_engine_condition_included,
  resolveCarModelAttributeValues(cm.car_model_id, 'G') as gear_box_condition,
  resolveIsCarModelAttributeIncluded(cm.car_model_id, 'G') as is_gear_box_condition_included,
  resolveCarModelAttributeValues(cm.car_model_id, 'O') as country_condition,
  resolveIsCarModelAttributeIncluded(cm.car_model_id, 'O') as is_country_condition_included,
  resolveCarModelAttributeValues(cm.car_model_id, 'C') as customer_segment_condition,
  resolveIsCarModelAttributeIncluded(cm.car_model_id, 'C') as is_customer_segment_condition_included,
  resolveCarModelAttributeValues(cm.car_model_id, 'M') as model_year_condition,
  resolveIsCarModelAttributeIncluded(cm.car_model_id, 'M') as is_model_year_condition_included,
  resolveCarModelAttributeValues(cm.car_model_id, 'F') as fuel_type_condition,
  resolveIsCarModelAttributeIncluded(cm.car_model_id, 'F') as is_fuel_type_condition_included,
  resolveCarModelAttributeValues(cm.car_model_id, 'U') as utilization_type_condition,
  resolveIsCarModelAttributeIncluded(cm.car_model_id, 'U') as is_utilization_type_condition_included, 
  cm.is_specific_car_model as is_specific_car_model,
  cm.lcdv_code as lcdv_code,   
  cm.state as state,
  cm.is_significant as is_significant,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
  cm.created_at as created_at,
  resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
  cm.changed_at as changed_at

from lca_car_model cm
     left outer join dsy_user cru on (cru.user_id = cm.created_by)
     left outer join dsy_user chu on (chu.user_id = cm.changed_by)     
where cm.car_model_type in ('I', 'M')     
;



CREATE VIEW v_contract_condition_for_grid
 AS
select 
  cc.contract_condition_id as contract_condition_id,
  ctg.mandant_id as mandant_id,
  ct.contract_type_name as contract_type_name,
  cms.car_model_set_id as car_model_set_id,
  cms.car_model_set_code as car_model_set_code,
  cms.car_model_set_name as car_model_set_name,
  case when current_timestamp between cc.valid_since and cc.valid_until then true else false end as active,
  cc.valid_since as valid_since,
  cc.valid_until as valid_until,
  (select count(*) from lcu_contract_condition_car_model cccm where cccm.contract_condition_id = cc.contract_condition_id and cccm.contract_period_id is null) as car_model_count,
  cc.create_date as created_at,
  resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name, 
  cc.document_id as document_id,
  d.name as document_name,
  (select count(distinct cp.contract_id) from dcu_contract_period cp where cp.contract_condition_id = cc.contract_condition_id) as contract_count,
  (select count(*) 
   from dca_car_bonus_application cba
        join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
        join dcu_contract_period cp on (cp.contract_period_id = ccmb.contract_period_id)
    where cp.contract_condition_id = cc.contract_condition_id) as car_bonus_application_count

from lcu_contract_condition cc
     join lcu_contract_type ct on (ct.contract_type_id = cc.contract_type_id)
     join lcu_contract_type_group ctg on (ctg.contract_type_group_id = ct.contract_type_group_id)
     left outer join lca_car_model_set cms on (cms.car_model_set_id = cc.car_model_set_id)
     left outer join dsy_user cru on (cru.user_id = cc.create_user_id)  
     left outer join dre_document d on (d.document_id = cc.document_id)
     
;
