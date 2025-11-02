/*
  Alter database objects

  (c) 2013 Baader Computer, Roman Kunovsky

*/


CREATE FUNCTION resolveDisplayName (@aFirstName NVarChar(50), 
@aLastName NVarChar(50))
RETURNS NVarChar (100)
begin
  declare @locName NVarChar(100);

  if (@aFirstName is null) and (@aLastName is null) begin
    return null;
  end;
  
  SET @locName = rtrim(ltrim(@aFirstName));
  
  if (@locName <> '') begin
    SET @locName = @locName + ' ';
  end;
  SET @locName = @locName + rtrim(ltrim(@aLastName));
  SET @locName = rtrim(ltrim(@locName));
  
  return @locName;
end;

go


CREATE FUNCTION resolveIsBusinessCustomerDealer (@aDealerId Int)
RETURNS Bit
BEGIN
  declare @locSalesmanCount Int;

  select @locSalesmanCount = count(*)
  from dsy_business_salesman bs
       join dsy_dealer_person dp on (bs.business_salesman_id = dp.dealer_person_id)
  where dp.dealer_id = @aDealerId;
  
  if (@locSalesmanCount > 1) begin
    SET @locSalesmanCount = 1;
  end;
  
  return @locSalesmanCount;
END
go



ALTER VIEW v_dealer_for_grid
 AS
  select 
  d.dealer_id as dealer_id,   
  d.mandant_id as mandant_id,  
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  dbo.resolveDealerActivity(dst.status_code) as active,
  d.sales_contract as sales_contract,
  d.service_contract as service_contract,
  d.city as city,
  d.zip as zip,
  sa.sales_area_name as sales_area_name,
  dbo.resolveDisplayName(u.first_name, u.last_name) as responsible_user_name,
  dt.used_car_dealer_type_name as used_car_dealer_type_name,
  dbo.resolveIsBusinessCustomerDealer(d.dealer_id) as is_business_customer_dealer
  
from dsy_dealer d
     join lsy_dealer_status dst on (dst.dealer_status_id = d.dealer_status_id)
     join lsy_sales_area sa on (sa.sales_area_id = d.sales_area_id) 
     left outer join dsy_user_sales_area usa on (usa.mandant_id = d.mandant_id and usa.sales_area_id = d.sales_area_id and usa.responsible = 1)
     left outer join dsy_user u on (u.user_id = usa.user_id)
     left outer join lsy_used_car_dealer_type dt on (dt.used_car_dealer_type_id = d.used_car_dealer_type_id)
     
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
  dbo.resolveDisplayName(u.first_name, u.last_name) as responsible_user_name
  
from dcu_customer c 
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join dsy_dealer_person dp on (dp.dealer_person_id = c.responsible_dealer_person_id)
     left outer join dsy_user_sales_area usa on (usa.mandant_id = d.mandant_id and usa.sales_area_id = coalesce(c.preferred_sales_area_id, d.sales_area_id) and usa.responsible = 1)
     left outer join dsy_user u on (u.user_id = usa.user_id)
     
go