/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_request_car_model_version ALTER COLUMN current_car_count TYPE Integer USING current_car_count::Integer;