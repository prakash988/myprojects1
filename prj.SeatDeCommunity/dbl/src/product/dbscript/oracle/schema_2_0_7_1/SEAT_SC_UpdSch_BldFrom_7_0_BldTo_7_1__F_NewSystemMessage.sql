/*
  New agreement

  (c) 2011 Baader Computer, Roman Kunovsky
*/

update LSY_SYSTEM_MESSAGE
set ACTIVE = 0;

insert into LSY_SYSTEM_MESSAGE (
  SYSTEM_MESSAGE_ID,
  SYSTEM_MESSAGE_CODE,
  ACTIVE
)
values (
  2,
  'SYSMSG02',
  1
);


commit;