/*
  Inserts new user roles 

  (c) 2020 Baader Computer, Vojtech Foret

*/ 

begin transaction;

insert into lsy_user_role_def (user_role_def_id,
                               user_role_code,
                               user_role_name,
                               external_user_role_code)
values (2,
        'SUPERVISOR_READONLY',
        'Supervisor Readonly',
        'ReadAll');

insert into lsy_user_role_def (user_role_def_id,
                               user_role_code,
                               user_role_name,
                               external_user_role_code)
values (27,
        'WEBSERVICE',
        'Webservice',
        'WS');

commit;

