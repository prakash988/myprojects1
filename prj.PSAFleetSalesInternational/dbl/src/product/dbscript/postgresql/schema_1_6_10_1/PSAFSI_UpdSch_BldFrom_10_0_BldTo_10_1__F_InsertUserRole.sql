/*
  Inserts OMNI WS user role

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,	
  external_user_role_code	
)
values (
  51,
  'WS_OMNI',
  'Webservice OMNI',
  'WS_OMNI'	
);

commit;