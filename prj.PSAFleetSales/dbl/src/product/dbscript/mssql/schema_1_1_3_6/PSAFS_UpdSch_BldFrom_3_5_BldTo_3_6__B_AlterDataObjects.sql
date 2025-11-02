/*
  Alter database objects

  (c) 2015 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_external_system_log DROP CONSTRAINT external_system_data_export_type_check
go

ALTER TABLE dsy_external_system_log ADD CONSTRAINT external_system_data_export_type_check CHECK (data_export_type in ('ECBA', 'EAS', 'ESB'))
go



ALTER TABLE dca_car_bonus_application ADD special_bonus_export_log_id Int NULL
go

CREATE INDEX idx_dca_car_bonus_application_8 ON dca_car_bonus_application (special_bonus_export_log_id)
go




CREATE TABLE lsy_system_message_user_role
(
 system_message_user_role_id Int NOT NULL,
 system_message_id Int NOT NULL,
 user_role_def_id Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lsy_system_message_user_role_1 ON lsy_system_message_user_role (system_message_id)
go

CREATE INDEX idx_lsy_system_message_user_role_2 ON lsy_system_message_user_role (user_role_def_id)
go

ALTER TABLE lsy_system_message_user_role ADD CONSTRAINT pk_lsy_system_message_user_role PRIMARY KEY (system_message_user_role_id)
go

ALTER TABLE lsy_system_message_user_role ADD CONSTRAINT ak_lsy_system_message_user_role_1 UNIQUE (system_message_id,user_role_def_id)
go

CREATE TRIGGER tiu_lsy_system_message_user_role
  ON lsy_system_message_user_role
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lsy_system_message_user_role SET change_date = CURRENT_TIMESTAMP FROM lsy_system_message_user_role as entity     INNER JOIN inserted as i ON entity.system_message_user_role_id = i.system_message_user_role_id END
go



CREATE TABLE lcu_contract_condition_special_bonus
(
 contract_condition_special_bonus_id Int NOT NULL,
 contract_condition_id Int NOT NULL,
 action_code Varchar(30) NOT NULL,
 action_name Nvarchar(100) NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lcu_contract_condition_special_bonus_1 ON lcu_contract_condition_special_bonus (contract_condition_id)
go

ALTER TABLE lcu_contract_condition_special_bonus ADD CONSTRAINT pk_lcu_contract_condition_special_bonus PRIMARY KEY (contract_condition_special_bonus_id)
go

ALTER TABLE lcu_contract_condition_special_bonus ADD CONSTRAINT ak_lcu_contract_condition_special_bonus_1 UNIQUE (contract_condition_id,action_code)
go

CREATE TRIGGER tiu_lcu_contract_condition_special_bonus
  ON lcu_contract_condition_special_bonus
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lcu_contract_condition_special_bonus SET change_date = CURRENT_TIMESTAMP FROM lcu_contract_condition_special_bonus as entity     INNER JOIN inserted as i ON entity.contract_condition_special_bonus_id = i.contract_condition_special_bonus_id END
go



CREATE TABLE dca_car_bonus_application_special_bonus
(
 car_bonus_application_special_bonus_id Int NOT NULL,
 car_bonus_application_id Int NOT NULL,
 contract_condition_special_bonus_id Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dca_car_bonus_application_special_bonus_1 ON dca_car_bonus_application_special_bonus (car_bonus_application_id)
go

CREATE INDEX idx_dca_car_bonus_application_special_bonus_2 ON dca_car_bonus_application_special_bonus (contract_condition_special_bonus_id)
go

ALTER TABLE dca_car_bonus_application_special_bonus ADD CONSTRAINT pk_dca_car_bonus_application_special_bonus PRIMARY KEY (car_bonus_application_special_bonus_id)
go

CREATE TRIGGER tiu_dca_car_bonus_application_special_bonus
  ON dca_car_bonus_application_special_bonus
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dca_car_bonus_application_special_bonus SET change_date = CURRENT_TIMESTAMP FROM dca_car_bonus_application_special_bonus as entity     INNER JOIN inserted as i ON entity.car_bonus_application_special_bonus_id = i.car_bonus_application_special_bonus_id END
go



ALTER TABLE lsy_system_message_user_role ADD CONSTRAINT rel_lsy_system_message_user_role_1 FOREIGN KEY (system_message_id) REFERENCES lsy_system_message (system_message_id)
go
ALTER TABLE lsy_system_message_user_role ADD CONSTRAINT rel_lsy_system_message_user_role_2 FOREIGN KEY (user_role_def_id) REFERENCES lsy_user_role_def (user_role_def_id)
go
ALTER TABLE lcu_contract_condition_special_bonus ADD CONSTRAINT rel_lcu_contract_condition_special_bonus_1 FOREIGN KEY (contract_condition_id) REFERENCES lcu_contract_condition (contract_condition_id)
go
ALTER TABLE dca_car_bonus_application_special_bonus ADD CONSTRAINT rel_dca_car_bonus_application_special_bonus_1 FOREIGN KEY (car_bonus_application_id) REFERENCES dca_car_bonus_application (car_bonus_application_id)
go
ALTER TABLE dca_car_bonus_application_special_bonus ADD CONSTRAINT rel_dca_car_bonus_application_special_bonus_2 FOREIGN KEY (contract_condition_special_bonus_id) REFERENCES lcu_contract_condition_special_bonus (contract_condition_special_bonus_id)
go
ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_8 FOREIGN KEY (special_bonus_export_log_id) REFERENCES dsy_external_system_log (external_system_log_id)
go

