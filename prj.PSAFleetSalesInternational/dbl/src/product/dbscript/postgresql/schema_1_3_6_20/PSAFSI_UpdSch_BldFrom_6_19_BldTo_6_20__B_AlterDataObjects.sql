/*
  Alter database objects

  (c) 2022 Baader Computer, Simon Kohout

*/

begin
transaction;
ALTER TABLE dpr_protocol_car_model_option_trn
DROP
CONSTRAINT check_dpr_protocol_car_model_option_trn_3;

ALTER TABLE dpr_protocol_request_car_model_option
DROP
CONSTRAINT check_dpr_protocol_request_car_model_option_1 ;

ALTER TABLE dpr_protocol_request_car_model_option
DROP
CONSTRAINT check_dpr_protocol_request_car_model_option_2;

ALTER TABLE dpr_protocol_request_car_model_option_trn
DROP
CONSTRAINT check_dpr_protocol_car_model_option_trn_3;

ALTER TABLE dpr_protocol_car_model_option
    ADD is_selected Boolean;
ALTER TABLE dpr_protocol_car_model_option_trn
    ADD is_selected Boolean;
ALTER TABLE dpr_protocol_request_car_model_option
    ADD is_current_selected Boolean;
ALTER TABLE dpr_protocol_request_car_model_option
    ADD is_selected Boolean;
ALTER TABLE dpr_protocol_request_car_model_option_trn
    ADD is_selected Boolean;

/*begin transaction; */

update dpr_protocol_car_model_option
set is_selected = true;
update dpr_protocol_car_model_option_trn
set is_selected = true
where is_deleted = false;
update dpr_protocol_request_car_model_option
set is_current_selected= true
where current_discount is not null
   or current_discount_amount is not null;
update dpr_protocol_request_car_model_option
set is_selected= true
where is_deleted = false;
update dpr_protocol_request_car_model_option_trn
set is_selected= true
where is_deleted = false;

/* commit; */

ALTER TABLE dpr_protocol_car_model_option
    ALTER COLUMN is_selected SET NOT NULL;

ALTER TABLE dpr_protocol_car_model_option_trn
    ADD CONSTRAINT check_dpr_protocol_car_model_option_trn_3 CHECK ((is_deleted = true and is_selected is null and discount is null and
                                                                     discount_amount is null) or
                                                                    (is_deleted = false and is_selected is not null and
                                                                     ((discount is not null and discount_amount is null) or
                                                                      (discount is null and discount_amount is not null))));

ALTER TABLE dpr_protocol_request_car_model_option
    ADD CONSTRAINT check_dpr_protocol_request_car_model_option_1 CHECK ((is_current_selected is not null and
                                                                         ((current_discount is not null and current_discount_amount is null) or
                                                                          (current_discount is null and current_discount_amount is not null)))
        or (is_current_selected is null and current_discount is null and current_discount_amount is null));

ALTER TABLE dpr_protocol_request_car_model_option
    ADD CONSTRAINT check_dpr_protocol_request_car_model_option_2 CHECK ((is_deleted = true and is_selected is null and discount is null and
                                                                         discount_amount is null) or
                                                                        (is_deleted = false and is_selected is not null and
                                                                         ((discount is not null and discount_amount is null) or
                                                                          (discount is null and discount_amount is not null))));


ALTER TABLE dpr_protocol_request_car_model_option_trn
    ADD CONSTRAINT check_dpr_protocol_car_model_option_trn_3 CHECK ((is_deleted = true and is_selected is null and discount is null and
                                                                     discount_amount is null) or
                                                                    (is_deleted = false and is_selected is not null and
                                                                     ((discount is not null and discount_amount is null) or
                                                                      (discount is null and discount_amount is not null))));

commit;
