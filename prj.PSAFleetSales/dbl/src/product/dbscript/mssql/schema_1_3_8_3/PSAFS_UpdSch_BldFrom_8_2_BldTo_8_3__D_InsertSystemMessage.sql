/*
  Inserts system message

  (c) 2023 Baader Computer, Simon Kohout

*/


begin transaction
go

update lsy_system_message
set active = 0
where system_message_code = 'DEALER_ACCESS_1_2023';


insert into lsy_system_message (
 system_message_id,
 mandant_id,
 system_message_code,
 system_message_type,
 active) 
values (
  9,
  1,
  'DEALER_ACCESS_2_2023',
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
  1009,
  2,
  'DEALER_ACCESS_2_2023',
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
  2009,
  3,
  'DEALER_ACCESS_2_2023',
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
  901,
  9,
  1
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  902,
  9,
  2
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  903,
  9,
  3
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  904,
  9,
  4
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  905,
  9,
  5
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  906,
  9,
  6
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  907,
  9,
  7
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  908,
  9,
  8
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  909,
  9,
  9
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  910,
  9,
  10
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  911,
  9,
  11
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  912,
  9,
  12
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  913,
  9,
  17
)
go



insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100901,
  1009,
  1
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100902,
  1009,
  2
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100903,
  1009,
  3
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100904,
  1009,
  4
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100905,
  1009,
  5
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100906,
  1009,
  6
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100907,
  1009,
  7
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100908,
  1009,
  8
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100909,
  1009,
  9
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100910,
  1009,
  10
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100911,
  1009,
  11
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100912,
  1009,
  12
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100913,
  1009,
  17
)
go


insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200901,
  2009,
  1
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200902,
  2009,
  2
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200903,
  2009,
  3
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200904,
  2009,
  4
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200905,
  2009,
  5
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200906,
  2009,
  6
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200907,
  2009,
  7
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200908,
  2009,
  8
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200909,
  2009,
  9
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200910,
  2009,
  10
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200911,
  2009,
  11
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200912,
  2009,
  12
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200913,
  2009,
  17
)
go


commit;
go
