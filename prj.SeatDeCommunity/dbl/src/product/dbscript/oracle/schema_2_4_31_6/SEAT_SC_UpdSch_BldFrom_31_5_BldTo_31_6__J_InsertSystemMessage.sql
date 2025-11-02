/*
  This script creates new system message

  (c) 2016 Baader Computer, Roman Kunovsky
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
  12,
  'SYSMSG12',
  1,
  'S'
);

commit;
