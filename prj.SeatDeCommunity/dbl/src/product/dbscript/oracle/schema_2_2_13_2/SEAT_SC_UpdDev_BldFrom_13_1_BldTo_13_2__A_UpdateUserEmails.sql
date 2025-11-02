/*
  This script updates user emails

  (c) 2011 Baader Computer, Jiri Pergl
*/

update DSY_USER
set EMAIL = 'ferda.mravenec@test.test'
where PORTAL_USER_ID = 201;

update DSY_USER
set EMAIL = 'tomas.kniha@test.test'
where PORTAL_USER_ID = 212;

update DSY_USER
set EMAIL = 'antonin.lorenc@test.test'
where PORTAL_USER_ID = 203;

commit;