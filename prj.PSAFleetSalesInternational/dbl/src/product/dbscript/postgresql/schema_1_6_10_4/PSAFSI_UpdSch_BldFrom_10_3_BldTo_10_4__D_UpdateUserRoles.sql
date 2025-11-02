/*
  Update the user roles

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_user_role_def
set user_role_code = 'WS_C1ST_CONSULT_SOLICITATION', external_user_role_code = 'ConsultSolicitation'
where user_role_def_id = 29;

update lsy_user_role_def
set user_role_code = 'WS_OMNI_PCM_VERSION_LIST', external_user_role_code = 'ProtocolList'
where user_role_def_id = 51;

commit;
