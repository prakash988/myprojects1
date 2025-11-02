/*
  Alter database objects

  (c) 2015 Baader Computer, Roman Kunovsky

*/


ALTER TABLE lcu_contract_condition_car_model ADD contract_period_id Int NULL
go

CREATE INDEX rel_lcu_contract_condition_car_model_3 ON lcu_contract_condition_car_model (contract_period_id)
go



CREATE TABLE dcu_contract_special_bonus
(
 contract_special_bonus_id Int NOT NULL,
 contract_period_id Int NOT NULL,
 contract_condition_special_bonus_id Int NOT NULL,
 is_available Bit NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dcu_contract_special_bonus_1 ON dcu_contract_special_bonus (contract_period_id)
go

CREATE INDEX idx_dcu_contract_special_bonus_2 ON dcu_contract_special_bonus (contract_condition_special_bonus_id)
go

ALTER TABLE dcu_contract_special_bonus ADD CONSTRAINT pk_dcu_contract_special_bonus PRIMARY KEY (contract_special_bonus_id)
go

ALTER TABLE dcu_contract_special_bonus ADD CONSTRAINT ak_dcu_contract_special_bonus_1 UNIQUE (contract_period_id,contract_condition_special_bonus_id)
go

CREATE TRIGGER tiu_dcu_contract_special_bonus
  ON dcu_contract_special_bonus
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_contract_special_bonus SET change_date = CURRENT_TIMESTAMP FROM dcu_contract_special_bonus as entity     INNER JOIN inserted as i ON entity.contract_special_bonus_id = i.contract_special_bonus_id END
go


ALTER TABLE lcu_contract_condition_car_model ADD CONSTRAINT rel_lcu_contract_condition_car_model_3 FOREIGN KEY (contract_period_id) REFERENCES dcu_contract_period (contract_period_id)
go
ALTER TABLE dcu_contract_special_bonus ADD CONSTRAINT rel_dcu_contract_special_bonus_1 FOREIGN KEY (contract_period_id) REFERENCES dcu_contract_period (contract_period_id)
go
ALTER TABLE dcu_contract_special_bonus ADD CONSTRAINT rel_dcu_contract_special_bonus_2 FOREIGN KEY (contract_condition_special_bonus_id) REFERENCES lcu_contract_condition_special_bonus (contract_condition_special_bonus_id)
go


ALTER TABLE lcu_contract_condition_car_model DROP CONSTRAINT ak_lcu_contract_condition_car_model_1
go

ALTER TABLE lcu_contract_condition_car_model ADD CONSTRAINT ak_lcu_contract_condition_car_model_1 UNIQUE (contract_condition_id, car_model_id, contract_period_id)
go