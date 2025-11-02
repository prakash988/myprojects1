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
  14, 
  'CUSTOMER',
  'Kunde'
)
go

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  15, 
  'MAIN_CUSTOMER_USER',
  'Hauptbenutzer'
)
go

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name
)
values (
  16, 
  'CUSTOMER_USER',
  'Mitbenutzer'
)
go




commit;

