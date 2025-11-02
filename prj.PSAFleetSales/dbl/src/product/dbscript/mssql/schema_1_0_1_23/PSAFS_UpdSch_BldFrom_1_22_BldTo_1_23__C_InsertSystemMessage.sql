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
 active) 
values (
  1,
  1,
  'WELCOME_2014',
  1
)
go
 
insert into lsy_system_message (
 system_message_id,
 mandant_id,
 system_message_code,
 active) 
values (
  1001,
  2,
  'WELCOME_2014',
  1
)
go


commit
go
