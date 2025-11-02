/*
  Inserts library data

  (c) 2018 Baader Computer, Roman Kunovsky
*/

begin transaction;

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  17, 
  'HEAD_OF_B2B_SMALL_FLEET',
  'Leiter Business Manager'
)
go


insert into lcu_contract_type_user_role (
  contract_type_user_role_id,
  contract_type_id,
  user_role_def_id
)
select 
  ROW_NUMBER() OVER(ORDER BY contract_type_id ASC) + 1419 AS ID,
  contract_type_id,
  17
from lcu_contract_type_user_role
where user_role_def_id = 5;



commit;

