/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/


DROP INDEX rel_lcu_contract_condition_car_model_3
;

ALTER TABLE lcu_contract_condition_car_model DROP CONSTRAINT ak_lcu_contract_condition_car_model_2
;

ALTER TABLE lcu_contract_condition_car_model DROP CONSTRAINT ak_lcu_contract_condition_car_model_1
;

ALTER TABLE lcu_contract_condition_car_model ADD CONSTRAINT ak_lcu_contract_condition_car_model_1 UNIQUE (contract_condition_id,sort_order)
;
CREATE INDEX idx_lcu_contract_condition_car_model_3 ON lcu_contract_condition_car_model (contract_period_id)
;
CREATE UNIQUE INDEX uidx_lcu_contract_condition_car_model_1 ON lcu_contract_condition_car_model (contract_condition_id,car_model_id)
WHERE contract_period_id is null
;
CREATE UNIQUE INDEX uidx_lcu_contract_condition_car_model_2 ON lcu_contract_condition_car_model (contract_condition_id,car_model_id,contract_period_id)
WHERE contract_period_id is not null
;

COMMENT ON TABLE lcu_contract_condition_car_model IS NULL
;
