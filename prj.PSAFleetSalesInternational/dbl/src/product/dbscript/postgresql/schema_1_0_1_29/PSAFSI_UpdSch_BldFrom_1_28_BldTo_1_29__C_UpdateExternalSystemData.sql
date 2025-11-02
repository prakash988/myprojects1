/*
  Updates the external system data

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

update eca_external_car_model
set is_export_required = true
where external_car_model_type = 'V' and last_external_export_log_id is not null;


commit;