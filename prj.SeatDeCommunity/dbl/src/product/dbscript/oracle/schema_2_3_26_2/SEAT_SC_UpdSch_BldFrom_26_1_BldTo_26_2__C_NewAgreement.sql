/*
  Inserts "New agreement"

  (c) 2013 Baader Computer, Roman Kunovsky
*/


insert into LSC_AGREEMENT (
  AGREEMENT_ID,
  AGREEMENT_CODE,
  ACTIVE,
  COMPETITION_GROUP_TYPE
)
values (
  10,
  '2013_12_17',
  0,
  'S'
);

commit;