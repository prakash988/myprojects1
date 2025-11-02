/*
  Update salutation data

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_salutation
set salutation_name = 'Mr.'
where salutation_id = 1;

update lsy_salutation
set salutation_name = 'Mrs.'
where salutation_id = 2;

commit;

