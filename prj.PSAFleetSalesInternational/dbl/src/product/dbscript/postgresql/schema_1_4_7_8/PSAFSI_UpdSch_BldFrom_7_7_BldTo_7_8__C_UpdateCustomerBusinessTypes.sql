/*
  Updates the customer business types (PSAFSI-2175)

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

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
  207,
  'International Key Account',
  'International Key Account',
  'K',
  false,
  false,
  'International Key Account'
);

insert into lfa_financial_approval_customer_category_relation (
  financial_approval_customer_category_relation_id,
  financial_approval_customer_category_id,
  customer_business_type_id	
)
values (
  41,
  4,
  207	
);


commit;


