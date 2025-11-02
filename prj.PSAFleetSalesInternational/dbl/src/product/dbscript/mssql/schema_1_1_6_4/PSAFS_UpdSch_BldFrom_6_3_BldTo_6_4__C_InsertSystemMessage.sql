/*
  Alter database objects

  (c) 2018 Baader Computer, Roman Kunovsky

*/


begin transaction
go

insert into lsy_system_message (
 system_message_id,
 mandant_id,
 system_message_code,
 system_message_type,
 active) 
values (
  2,
  1,
  'COOKIES_2018',
  'P',
  1
);

insert into lsy_system_message_user_role (
 system_message_user_role_id,
 system_message_id,
 user_role_def_id
)
values (
  201,
  2,
  15
);

insert into lsy_system_message_user_role (
 system_message_user_role_id,
 system_message_id,
 user_role_def_id
)
values (
  202,
  2,
  16
);



insert into lsy_system_message (
 system_message_id,
 mandant_id,
 system_message_code,
 system_message_type,
 active) 
values (
  1002,
  2,
  'COOKIES_2018',
  'P',
  1
);

insert into lsy_system_message_user_role (
 system_message_user_role_id,
 system_message_id,
 user_role_def_id
)
values (
  100201,
  1002,
  15
);

insert into lsy_system_message_user_role (
 system_message_user_role_id,
 system_message_id,
 user_role_def_id
)
values (
  100202,
  1002,
  16
);


commit
go


