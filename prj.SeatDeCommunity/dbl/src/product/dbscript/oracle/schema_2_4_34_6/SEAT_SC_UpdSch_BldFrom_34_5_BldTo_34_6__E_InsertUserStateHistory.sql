/*
  Alter objects

  (c) 2018 Baader Computer, Roman Kunovsky
*/

insert into DSY_USER_STATE_HISTORY (
  USER_STATE_HISTORY_ID,
  USER_ID,
  STATE,
  CHANGED_BY,
  CHANGED_AT
)
select 
  S_DSY_USER_STATE_HISTORY.nextval,
  u.USER_ID,
  'A',
  coalesce(u.CREATE_USER_ID, u.CHANGE_USER_ID, u.USER_ID),
  coalesce(u.CREATE_DATE, u.CHANGE_DATE)
  
from DSY_USER u
where u.USER_ID >= 1000000;

insert into DSY_USER_STATE_HISTORY (
  USER_STATE_HISTORY_ID,
  USER_ID,
  STATE,
  CHANGED_BY,
  CHANGED_AT
)
select 
  S_DSY_USER_STATE_HISTORY.nextval,
  u.USER_ID,
  u.STATE,
  coalesce(CHANGE_USER_ID, u.USER_ID),
  u.CHANGE_DATE
  
from DSY_USER u
where u.STATE <> 'A' and u.USER_ID >= 1000000;


commit;