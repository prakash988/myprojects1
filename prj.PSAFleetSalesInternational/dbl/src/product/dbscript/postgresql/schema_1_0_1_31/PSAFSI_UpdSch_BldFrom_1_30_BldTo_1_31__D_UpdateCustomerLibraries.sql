/*
  Update the customer libraries

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lcu_customer_business_type
set is_leaser = false
where customer_business_type_code like '%Short Term Rental%';

insert into lcu_customer_business_type (
  customer_business_type_id,
  customer_business_type_code,
  customer_business_type_name,
  customer_care_type,
  is_international,
  is_leaser,
  external_customer_business_type_code	
) 
values (
  305,
  'Small B2B',	
  'Small B2B',	
  'D',
  false,
  false,
  'Local Account'	
);

insert into lcu_customer_business_type (
  customer_business_type_id,
  customer_business_type_code,
  customer_business_type_name,
  customer_care_type,
  is_international,
  is_leaser,
  external_customer_business_type_code	
) 
values (
  306,
  'Self-employed',	
  'Self-employed',	
  'D',
  false,
  false,
  'Local Account'	
);

commit;

