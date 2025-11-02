/*
  Inserts test protocols (2021) 

  (c) 2022 Baader Computer, Kohout

*/


begin transaction;

update dpr_protocol_car_model set protocol_base_condition_car_model_id=510001  where protocol_car_model_id=1031;
update dpr_protocol_car_model set protocol_base_condition_car_model_id=510002  where protocol_car_model_id=1032;
commit