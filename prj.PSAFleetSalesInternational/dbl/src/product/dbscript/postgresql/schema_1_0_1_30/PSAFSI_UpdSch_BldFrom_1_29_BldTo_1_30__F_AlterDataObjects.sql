/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dpr_protocol_request_car_model
set requested_car_count = null, requested_discount = null 
where state = 'N' and original_requested_car_count is not null and original_requested_discount is not null;

update dpr_protocol_request_car_model
set original_requested_discount = requested_discount, original_requested_car_count = requested_car_count, requested_car_count = null, requested_discount = null 
where state = 'N' and car_model_id is not null and requested_car_count is not null and requested_discount is not null;

commit;


ALTER TABLE dpr_protocol_request_car_model DROP CONSTRAINT check_dpr_protocol_request_car_model_2;

ALTER TABLE dpr_protocol_request_car_model ADD CONSTRAINT check_dpr_protocol_request_car_model_2 CHECK ((state = 'N' and car_model_id is null and valid_since is null and valid_until is null and transform_type is null and requested_car_count is null and requested_discount is null) or
(state in ('N', 'R') and valid_since is null and valid_until is null and transform_type is null and requested_car_count is null and requested_discount is null and original_requested_car_count is not null and original_requested_discount is not null) or
(state <> 'N' and valid_since is not null and valid_until is not null and transform_type is not null));

ALTER TABLE dpr_protocol_request_car_model DROP COLUMN approved_discount;
