/*
  Alter database objects

  (c) 2019 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dca_car_bonus_application DROP CONSTRAINT car_bonus_application_state_check
go

ALTER TABLE dca_car_bonus_application ADD CONSTRAINT car_bonus_application_state_check CHECK (application_state in ('A', 'I', 'E', 'R', 'F', 'T', 'L', 'P', 'C', 'D'))
go



CREATE TABLE dca_car_bonus_application_fault
(
 car_bonus_application_fault_id Int NOT NULL,
 car_bonus_application_id Int NOT NULL,
 application_fault_type Char(1) NOT NULL
        CONSTRAINT car_bonus_application_fault_type_check CHECK (application_fault_type in ('S', 'L', 'U', 'B')),
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dca_car_bonus_application_fault_1 ON dca_car_bonus_application_fault (car_bonus_application_id)
go

ALTER TABLE dca_car_bonus_application_fault ADD CONSTRAINT pk_dca_car_bonus_application_fault PRIMARY KEY (car_bonus_application_fault_id)
go

ALTER TABLE dca_car_bonus_application_fault ADD CONSTRAINT ak_dca_car_bonus_application_fault_1 UNIQUE (car_bonus_application_id,application_fault_type)
go

CREATE TRIGGER tiu_dca_car_bonus_application_fault
  ON dca_car_bonus_application_fault
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dca_car_bonus_application_fault SET change_date = CURRENT_TIMESTAMP FROM dca_car_bonus_application_fault as entity     INNER JOIN inserted as i ON entity.car_bonus_application_fault_id = i.car_bonus_application_fault_id END
go



CREATE TABLE esy_external_bank_product
(
 external_bank_product_id Int NOT NULL,
 mandant_id Int NOT NULL,
 bank_product_number Varchar(30) NOT NULL,
 bank_product_name Nvarchar(100) NOT NULL,
 dealer_number Varchar(10) NOT NULL,
 request_date Datetime2(3) NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_esy_external_bank_product_1 ON esy_external_bank_product (mandant_id)
go

ALTER TABLE esy_external_bank_product ADD CONSTRAINT pk_esy_external_bank_product PRIMARY KEY (external_bank_product_id)
go

ALTER TABLE esy_external_bank_product ADD CONSTRAINT ak_esy_external_bank_product_1 UNIQUE (mandant_id,bank_product_number)
go

CREATE TRIGGER tiu_esy_external_bank_product
  ON esy_external_bank_product
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE esy_external_bank_product SET change_date = CURRENT_TIMESTAMP FROM esy_external_bank_product as entity     INNER JOIN inserted as i ON entity.external_bank_product_id = i.external_bank_product_id END
go

ALTER TABLE dca_car_bonus_application_fault ADD CONSTRAINT rel_dca_car_bonus_application_fault_1 FOREIGN KEY (car_bonus_application_id) REFERENCES dca_car_bonus_application (car_bonus_application_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE esy_external_bank_product ADD CONSTRAINT rel_esy_external_bank_product_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
