/*
  Inserts the new system message

  (c) 2013 Baader Computer, Jiri Pergl
*/

insert into LSY_SYSTEM_MESSAGE (
  SYSTEM_MESSAGE_ID,
  SYSTEM_MESSAGE_CODE,
  ACTIVE,
  COMPETITION_GROUP_TYPE	
)
values (
  8,
  'SYSMSG08',
  0,
  'S'
);


update LSC_AGREEMENT
set SYSTEM_MESSAGE_ID = 8
where AGREEMENT_ID = 10;


commit;