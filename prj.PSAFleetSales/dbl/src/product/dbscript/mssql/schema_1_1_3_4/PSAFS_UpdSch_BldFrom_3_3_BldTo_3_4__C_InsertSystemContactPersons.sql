/*
  Inserts system data

  (c) 2015 Baader Computer, Roman Kunovsky
*/

begin transaction;

delete from dsy_system_contact_person;

insert into dsy_system_contact_person (
 system_contact_person_id,
 mandant_id,
 first_name,
 last_name,
 job_name,
 phone,
 fax,
 email
)
values (
  1,
  1,
  'Daniela',
  'Aßmann',
  'Fleet Operations PSA', 
  '02203 2972-5356',
  '02203 2972-7141',
  'daniela.assmann1@ext.mpsa.com'
)
go

insert into dsy_system_contact_person (
 system_contact_person_id,
 mandant_id,
 first_name,
 last_name,
 job_name,
 phone,
 fax,
 email
)
values (
  2,
  1,
  'Gerhard',
  'Burtchen',
  'Fleet Operations PSA', 
  '02203 2972-5351',
  '02203 2972-7141',
  'gerhard.burtchen@mpsa.com'
)
go

insert into dsy_system_contact_person (
 system_contact_person_id,
 mandant_id,
 first_name,
 last_name,
 job_name,
 phone,
 fax,
 email
)
values (
  3,
  1,
  'Peter',
  'Zimmer',
  'Fleet Operations PSA', 
  '02203 2972-5355',
  '02203 2972-7141',
  'peter.zimmer@citroen.com'
)
go


commit;

