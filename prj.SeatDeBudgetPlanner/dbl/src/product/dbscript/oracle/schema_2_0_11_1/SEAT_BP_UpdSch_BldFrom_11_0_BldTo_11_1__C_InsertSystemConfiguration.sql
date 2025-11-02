/*
  Inserts the system configuration record

  (c) 2019 Baader Computer, Roman Kunovsky
*/

insert into DSY_SYS_CONFIGURATION (
  SYSTEM_CONFIGURATION_ID,
  NEXT_PROMOTE_ACTION_NUMBER
)
values (
  1,
  1
);

commit;