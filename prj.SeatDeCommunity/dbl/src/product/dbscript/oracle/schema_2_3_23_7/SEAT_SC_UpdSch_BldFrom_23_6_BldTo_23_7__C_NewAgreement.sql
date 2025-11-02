/*
  Inserts "New agreement"

  (c) 2012 Baader Computer, Roman Kunovsky
*/

update LSC_AGREEMENT
set ACTIVE = 0
where COMPETITION_GROUP_TYPE = 'S';

insert into LSC_AGREEMENT (
  AGREEMENT_ID,
  AGREEMENT_CODE,
  ACTIVE,
  COMPETITION_GROUP_TYPE
)
values (
  7,
  '2012_09_26',
  1,
  'S'
);

commit;