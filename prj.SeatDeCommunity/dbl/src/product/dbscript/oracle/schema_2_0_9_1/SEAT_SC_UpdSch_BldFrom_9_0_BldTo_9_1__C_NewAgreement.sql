/*
  New agreement

  (c) 2011 Baader Computer, Jiri Pergl
*/

update LSC_AGREEMENT
set ACTIVE = 0;

insert into LSC_AGREEMENT (
  AGREEMENT_ID,
  AGREEMENT_CODE,
  ACTIVE
)
values (
  3,
  '2011_02_23',
  1
);

commit;