/*
  Updates trophy definition

  (c) 2018 Baader Computer, Simon Kohout
*/


update lsc_agreement set active = 0 where agreement_id = 18;

insert into LSC_AGREEMENT (
  AGREEMENT_ID,
  AGREEMENT_CODE,
  ACTIVE,
  COMPETITION_GROUP_TYPE,
  SYSTEM_MESSAGE_ID
)
values (
  19,
  '2018_10_01',
  1,
  'S',
  null
);

commit;
