/*
  Inserts the new user roles

  (c) 2021 Baader Computer, Marketa Jarkovska

*/

begin transaction;

		
insert into lsy_sales_area (
  sales_area_id,
  sales_area_code,
  sales_area_name,
  market_mandant_id,
  region_id,
  valid_until,
  sales_area_type,
  responsible_user_id
)
select sales_area_id + 10000, 
sales_area_code, 
sales_area_name, 
market_mandant_id, 
null,
null,
'F',
null
from lsy_sales_area
where sales_area_type = 'Z';

insert into lsy_sales_area_relation (
  sales_area_relation_id,
  master_sales_area_id,
  slave_sales_area_id,
  master_sales_area_type
)
select sales_area_relation_id + 10000, 
master_sales_area_id + 10000, 
slave_sales_area_id, 
'F'
from lsy_sales_area_relation
where master_sales_area_type = 'Z';

insert into dsy_user (
  user_id,
  username,
  first_name,
  last_name,
  email,
  visible,
  active,
  user_ident,
  user_code
)
values (
  40,
  'carl',
  'Karoline',
  'Carl',
  'karoline.carl@abcde.com',
  true,
  true,
  'carl',
  'carl'
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  market_id,
  mandant_id
)
values (
  400,
  40,
  33,
  2,
  1
);

insert into dsy_user_role_market_restriction(
  user_role_market_restriction_id,
  user_role_id,
  market_id
)
values (
  400,
  400,
  2
);

insert into dsy_user_role_market_mandant_restriction(
  user_role_market_mandant_restriction_id,
  user_role_market_restriction_id,
  mandant_id
)
values (
  400,
  400,
  1
);

insert into dsy_user (
  user_id,
  username,
  first_name,
  last_name,
  email,
  visible,
  active,
  user_ident,
  user_code
)
values (
  41,
  'taube',
  'Magdalene',
  'Taube',
  'magdalene.taube@abcde.com',
  true,
  true,
  'taube',
  'taube'
);

insert into dsy_user_role (
  user_role_id,
  user_id,
  user_role_def_id,
  market_id,
  mandant_id
)
values (
  410,
  41,
  34,
  2,
  1
);

insert into dsy_user_role_market_restriction(
  user_role_market_restriction_id,
  user_role_id,
  market_id
)
values (
  410,
  410,
  2
);

insert into dsy_user_role_market_mandant_restriction(
  user_role_market_mandant_restriction_id,
  user_role_market_restriction_id,
  mandant_id
)
values (
  410,
  410,
  1
);

update lsy_sales_area
set responsible_user_id = 40
where sales_area_type = 'F' and market_mandant_id = 21;

insert into dcu_customer (
 customer_id,
 market_id,
 customer_code,
 customer_legal_name,
 customer_type,
 is_leaser,
 customer_buy_phase_state,
 customer_care_type,
 customer_relation_type,
 is_public_company,
 is_psa_supplier
)
values (
  6,
  2,
  'testFSDE0000006',
  'ZM',
  'C',
  false,
  'F',
  'D',
  'N',
  false,
  false
);

insert into dcu_customer_sales_area (
 customer_sales_area_id,
 market_mandant_id,
 customer_id,
 sales_area_id
)
values (
  60,
  21,
  6,
  301
);

insert into dcu_customer (
 customer_id,
 market_id,
 customer_code,
 customer_legal_name,
 customer_type,
 is_leaser,
 customer_buy_phase_state,
 customer_care_type,
 customer_relation_type,
 is_public_company,
 is_psa_supplier
)
values (
  7,
  2,
  'testFSDE0000007',
  'F2M',
  'C',
  false,
  'F',
  'D',
  'N',
  false,
  false
);

insert into dcu_customer_sales_area (
 customer_sales_area_id,
 market_mandant_id,
 customer_id,
 sales_area_id
)
values (
  70,
  21,
  7,
  10301
);

commit;