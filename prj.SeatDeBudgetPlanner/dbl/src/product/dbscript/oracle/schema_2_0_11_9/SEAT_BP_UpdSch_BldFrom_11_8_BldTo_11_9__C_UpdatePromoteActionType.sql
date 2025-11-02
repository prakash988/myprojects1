/*
  Update promote action type definitions

  (c) 2020 Baader Computer, Roman Kunovsky
*/

update LPA_PROMOTE_ACTION_TYPE
set EXTERNAL_ACTION_TYPE = 'I'
where PROMOTE_ACTION_TYPE_GROUP_ID = 1;

update LPA_PROMOTE_ACTION_TYPE
set EXTERNAL_ACTION_TYPE = 'B'
where PROMOTE_ACTION_TYPE_GROUP_ID = 2;

commit;