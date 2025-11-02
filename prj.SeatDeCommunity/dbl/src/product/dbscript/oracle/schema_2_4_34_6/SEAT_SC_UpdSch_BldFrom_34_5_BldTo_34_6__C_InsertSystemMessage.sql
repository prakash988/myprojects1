/*

  (c) 2018 Baader Computer, Simon Kohout
*/


update lsy_system_message 
set active = 0
where competition_group_type = 'S';

insert into lsy_system_message (
  system_message_id,
  system_message_code,
  active,
  competition_group_type,
  sort_order
)
values (
  20,
  'SYSMSG20',
  1,
  'S',
  20
);

update lsc_agreement set system_message_id=20 where agreement_id = 19;

commit;
