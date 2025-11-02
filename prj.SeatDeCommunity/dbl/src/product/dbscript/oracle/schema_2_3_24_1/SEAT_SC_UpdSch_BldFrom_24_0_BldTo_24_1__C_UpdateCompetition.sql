/*
  This script inserts the competition shortcut

  (c) 2012 Baader Computer, Roman Kunovsky
*/


insert into DSC_COMPETITION_SHORTCUT (
  COMPETITION_SHORTCUT_ID,
  COMPETITION_ID,
  COMPETITION_VIEW_TYPE,
  COMPETITION_SHORTCUT_NAME
)
values (
  1,
  9,
  'M',
  'Neuer SEAT Leon'
);

commit;