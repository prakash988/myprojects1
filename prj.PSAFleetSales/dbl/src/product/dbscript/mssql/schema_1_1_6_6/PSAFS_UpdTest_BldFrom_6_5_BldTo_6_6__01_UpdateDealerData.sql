/*
  Updates test data

  (c) 2018 Baader Computer, Roman Kunovsky
*/

begin transaction;

update dsy_dealer
set is_car_bonus_application_supported = 1;

commit;

