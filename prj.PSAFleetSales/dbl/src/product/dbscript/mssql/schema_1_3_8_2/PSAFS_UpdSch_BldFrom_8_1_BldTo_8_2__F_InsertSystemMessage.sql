/*
  Inserts system message

  (c) 2023 Baader Computer, Roman Kunovsky

*/


begin transaction
go

update lsy_system_message
set active = 0
where system_message_code = 'DIALOG_1_2019';


insert into lsy_system_message (
 system_message_id,
 mandant_id,
 system_message_code,
 system_message_type,
 active) 
values (
  8,
  1,
  'DEALER_ACCESS_1_2023',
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
  1008,
  2,
  'DEALER_ACCESS_1_2023',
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
  2008,
  3,
  'DEALER_ACCESS_1_2023',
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
  801,
  8,
  1
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  802,
  8,
  2
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  803,
  8,
  3
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  804,
  8,
  4
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  805,
  8,
  5
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  806,
  8,
  6
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  807,
  8,
  7
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  808,
  8,
  8
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  809,
  8,
  9
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  810,
  8,
  10
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  811,
  8,
  11
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  812,
  8,
  12
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  813,
  8,
  17
)
go



insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100801,
  1008,
  1
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100802,
  1008,
  2
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100803,
  1008,
  3
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100804,
  1008,
  4
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100805,
  1008,
  5
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100806,
  1008,
  6
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100807,
  1008,
  7
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100808,
  1008,
  8
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100809,
  1008,
  9
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100810,
  1008,
  10
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100811,
  1008,
  11
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100812,
  1008,
  12
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100813,
  1008,
  17
)
go


insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200801,
  2008,
  1
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200802,
  2008,
  2
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200803,
  2008,
  3
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200804,
  2008,
  4
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200805,
  2008,
  5
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200806,
  2008,
  6
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200807,
  2008,
  7
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200808,
  2008,
  8
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200809,
  2008,
  9
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200810,
  2008,
  10
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200811,
  2008,
  11
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200812,
  2008,
  12
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200813,
  2008,
  17
)
go


commit;
go
