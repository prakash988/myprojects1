/*
  This script updates system messages

  (c) 2017 Baader Computer, Simon Kohout
*/

update lsy_system_message 
set active = 0
where competition_group_type = 'S';

insert into lsy_system_message (
  system_message_id,
  system_message_code,
  active,
  competition_group_type	
)
values (
  14,
  'SYSMSG14',
  1,
  'S'
);

commit;
