/*
  Updates the financing type

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lsy_financing_type ALTER COLUMN financing_type_name TYPE Character varying(100);


begin transaction;

update lsy_financing_type
set financing_type_name = '9 – Financing',
    financing_type_code = '9',
    is_financing_provider_necessary = true
where financing_type_id = 1;

update lsy_financing_type
set financing_type_name = '1 – Long term renting F2ML network or local buyback',
    financing_type_code = '1',
    is_financing_provider_necessary = false
where financing_type_id = 2;

update lsy_financing_type
set financing_type_name = '0 – Outright purchase',
    financing_type_code = '0',
    is_financing_provider_necessary = false
where financing_type_id = 3;

insert into lsy_financing_type (
  financing_type_id,
  financing_type_code,
  financing_type_name,
  is_financing_provider_necessary
)
values (
  4,
  '2',
  '2 – Short term renting/Technical',
  false	
);

insert into lsy_financing_type (
  financing_type_id,
  financing_type_code,
  financing_type_name,
  is_financing_provider_necessary
)
values (
  5,
  '3',
  '3 – Long term renting F2ML brand buyback',
  false	
);

update lcu_customer_category
set customer_category_code = 'HQ WW = Global ultimate', customer_category_name = 'HQ WW = Global ultimate'
where customer_category_id = 1;

commit;


