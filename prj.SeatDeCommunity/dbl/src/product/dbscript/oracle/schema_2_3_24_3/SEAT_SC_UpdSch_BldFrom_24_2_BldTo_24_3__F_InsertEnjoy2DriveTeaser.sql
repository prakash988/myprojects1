/*
  This script creates new salesman teaser "Enjoyneering 2013"

  (c) 2013 Baader Computer, Jiri Pergl
*/

insert into DSC_COMPETITION_SHORTCUT (
  COMPETITION_SHORTCUT_ID,
  COMPETITION_ID,
  COMPETITION_VIEW_TYPE,
  COMPETITION_SHORTCUT_NAME
)
values (
  2,
  12,
  'I',
  'ENJOY2DRIVE 2013'
);

commit;