/*
  Alter database objects

  (c) 2015 Baader Computer, Roman Kunovsky

*/

ALTER VIEW v_contract_employee_certificate_for_grid
 AS
  select
  cec.contract_employee_certificate_id as contract_employee_certificate_id,
  cec.contract_id as contract_id,
  co.customer_id as customer_id,
  cec.certificate_number as certificate_number,
  cec.valid_until as valid_until,
  dbo.resolveDisplayName(cec.first_name, cec.last_name) as employee_name,   
  cec.street as street,
  cec.street_number as street_number,
  cec.city as city,
  cec.zip as zip,  
  dbo.resolveDisplayName(gu.first_name, gu.last_name) as generated_by_user_name,
  cec.generated_at as generated_at,
  cec.is_used as is_used
  
from dcu_contract_employee_certificate cec
     join dcu_contract co on (co.contract_id = cec.contract_id)
     join dsy_user gu on (gu.user_id = cec.generated_by)
go
