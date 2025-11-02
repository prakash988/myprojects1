/*
  This script updates system messages

  (c) 2017 Baader Computer, Simon Kohout
*/

update lsy_system_message 
set active = 0
where competition_group_type = 'S';

insert into lsy_system_message  (
  system_message_id,
  system_message_code,
  active,
  competition_group_type,
  sort_order
)
values (
  15,
  'SYSMSG15',
  1,
  'S',
  '15'
);
insert into lsy_system_message  (
  system_message_id,
  system_message_code,
  active,
  competition_group_type,
  sort_order
)
values (
  16,
  'SYSMSG16',
  1,
  'S',
  '16'
);
insert into lsy_system_message  (
  system_message_id,
  system_message_code,
  active,
  competition_group_type,
  sort_order
)
values (
  17,
  'SYSMSG17',
  1,
  'S',
  '17'
);

commit;