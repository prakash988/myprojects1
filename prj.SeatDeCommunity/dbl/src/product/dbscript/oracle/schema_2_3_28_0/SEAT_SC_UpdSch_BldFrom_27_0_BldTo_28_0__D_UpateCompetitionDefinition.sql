/*
  This script updates competition - "WM2014"

  (c) 2014 Baader Computer, Jiri Pergl
*/

update DSC_COMPETITION set SORT_ORDER = 3 where COMPETITION_ID = 16;
update DSC_COMPETITION set SORT_ORDER = 1 where COMPETITION_ID = 21;

update DTC_USER_GROUP_DEF set TOP_USERS_COUNT = 11 where USER_GROUP_DEF_ID = 210011;

commit;