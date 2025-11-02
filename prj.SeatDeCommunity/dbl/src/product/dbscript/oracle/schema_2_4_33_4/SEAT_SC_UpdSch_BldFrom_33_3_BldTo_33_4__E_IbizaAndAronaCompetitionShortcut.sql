/*
  This script update shortcuts

  (c) 2017 Baader Computer, Simon Kohout
*/

insert into DSC_COMPETITION_SHORTCUT (
  COMPETITION_SHORTCUT_ID,
  COMPETITION_ID,
  COMPETITION_VIEW_TYPE,
  COMPETITION_SHORTCUT_NAME
)
values (
  18,
  50,
  'N',
  'ARONA ' || chr(38) || ' IBIZA CHALLENGE'
);

commit;
