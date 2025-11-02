/*
  New agreement

  (c) 2011 Baader Computer, Jiri Pergl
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
  5,
  'SYSMSG05',
  1,
  'S'
);

commit;