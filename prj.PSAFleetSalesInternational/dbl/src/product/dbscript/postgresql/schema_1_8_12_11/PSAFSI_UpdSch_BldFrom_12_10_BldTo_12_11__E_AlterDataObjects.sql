/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dpr_protocol_request_solicitation ADD original_other_car_models_count Integer;
ALTER TABLE dpr_protocol_request_solicitation ADD other_car_models_count Integer;

ALTER TABLE dpr_protocol_request_solicitation DROP CONSTRAINT check_dpr_protocol_request_solicitation_1;
ALTER TABLE dpr_protocol_request_solicitation ADD CONSTRAINT check_dpr_protocol_request_solicitation_1 CHECK ((protocol_solicitation_id is null and original_car_pool_total_count is null and car_pool_total_count is null and original_other_car_models_count is null and other_car_models_count is null) or
(protocol_solicitation_id is not null and original_car_pool_total_count is not null and car_pool_total_count is not null));

