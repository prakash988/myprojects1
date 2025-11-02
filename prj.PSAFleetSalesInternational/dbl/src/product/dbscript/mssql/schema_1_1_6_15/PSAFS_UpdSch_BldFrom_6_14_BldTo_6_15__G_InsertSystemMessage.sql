/*
  Inserts system message

  (c) 2014 Baader Computer, Roman Kunovsky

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
  2003,
  3,
  'WELCOME_2018',
  'D',
  1
)
go
 
insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200301,
  2003,
  1
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200302,
  2003,
  2
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200303,
  2003,
  3
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200304,
  2003,
  4
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200305,
  2003,
  5
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200306,
  2003,
  6
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200307,
  2003,
  7
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200308,
  2003,
  8
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200309,
  2003,
  9
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200310,
  2003,
  10
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200311,
  2003,
  11
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200312,
  2003,
  12
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200313,
  2003,
  17
)
go

commit;
go
