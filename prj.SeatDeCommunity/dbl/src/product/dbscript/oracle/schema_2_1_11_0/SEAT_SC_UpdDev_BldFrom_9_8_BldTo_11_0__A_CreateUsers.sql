/*
  This script generates new database objects

  (c) 2011 Baader Computer, Jiri Pergl
*/

insert into "DSY_USER" 
(USER_ID, PORTAL_USER_ID, LOGIN_NAME, FIRST_NAME, LAST_NAME)
values ('214', '214', 'Regionalní representant', 'Rudolf', 'Remek');

insert into "DSY_USER" 
(USER_ID, PORTAL_USER_ID, LOGIN_NAME, FIRST_NAME, LAST_NAME)
values ('215', '215', 'Okresní manažer', 'Ota', 'Mouèka');

commit;
