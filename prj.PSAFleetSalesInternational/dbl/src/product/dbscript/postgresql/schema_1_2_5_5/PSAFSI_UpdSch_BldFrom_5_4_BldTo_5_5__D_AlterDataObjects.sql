/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_customer_person_for_grid
;


ALTER TABLE dcu_customer_person
  DROP COLUMN is_main
;


CREATE VIEW v_customer_person_for_grid
 AS
select
  cp.customer_person_id as  customer_person_id,
  cp.customer_id as customer_id,
  case when c.main_customer_person_id = cp.customer_person_id then true else false end as is_main,
  cp.is_driver as is_driver,
  cp.active as active,
  resolveDisplayName(scp.first_name, scp.last_name) as secretary_name,
  cp.job_name as job_name,
  s.salutation_name as salutation_name,
  cp.first_name as first_name,
  cp.last_name as last_name,
  cp.street as street,
  cp.street_number as street_number, 
  cp.city as city,
  cp.zip as zip,
  cp.business_phone as business_phone,
  cp.private_phone as private_phone,
  cp.mobile as mobile,
  cp.email as email
  
from dcu_customer_person cp
     join dcu_customer c on (c.customer_id = cp.customer_id)
     left outer join lsy_salutation s on (s.salutation_id = cp.salutation_id)
     left outer join dcu_customer_person scp on (scp.customer_person_id = cp.secretary_customer_person_id)
;


