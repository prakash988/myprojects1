/*
  This script updates the competition "VERKÄUFER DUELL 2016"

  (c) 2016 Baader Computer, Roman Kunovsky
*/


insert into DSC_COMPETITION_SHORTCUT (
  COMPETITION_SHORTCUT_ID,
  COMPETITION_ID,
  COMPETITION_VIEW_TYPE,
  COMPETITION_SHORTCUT_NAME
)
values (
  15,
  43,
  'I',
  'VERKÄUFER DUELL 2016'
);

commit;
