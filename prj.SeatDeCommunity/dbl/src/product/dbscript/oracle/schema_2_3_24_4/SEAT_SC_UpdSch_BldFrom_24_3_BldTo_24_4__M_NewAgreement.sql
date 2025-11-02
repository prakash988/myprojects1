/*
  Inserts "New agreement"

  (c) 2013 Baader Computer, Jiri Pergl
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
  8,
  '2013_02_28',
  1,
  'S'
);

commit;