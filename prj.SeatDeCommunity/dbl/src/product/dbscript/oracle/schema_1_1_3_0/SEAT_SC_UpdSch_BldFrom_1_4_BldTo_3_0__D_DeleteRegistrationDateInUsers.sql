/*
This script generates new database objects

(c) 2009 Baader Computer, Milos
*/

update DSC_USER
set REGISTRATION_DATE = NULL;

commit;

