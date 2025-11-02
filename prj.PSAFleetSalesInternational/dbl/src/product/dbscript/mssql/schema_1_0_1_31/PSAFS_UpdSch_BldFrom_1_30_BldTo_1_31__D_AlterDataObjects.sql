/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dcu_customer_selection_member ADD is_preferred_customer_person_address Bit NOT NULL
go

ALTER TABLE dcu_customer_selection_member ADD is_preferred_customer_person_interest Bit NOT NULL
go


CREATE FUNCTION resolveCustomerInterests (@aCustomerId bigint,
@aCustomerPersonId bigint)
RETURNS NVarChar(max)
BEGIN
  DECLARE @customerInterests NVarChar(max);     
  DECLARE @customerInterestName NVarChar(100);     
  
  DECLARE customerInterestsCursor CURSOR FOR   
    select ci.customer_interest_name
    from dcu_customer_customer_interest cci
         join lcu_customer_interest ci on (cci.customer_interest_id = ci.customer_interest_id)
         join lcu_customer_interest_group cig on (cig.customer_interest_group_id = ci.customer_interest_group_id)
    where cci.customer_id = @aCustomerId     
    union all
    select ci.customer_interest_name
    from dcu_customer_person_interest cci
         join lcu_customer_interest ci on (cci.customer_interest_id = ci.customer_interest_id)
         join lcu_customer_interest_group cig on (cig.customer_interest_group_id = ci.customer_interest_group_id) 
    where cci.customer_person_id = @aCustomerPersonId     
    order by 1;     
  
  SET @customerInterests = ''

  OPEN customerInterestsCursor;
  FETCH NEXT FROM customerInterestsCursor INTO @customerInterestName;

  WHILE @@FETCH_STATUS = 0
  BEGIN
    if (@customerInterests <> '') begin
      SET @customerInterests = @customerInterests + ', ';
    end
    SET @customerInterests = @customerInterests + @customerInterestName; 

    FETCH NEXT FROM customerInterestsCursor INTO @customerInterestName;
  END

  CLOSE customerInterestsCursor;
  DEALLOCATE customerInterestsCursor; 

  return @customerInterests;
END
go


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
  dbo.resolveDisplayName(cp.first_name, cp.last_name) as customer_person_name,
  case when csm.is_preferred_customer_person_address = 1 then cp.street else c.street end as street,
  case when csm.is_preferred_customer_person_address = 1 then cp.street_number else c.street_number end as street_number,
  case when csm.is_preferred_customer_person_address = 1 then cp.city else c.city end as city,
  case when csm.is_preferred_customer_person_address = 1 then cp.zip else c.zip end as zip,
  case when csm.is_preferred_customer_person_address = 1 then coalesce(cp.business_phone, cp.mobile) else c.phone end as phone,
  case when csm.is_preferred_customer_person_address = 1 then cp.email else c.email end as email,
  cb.customer_branch_name as customer_branch_name,
  case when csm.is_preferred_customer_person_interest = 1 then dbo.resolveCustomerInterests(null, cp.customer_person_id) else dbo.resolveCustomerInterests(c.customer_id, null) end as customer_interests
   
from dcu_customer_selection_member csm
     join dcu_customer c on (c.customer_id = csm.customer_id)
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join dcu_customer_person cp on (cp.customer_person_id = csm.customer_person_id) 
     left outer join lcu_customer_branch cb on (cb.customer_branch_id = c.customer_branch_id)
go