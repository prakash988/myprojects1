/*
  This script generates new database objects

  (c) 2013 Baader Computer, Roman Kunovsky
*/


ALTER TABLE DSY_USER ADD (
  DA_EMAIL Varchar2(50 ));
  
ALTER TABLE DSY_USER RENAME COLUMN EMAIL TO SC_EMAIL;

update DSY_USER
set DA_EMAIL = SC_EMAIL;

commit;
  
