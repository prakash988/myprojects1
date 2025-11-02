/*
  Updates test data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- users --------------------------------

insert esy_sso_user (
 sso_user_id,
 user_ident,
 mandant_id,
 user_id,
 first_name,
 last_name,
 rrdi_number,
 active,
 create_date,
 change_date
)
values (
  12,
  '12',
  2,
  12,
  'Ute',
  'Kopal',
  '999',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);


update dsy_dealer_person 
set sso_user_id = 12
where dealer_person_id = 12;


commit;

