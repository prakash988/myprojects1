/*
  Inserts the new system message

  (c) 2012 Baader Computer, Roman Kunovsky
*/

update LSY_SYSTEM_MESSAGE
set ACTIVE = 0
where COMPETITION_GROUP_TYPE = 'S';

insert into LSY_SYSTEM_MESSAGE (
  SYSTEM_MESSAGE_ID,
  SYSTEM_MESSAGE_CODE,
  ACTIVE,
  COMPETITION_GROUP_TYPE	
)
values (
  6,
  'SYSMSG06',
  1,
  'S'
);


update LSC_AGREEMENT
set SYSTEM_MESSAGE_ID = 6
where AGREEMENT_ID = 7;


commit;