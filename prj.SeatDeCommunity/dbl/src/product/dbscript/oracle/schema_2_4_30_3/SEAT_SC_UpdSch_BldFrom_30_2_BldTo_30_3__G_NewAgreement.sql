/*
  Inserts "New agreement"

  (c) 2014 Baader Computer, Jiri Pergl
*/

update lsc_agreement set active = 0 where agreement_id = 12;

insert into LSC_AGREEMENT (
  AGREEMENT_ID,
  AGREEMENT_CODE,
  ACTIVE,
  COMPETITION_GROUP_TYPE
)
values (
  14,
  '2015_06_30',
  1,
  'S'
);

commit;