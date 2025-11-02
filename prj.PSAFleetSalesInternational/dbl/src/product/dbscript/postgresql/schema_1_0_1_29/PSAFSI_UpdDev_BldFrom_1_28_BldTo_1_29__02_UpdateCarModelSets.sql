/*
  Updates the car models sets 

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lca_car_model_set
set is_available_for_dealers = true
where car_model_set_id = 1101;

commit;

