/*
  Inserts data for the Portugal market

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lcu_customer_classification (
  customer_classification_id,
  market_id,
  customer_classification_code,
  customer_classification_name,
  customer_care_type,
  external_customer_classification_code
)
select 
  customer_classification_id + 200,
  5,
  customer_classification_code,
  customer_classification_name,
  customer_care_type,
  external_customer_classification_code
from lcu_customer_classification
where market_id = 3;


insert into lcu_customer_origin_group (
  customer_origin_group_id,
  market_id,
  customer_origin_group_code,
  customer_origin_group_name,
  is_dealer_group	
)
select 
  customer_origin_group_id + 200,
  5,
  customer_origin_group_code,
  customer_origin_group_name,
  is_dealer_group	
from lcu_customer_origin_group
where market_id = 3;

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,	
  customer_origin_name,	
  active,
  external_customer_origin_code
)
select
  customer_origin_id + 20000,
  customer_origin_group_id + 200,
  customer_origin_code,	
  customer_origin_name,	
  active,
  external_customer_origin_code
from lcu_customer_origin
where customer_origin_group_id between 301 and 399;


insert into lcu_customer_branch_group (
  customer_branch_group_id,
  market_id,
  customer_branch_group_code,
  customer_branch_group_name
)
values (
  5,
  5,
  '5',
  'PORTUGAL - customer branches'	
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,	
  external_customer_branch_code
)
select
  customer_branch_id + 2000,
  5,
  customer_branch_code,
  customer_branch_name,
  active,	
  external_customer_branch_code
from lcu_customer_branch
where customer_branch_group_id = 3;


insert into lca_vehicle_segment (
  vehicle_segment_id,
  market_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total, 
  sort_order
)
select
  vehicle_segment_id + 200,
  5,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total, 
  sort_order
from lca_vehicle_segment
where market_id = 3;


insert into lsy_kam_district (
  kam_district_id,
  market_id,
  kam_district_code,
  kam_district_name
)
values (
  5001, 
  5,
  '100',
  '100'	
);

commit;



