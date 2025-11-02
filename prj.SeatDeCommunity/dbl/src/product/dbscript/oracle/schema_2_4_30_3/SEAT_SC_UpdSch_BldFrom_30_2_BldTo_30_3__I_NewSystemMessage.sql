/*
  Inserts a new system message

  (c) 2015 Baader Computer, Jiri Pergl
*/

update lsy_system_message 
set active=0
where competition_group_type = 'S';

insert into lsy_system_message (
  system_message_id,
  system_message_code,
  active,
  competition_group_type	
)
values (
  10,
  'SYSMSG10',
  1,
  'S'
);

update lsc_agreement
set system_message_id = 10
where agreement_id = 14;

commit;