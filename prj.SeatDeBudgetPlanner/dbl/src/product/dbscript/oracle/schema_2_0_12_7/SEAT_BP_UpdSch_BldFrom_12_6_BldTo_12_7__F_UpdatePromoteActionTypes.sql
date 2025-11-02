/*
  Updates the promote action types

  (c) 2021 Baader Computer, Roman Kunovsky
*/

update LPA_PA_TYPE_GROUP
set PA_TYPE_GROUP_NAME = 'Incentives'
where PROMOTE_ACTION_TYPE_GROUP_ID = 1;

update LPA_PA_TYPE_GROUP
set PA_TYPE_GROUP_NAME = 'Subventionen FSAG'
where PROMOTE_ACTION_TYPE_GROUP_ID = 2;

update LPA_PROMOTE_ACTION_TYPE
set ACTIVE = 0
where PROMOTE_ACTION_TYPE_GROUP_ID = 3;


update LPA_PROMOTE_ACTION_TYPE
set PROMOTE_ACTION_TYPE_NAME = 'Supportzusagen (Abrechnung als „1-KFZ-Aktion“)'
where PROMOTE_ACTION_TYPE_ID = 43;

update LPA_PROMOTE_ACTION_TYPE
set PROMOTE_ACTION_TYPE_NAME = 'Sonstiges (Abrechnung als „1-KFZ-Aktion“)'
where PROMOTE_ACTION_TYPE_ID = 44;

commit;

