/*
  Inserts library data

  (c) 2014 Baader Computer, Roman Kunovsky
*/

begin transaction;

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  13, 
  'DEALER',
  'Händler'
)
go

commit;

