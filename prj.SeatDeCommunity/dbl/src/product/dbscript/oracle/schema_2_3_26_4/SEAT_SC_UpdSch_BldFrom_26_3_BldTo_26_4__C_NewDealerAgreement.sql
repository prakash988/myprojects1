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
  11,
  'D_2014_03_13',
  1,
  'D'
);

commit;