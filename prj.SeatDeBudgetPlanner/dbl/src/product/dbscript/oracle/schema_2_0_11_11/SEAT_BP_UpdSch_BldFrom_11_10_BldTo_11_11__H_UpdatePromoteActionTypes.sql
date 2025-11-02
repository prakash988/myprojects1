/**
 * Update of the promote action type
 
 * (c) 2020 Baader Computer, Roman Kunovsky
 */
 
update LPA_PA_TYPE_GROUP
set PA_TYPE_GROUP_NAME = 'Förderung VKF/Prämien'
where PROMOTE_ACTION_TYPE_GROUP_ID = 1;

 
update LPA_PACC_APPROVAL_USER_ROLE
set USER_ROLE_DEF_ID = 14
where USER_ROLE_DEF_ID = 15;

 
commit;