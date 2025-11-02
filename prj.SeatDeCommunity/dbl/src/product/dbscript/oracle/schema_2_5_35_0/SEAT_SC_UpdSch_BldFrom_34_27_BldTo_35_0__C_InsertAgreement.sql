/*
  Inserts new agreement

  (c) 2020 Baader Computer, Simon Kohout
*/


update lsc_agreement set active = 0 where agreement_id = 19;

insert into LSC_AGREEMENT (
  AGREEMENT_ID,
  AGREEMENT_CODE,
  ACTIVE,
  COMPETITION_GROUP_TYPE,
  SYSTEM_MESSAGE_ID
)
values (
  20,
  '2020_03_16',
  1,
  'S',
  null
);

commit;
