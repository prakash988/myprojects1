/*
  Updates France "market" 

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active,	
  external_customer_branch_code
)
select
  customer_branch_id + 3000,
  6,
  customer_branch_code,
  customer_branch_name,
  active,	
  external_customer_branch_code
from lcu_customer_branch
where customer_branch_group_id = 3;


commit;


