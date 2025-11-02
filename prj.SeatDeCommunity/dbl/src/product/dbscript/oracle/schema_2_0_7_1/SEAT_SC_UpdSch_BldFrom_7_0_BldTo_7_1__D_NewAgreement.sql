/*
  New agreement

  (c) 2011 Baader Computer, Roman Kunovsky
*/

update LSC_AGREEMENT
set ACTIVE = 0;

insert into LSC_AGREEMENT (
  AGREEMENT_ID,
  AGREEMENT_CODE,
  ACTIVE
)
values (
  2,
  '2011_01_19',
  1
);

commit;