/*
  Inserts "New agreement"

  (c) 2015 Baader Computer, Jiri Pergl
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
  13,
  'D_2015_03_12',
  1,
  'D'
);

--rollback;
commit;