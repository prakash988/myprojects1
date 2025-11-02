/*
  Inserts the new system message

  (c) 2013 Baader Computer, Jiri Pergl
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
  7,
  'SYSMSG07',
  1,
  'S'
);


update LSC_AGREEMENT
set SYSTEM_MESSAGE_ID = 7
where AGREEMENT_ID = 8;


commit;