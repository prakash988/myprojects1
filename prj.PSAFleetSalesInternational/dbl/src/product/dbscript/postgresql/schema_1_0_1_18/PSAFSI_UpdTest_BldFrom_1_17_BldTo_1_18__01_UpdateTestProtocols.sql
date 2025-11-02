/*
  Update test protocols 

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dpr_protocol_car_model
set protocol_base_condition_car_model_id = 5013
where protocol_car_model_id = 1014;

commit;

