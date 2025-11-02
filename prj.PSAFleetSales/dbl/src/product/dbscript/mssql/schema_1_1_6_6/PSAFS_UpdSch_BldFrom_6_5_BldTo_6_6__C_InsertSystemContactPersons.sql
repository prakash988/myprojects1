/*
  Inserts system data

  (c) 2015 Baader Computer, Roman Kunovsky
*/ 

begin transaction;

insert into dsy_system_contact_person(
	system_contact_person_id,
	mandant_id,
	first_name,
	last_name,
	job_name,
	phone,
	fax,
	email)
  select 101,2,first_name, last_name,job_name,phone,fax,email from dsy_system_contact_person where system_contact_person_id = 1;

  insert into dsy_system_contact_person(
	system_contact_person_id,
	mandant_id,
	first_name,
	last_name,
	job_name,
	phone,
	fax,
	email)
  select 102,2,first_name, last_name,job_name,phone,fax,email from dsy_system_contact_person where system_contact_person_id = 2;

  insert into dsy_system_contact_person(
	system_contact_person_id,
	mandant_id,
	first_name,
	last_name,
	job_name,
	phone,
	fax,
	email)
  select 103,2,first_name, last_name,job_name,phone,fax,email from dsy_system_contact_person where system_contact_person_id = 3;

  commit; 