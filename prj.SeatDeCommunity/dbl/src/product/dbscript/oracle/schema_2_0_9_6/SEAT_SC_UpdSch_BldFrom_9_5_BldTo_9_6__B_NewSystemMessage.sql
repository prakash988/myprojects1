/*
  New agreement

  (c) 2011 Baader Computer, Roman Kunovsky
*/

update LSY_SYSTEM_MESSAGE
set ACTIVE = 0;

insert into LSY_SYSTEM_MESSAGE (
  SYSTEM_MESSAGE_ID,
  SYSTEM_MESSAGE_CODE,
  ACTIVE,
  COMPETITION_GROUP_TYPE	
)
values (
  3,
  'SYSMSG03',
  1,
  'S'
);


update LSC_AGREEMENT
set SYSTEM_MESSAGE_ID = 3
where AGREEMENT_ID = 5;


commit;