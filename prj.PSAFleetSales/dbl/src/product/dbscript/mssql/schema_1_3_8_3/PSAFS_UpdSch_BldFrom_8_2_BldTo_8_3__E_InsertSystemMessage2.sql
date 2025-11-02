/*
  Inserts system message

  (c) 2023 Baader Computer, Simon Kohout

*/


begin transaction
go

update lsy_system_message
set active = 0
where system_message_code = 'DEALER_ACCESS_2_2023';


insert into lsy_system_message (
 system_message_id,
 mandant_id,
 system_message_code,
 system_message_type,
 active) 
values (
  10,
  1,
  'DEALER_ACCESS_3_2023',
  'D',
  1
)
go

insert into lsy_system_message (
 system_message_id,
 mandant_id,
 system_message_code,
 system_message_type,
 active) 
values (
  1010,
  2,
  'DEALER_ACCESS_3_2023',
  'D',
  1
)
go

insert into lsy_system_message (
 system_message_id,
 mandant_id,
 system_message_code,
 system_message_type,
 active) 
values (
  2010,
  3,
  'DEALER_ACCESS_3_2023',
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
  1001,
  10,
  1
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  1002,
  10,
  2
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  1003,
  10,
  3
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  1004,
  10,
  4
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  1005,
  10,
  5
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  1006,
  10,
  6
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  1007,
  10,
  7
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  1008,
  10,
  8
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  1009,
  10,
  9
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  1010,
  10,
  10
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  1011,
  10,
  11
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  1012,
  10,
  12
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  1013,
  10,
  17
)
go



insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  101001,
  1010,
  1
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  101002,
  1010,
  2
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  101003,
  1010,
  3
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  101004,
  1010,
  4
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  101005,
  1010,
  5
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  101006,
  1010,
  6
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  101007,
  1010,
  7
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  101008,
  1010,
  8
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  101009,
  1010,
  9
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  101010,
  1010,
  10
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  101011,
  1010,
  11
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  101012,
  1010,
  12
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  101013,
  1010,
  17
)
go


insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  201001,
  2010,
  1
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  201002,
  2010,
  2
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  201003,
  2010,
  3
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  201004,
  2010,
  4
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  201005,
  2010,
  5
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  201006,
  2010,
  6
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  201007,
  2010,
  7
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  201008,
  2010,
  8
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  201009,
  2010,
  9
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  201010,
  2010,
  10
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  201011,
  2010,
  11
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  201012,
  2010,
  12
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  201013,
  2010,
  17
)
go


commit;
go
