/*
  Inserts system message

  (c) 2019 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lsy_system_message 
set active = 0
where system_message_code = 'CBA_2019';


insert into lsy_system_message (
 system_message_id,
 mandant_id,
 system_message_code,
 system_message_type,
 active) 
values (
  5,
  1,
  'CBA_2_2019',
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
  1005,
  2,
  'CBA_2_2019',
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
  2005,
  3,
  'CBA_2_2019',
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
  501,
  5,
  1
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  502,
  5,
  2
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  503,
  5,
  3
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  504,
  5,
  4
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  505,
  5,
  5
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  506,
  5,
  6
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  507,
  5,
  7
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  508,
  5,
  8
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  509,
  5,
  9
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  510,
  5,
  10
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  511,
  5,
  11
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  512,
  5,
  12
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  513,
  5,
  17
)
go



insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100501,
  1005,
  1
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100502,
  1005,
  2
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100503,
  1005,
  3
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100504,
  1005,
  4
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100505,
  1005,
  5
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100506,
  1005,
  6
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100507,
  1005,
  7
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100508,
  1005,
  8
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100509,
  1005,
  9
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100510,
  1005,
  10
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100511,
  1005,
  11
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100512,
  1005,
  12
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  100513,
  1005,
  17
)
go


insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200501,
  2005,
  1
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200502,
  2005,
  2
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200503,
  2005,
  3
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200504,
  2005,
  4
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200505,
  2005,
  5
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200506,
  2005,
  6
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200507,
  2005,
  7
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200508,
  2005,
  8
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200509,
  2005,
  9
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200510,
  2005,
  10
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200511,
  2005,
  11
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200512,
  2005,
  12
)
go

insert into lsy_system_message_user_role (
  system_message_user_role_id,
  system_message_id,
  user_role_def_id
)
values (
  200513,
  2005,
  17
)
go


commit;
go
