/*
  New agreement

  (c) 2011 Baader Computer, Jiri Pergl
*/

update LSC_AGREEMENT
set ACTIVE = 0
where COMPETITION_GROUP_TYPE='S';

insert into LSC_AGREEMENT (
  AGREEMENT_ID,
  AGREEMENT_CODE,
  ACTIVE,
  COMPETITION_GROUP_TYPE
)
values (
  5,
  '2011_03_18',
  1,
  'S'
);

commit;