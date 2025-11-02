/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_request_car_model DROP CONSTRAINT check_dpr_protocol_request_car_model_3;

ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT check_dpr_protocol_request_car_model_3 CHECK ((is_car_model_option_data_changed = false and is_car_model_version_data_changed = false) or
(transform_type in ('N', 'R', 'D', 'O')));