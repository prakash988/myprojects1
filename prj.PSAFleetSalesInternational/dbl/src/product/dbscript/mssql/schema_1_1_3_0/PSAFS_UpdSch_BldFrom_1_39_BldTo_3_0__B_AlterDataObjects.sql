/*
  Alter database objects

  (c) 2015 Baader Computer, Roman Kunovsky

*/



CREATE TABLE dcu_contract_advertising_subsidy
(
 contract_advertising_subsidy_id Int NOT NULL,
 contract_id Int NOT NULL,
 application_from Int NOT NULL,
 application_to Int NOT NULL,
 advertising_subsidy Numeric(10,2) NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL,
  CONSTRAINT check_dcu_contract_advertising_subsidy_1 CHECK (application_from <= application_to)
)
go

CREATE INDEX idx_dcu_contract_advertising_subsidy_1 ON dcu_contract_advertising_subsidy (contract_id)
go

ALTER TABLE dcu_contract_advertising_subsidy ADD CONSTRAINT pk_dcu_contract_advertising_subsidy PRIMARY KEY (contract_advertising_subsidy_id)
go

ALTER TABLE dcu_contract_advertising_subsidy ADD CONSTRAINT ak_dcu_contract_advertising_subsidy_1 UNIQUE (contract_id,application_from)
go

CREATE TRIGGER tiu_dcu_contract_advertising_subsidy
  ON dcu_contract_advertising_subsidy
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_contract_advertising_subsidy SET change_date = CURRENT_TIMESTAMP FROM dcu_contract_advertising_subsidy as entity     INNER JOIN inserted as i ON entity.contract_advertising_subsidy_id = i.contract_advertising_subsidy_id END
go



CREATE TABLE dcu_contract_car_model_bonus_advertising_subsidy
(
 contract_car_model_bonus_advertising_subsidy_id Int NOT NULL,
 contract_car_model_bonus_id Int NOT NULL,
 contract_advertising_subsidy_id Int NOT NULL,
 advertising_subsidy Numeric(10,2) NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dcu_contract_car_model_bonus_advertising_subsidy_1 ON dcu_contract_car_model_bonus_advertising_subsidy (contract_car_model_bonus_id)
go

CREATE INDEX idx_dcu_contract_car_model_bonus_advertising_subsidy_2 ON dcu_contract_car_model_bonus_advertising_subsidy (contract_advertising_subsidy_id)
go

ALTER TABLE dcu_contract_car_model_bonus_advertising_subsidy ADD CONSTRAINT pk_dcu_contract_car_model_bonus_advertising_subsidy PRIMARY KEY (contract_car_model_bonus_advertising_subsidy_id)
go

ALTER TABLE dcu_contract_car_model_bonus_advertising_subsidy ADD CONSTRAINT ak_dcu_contract_car_model_bonus_advertising_subsidy UNIQUE (contract_car_model_bonus_id,contract_advertising_subsidy_id)
go

CREATE TRIGGER tiu_dcu_contract_car_model_bonus_advertising_subsidy
  ON dcu_contract_car_model_bonus_advertising_subsidy
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_contract_car_model_bonus_advertising_subsidy SET change_date = CURRENT_TIMESTAMP FROM dcu_contract_car_model_bonus_advertising_subsidy as entity     INNER JOIN inserted as i ON entity.contract_car_model_bonus_advertising_subsidy_id = i.contract_car_model_bonus_advertising_subsidy_id END
go

ALTER TABLE dcu_contract_advertising_subsidy ADD CONSTRAINT rel_dcu_contract_advertising_subsidy_1 FOREIGN KEY (contract_id) REFERENCES dcu_contract (contract_id)
go
ALTER TABLE dcu_contract_car_model_bonus_advertising_subsidy ADD CONSTRAINT rel_dcu_contract_car_model_bonus_advertising_subsidy_1 FOREIGN KEY (contract_car_model_bonus_id) REFERENCES dcu_contract_car_model_bonus (contract_car_model_bonus_id)
go
ALTER TABLE dcu_contract_car_model_bonus_advertising_subsidy ADD CONSTRAINT rel_dcu_contract_car_model_bonus_advertising_subsidy_2 FOREIGN KEY (contract_advertising_subsidy_id) REFERENCES dcu_contract_advertising_subsidy (contract_advertising_subsidy_id)
go

