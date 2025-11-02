/*
  Updates the system data

  (c) 2017 Baader Computer, Roman Kunovsky
*/

begin transaction;

update dsy_system_contact_person 
set first_name = 'Amin',
 last_name = 'Jebali',
 phone = '02203 2972-5356',
 fax = '02203 2972-7112',
 email = 'amin.jebali@ext.mpsa.com'
where system_contact_person_id = 1 and last_name = 'Aßmann'
go


commit;

