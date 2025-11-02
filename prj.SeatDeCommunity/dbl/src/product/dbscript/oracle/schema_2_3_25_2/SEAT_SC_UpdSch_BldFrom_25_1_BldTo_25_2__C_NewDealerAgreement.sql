/*
  Inserts "New agreement"

  (c) 2013 Baader Computer, Jiri Pergl
*/

update LSC_AGREEMENT
set ACTIVE = 0
where COMPETITION_GROUP_TYPE = 'D';

insert into LSC_AGREEMENT (
  AGREEMENT_ID,
  AGREEMENT_CODE,
  ACTIVE,
  COMPETITION_GROUP_TYPE
)
values (
  9,
  'D_2013_04_17',
  1,
  'D'
);

commit;