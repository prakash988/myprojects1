/*
This script generates new database objects

(c) 2009 Baader Computer, Roman Kunovsky
*/

ALTER TABLE "DSC_USER" 
  ADD "REGISTRATION_TYPE" Char(1) CONSTRAINT "REGISTRATION_TYPE_CHECK" CHECK (REGISTRATION_TYPE in ('R', 'W'));

commit;

