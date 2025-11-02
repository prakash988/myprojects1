/*
  This script updates the competition "CLUB 2018"

  (c) 2017 Baader Computer, Simon Kohout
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
  19,
  'SYSMSG19',
  1,
  'S',
  19
);


update lsc_agreement set active = 0 where agreement_id = 17;

insert into LSC_AGREEMENT (
  AGREEMENT_ID,
  AGREEMENT_CODE,
  ACTIVE,
  COMPETITION_GROUP_TYPE,
  SYSTEM_MESSAGE_ID
)
values (
  18,
  '2017_12_28',
  1,
  'S',
  19
);


commit;
