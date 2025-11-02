/*
  This script generates new database objects

  (c) 2011 Baader Computer, Jiri Pergl
*/

insert into "DSY_USER" 
(USER_ID, PORTAL_USER_ID, LOGIN_NAME, FIRST_NAME, LAST_NAME)
values ('213', '213', 'dealerWithDealerGroupMembers', 'Jan', 'Krátký');
commit;