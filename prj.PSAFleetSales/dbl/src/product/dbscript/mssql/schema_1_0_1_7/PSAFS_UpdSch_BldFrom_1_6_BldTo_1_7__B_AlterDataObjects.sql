/*
  Alter database objects

  (c) 2013 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dcu_customer_person ADD fax Varchar(20) NULL
go

EXEC sp_rename 'dcu_customer_person.phone', 'business_phone', 'COLUMN';
go

EXEC sp_rename 'dcu_customer_person.phone2', 'private_phone', 'COLUMN';
go


ALTER TABLE dsy_dealer DROP
  COLUMN sales_contract,
  COLUMN service_contract
go




CREATE FUNCTION resolveContactTrafficLight (@aContactState char(1), 
@aContactStartDate datetime2(3))
RETURNS char(1)
begin
  declare
    @locCurrentTimestamp datetime2(3),
    @locContactStartDate datetime2(3),
    @locDayCount int,
    @locDayOfWeek int;

  if (@aContactState = 'C') begin
    return 'N';
  end;

  SET @locCurrentTimestamp = current_timestamp;
  SET @locCurrentTimestamp = dateadd(dd, datediff(dd,0, @locCurrentTimestamp), 0);
  
  SET @locContactStartDate = dateadd(dd, datediff(dd,0, @aContactStartDate), 0);

  if (@locContactStartDate < @locCurrentTimestamp) begin
    return 'R';
  end;

  SET @locDayCount = 0;
  while ((@locCurrentTimestamp < @locContactStartDate) and (@locDayCount <= 3)) begin
    SET @locDayOfWeek = datepart(weekday, @locCurrentTimestamp);
    SET @locDayOfWeek = @locDayOfWeek + (@@datefirst - 1);
    if (@locDayOfWeek > 7) begin
      SET @locDayOfWeek = @locDayOfWeek - 7; 
    end;
    
    if (@locDayOfWeek < 6) begin
      SET @locDayCount = @locDayCount + 1;
    end;

    SET @locCurrentTimestamp = DATEADD(DD, 1, @locCurrentTimestamp);
  end;

  if (@locDayCount <= 2) begin
    return 'Y';
  end;

  return 'G';
end;

go


CREATE FUNCTION resolveCustomerRelationType (@aCustomerId bigint)
RETURNS char(1)
begin
  declare
    @locMasterCustomerId bigint,
    @locCustomerCount int;
    
  select @locMasterCustomerId = master_customer_id from dcu_customer where customer_id = @aCustomerId;
  if (@locMasterCustomerId is not null) begin
    return 'S';
  end;

  select @locCustomerCount = count(customer_id) from dcu_customer where master_customer_id = @aCustomerId;
  if (@locCustomerCount > 0) begin
    return 'M';
  end;
  
  return 'N';
end;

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
  coalesce(d.zip, cu.zip) as contact_target_zip,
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
     join dsy_user ccu on (ccu.user_id = c.contact_created_by)    
     join dsy_user cru on (cru.user_id = c.responsible_user_id)
     join dco_contact_category cc on (cc.contact_category_id = c.contact_category_id) 
go


DROP VIEW v_customer_for_grid
go

CREATE VIEW v_customer_for_grid
 AS
  select 
  c.customer_id as customer_id, 
  d.dealer_id as dealer_id,   
  d.mandant_id as mandant_id,
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  c.city as city,
  c.zip as zip,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  dbo.resolveDisplayName(dp.first_name, dp.last_name) as responsible_dealer_person_name,
  dbo.resolveDisplayName(u.first_name, u.last_name) as responsible_sales_area_user_name,
  c.customer_type as customer_type,
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then 1 else 0 end as is_direct_customer_care,
  dbo.resolveCustomerRelationType(c.customer_id) as customer_relation_type, 
  null as contract_type,
  CONVERT(Datetime2, null, 20) as contract_valid_until
  
from dcu_customer c 
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join dsy_dealer_person dp on (dp.dealer_person_id = c.responsible_dealer_person_id)
     left outer join dsy_user_sales_area usa on (usa.mandant_id = d.mandant_id and usa.sales_area_id = coalesce(c.preferred_sales_area_id, d.sales_area_id) and usa.responsible = 1)
     left outer join dsy_user u on (u.user_id = usa.user_id)
     
go


DROP VIEW v_dealer_for_grid
go

CREATE VIEW v_dealer_for_grid
 AS
  select 
  d.dealer_id as dealer_id,   
  d.mandant_id as mandant_id,  
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  dbo.resolveDealerActivity(dst.status_code) as active,
  d.city as city,
  d.zip as zip,
  sa.sales_area_name as sales_area_name,
  dbo.resolveDisplayName(u.first_name, u.last_name) as responsible_sales_area_user_name,
  dt.used_car_dealer_type_name as used_car_dealer_type_name
  
  
from dsy_dealer d
     join lsy_dealer_status dst on (dst.dealer_status_id = d.dealer_status_id)
     join lsy_sales_area sa on (sa.sales_area_id = d.sales_area_id) 
     left outer join dsy_user_sales_area usa on (usa.mandant_id = d.mandant_id and usa.sales_area_id = d.sales_area_id and usa.responsible = 1)
     left outer join dsy_user u on (u.user_id = usa.user_id)
     left outer join lsy_used_car_dealer_type dt on (dt.used_car_dealer_type_id = d.used_car_dealer_type_id)
     
go