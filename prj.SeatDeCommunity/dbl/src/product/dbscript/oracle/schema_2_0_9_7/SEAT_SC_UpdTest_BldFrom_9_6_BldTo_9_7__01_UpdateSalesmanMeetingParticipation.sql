/*
  Updates test data for test and development environment

  (c) 2011 Baader Computer, Roman Kunovsky
*/

insert into ESC_SALESMAN_MEETING (
  SALESMAN_MEETING_ID,
  PORTAL_USER_ID,
  PARTICIPATION_DATE
)
values (
  1,
  202,
  to_date('2011-03-31', 'yyyy-mm-dd')
);


commit;