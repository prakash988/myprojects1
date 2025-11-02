/*
  This script updates the competition "New Ibiza"

  (c) 2017 Baader Computer, Roman Kunovsky
*/

update DSC_SALESMAN_GROUP_DEF
set SALESMAN_GROUP_NAME = 'VK Einzelkunden ñ Gruppe 1'
where SALESMAN_GROUP_DEF_ID = 490011;

update DSC_SALESMAN_GROUP_DEF
set SALESMAN_GROUP_NAME = 'VK Einzelkunden ñ Gruppe 2'
where SALESMAN_GROUP_DEF_ID = 490012;

update DSC_SALESMAN_GROUP_DEF
set SALESMAN_GROUP_NAME = 'VK Einzelkunden ñ Gruppe 3'
where SALESMAN_GROUP_DEF_ID = 490013;

update DSC_SALESMAN_GROUP_DEF
set SALESMAN_GROUP_NAME = 'VK Einzelkunden ñ Gruppe 4'
where SALESMAN_GROUP_DEF_ID = 490014;

update DSC_SALESMAN_GROUP_DEF
set SALESMAN_GROUP_NAME = 'VK Groﬂkunden ñ Gruppe 5'
where SALESMAN_GROUP_DEF_ID = 490021;


commit;
