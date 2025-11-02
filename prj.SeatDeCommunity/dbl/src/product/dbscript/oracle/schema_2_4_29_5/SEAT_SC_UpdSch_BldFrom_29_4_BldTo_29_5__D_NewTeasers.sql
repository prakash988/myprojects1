/*
  This script inserts new competition short cut records

  (c) 2015 Baader Computer, Jiri Pergl
*/

insert into DSC_COMPETITION_SHORTCUT (
  COMPETITION_SHORTCUT_ID,
  COMPETITION_ID,
  COMPETITION_VIEW_TYPE,
  COMPETITION_SHORTCUT_NAME
)
values (
  9,
  23,
  'I',
  'CLUB 2015'
);

commit;