/*
  This script inserts new competition short cut records

  (c) 2013 Baader Computer, Roman Kunovsky
*/

insert into DSC_COMPETITION_SHORTCUT (
  COMPETITION_SHORTCUT_ID,
  COMPETITION_ID,
  COMPETITION_VIEW_TYPE,
  COMPETITION_SHORTCUT_NAME
)
values (
  3,
  11,
  'I',
  'ENJOY THE COMPETITION 2013'
);

commit;