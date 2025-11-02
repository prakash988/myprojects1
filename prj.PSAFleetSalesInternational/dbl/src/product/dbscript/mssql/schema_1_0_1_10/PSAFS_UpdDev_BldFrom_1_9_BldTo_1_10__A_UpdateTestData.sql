/*
  Inserts test users

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

update dcu_customer_person
set is_main = 0
where customer_person_id = 12;

commit;

