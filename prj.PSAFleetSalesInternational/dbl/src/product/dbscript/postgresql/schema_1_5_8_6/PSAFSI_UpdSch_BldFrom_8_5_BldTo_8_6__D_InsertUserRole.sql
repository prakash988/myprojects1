/*
  Inserts new user role

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_user_role_def
set user_role_code = 'I_MARKET_READ_ONLY', user_role_name = 'International Market Read Only'
where user_role_def_id = 26;

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,
  external_user_role_code
)
values (
  27,
  'I_MARKET_MANDANT_READ_ONLY',
  'International Market Mandant Read Only',	
  'IReadCtryBrand'	
);

commit;
