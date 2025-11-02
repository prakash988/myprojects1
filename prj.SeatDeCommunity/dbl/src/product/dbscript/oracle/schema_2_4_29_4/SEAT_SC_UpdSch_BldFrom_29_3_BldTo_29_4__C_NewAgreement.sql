/*
  Inserts "New agreement"

  (c) 2014 Baader Computer, Jiri Pergl
*/

update lsc_agreement set active = 0 where agreement_id = 10;

insert into LSC_AGREEMENT (
  AGREEMENT_ID,
  AGREEMENT_CODE,
  ACTIVE,
  COMPETITION_GROUP_TYPE
)
values (
  12,
  '2014_11_24',
  1,
  'S'
);

commit;