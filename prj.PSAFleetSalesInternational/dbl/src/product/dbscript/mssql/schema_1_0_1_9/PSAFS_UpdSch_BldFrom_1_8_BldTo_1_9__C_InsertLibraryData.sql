/*
  Inserts library data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  11, 
  'HEAD_OF_KEY_ACCOUNT_MANAGER',
  'Head of KAM'
)
go

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  12, 
  'HEAD_OF_MANDANT_DEALERS',
  'Head of Niederlassungen'
)
go

update lsy_user_role_def
set user_role_name = 'KAM'
where user_role_def_id = 4
go

commit;

