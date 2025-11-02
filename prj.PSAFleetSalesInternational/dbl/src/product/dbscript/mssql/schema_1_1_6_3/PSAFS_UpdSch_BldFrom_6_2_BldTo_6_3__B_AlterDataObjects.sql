/*
  Alter database objects

  (c) 2018 Baader Computer, Roman Kunovsky

*/



ALTER TABLE lca_car_model ADD year Int NULL CONSTRAINT year_check_3 CHECK ((year >= 1900) and (year <= 2100) )
go

ALTER TABLE lca_car_model ADD car_model_description Nvarchar(max) NULL
go

 ALTER TABLE lca_car_model ADD active Bit NULL
 go

 ALTER TABLE lca_car_model ADD created_by Int NULL
 go

 ALTER TABLE lca_car_model ADD created_at Datetime2(3) NULL
 go

 ALTER TABLE lca_car_model ADD changed_by Int NULL
 go

 ALTER TABLE lca_car_model ADD changed_at Datetime2(3) NULL
 go
 
begin transaction
go


update lca_car_model
set active = 1;

commit
go

 ALTER TABLE lca_car_model ALTER COLUMN active Bit NOT NULL
 go



CREATE INDEX idx_lca_car_model_2 ON lca_car_model (created_by)
go

CREATE INDEX idx_lca_car_model_3 ON lca_car_model (changed_by)
go




ALTER TABLE lcu_contract_condition ADD car_model_set_id Int NULL
go

CREATE INDEX idx_lcu_contract_condition_2 ON lcu_contract_condition (car_model_set_id)
go



CREATE TABLE lca_car_model_attribute
(
 car_model_attribute_id Int NOT NULL,
 car_model_id Int NOT NULL,
 attribute_type Char(1) NOT NULL
        CONSTRAINT car_model_attribute_type_check CHECK (attribute_type in ('L', 'B', 'D', 'E', 'G', 'O', 'C', 'M', 'F', 'U')),
 included Bit NOT NULL,
 value Varchar(30) NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lca_car_model_attribute_1 ON lca_car_model_attribute (car_model_id)
go

ALTER TABLE lca_car_model_attribute ADD CONSTRAINT pk_lca_car_model_attribute PRIMARY KEY (car_model_attribute_id)
go

CREATE TRIGGER tiu_lca_car_model_attribute
  ON lca_car_model_attribute
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lca_car_model_attribute SET change_date = CURRENT_TIMESTAMP FROM lca_car_model_attribute as entity     INNER JOIN inserted as i ON entity.car_model_attribute_id = i.car_model_attribute_id END
go



CREATE TABLE lca_car_model_set
(
 car_model_set_id Int NOT NULL,
 mandant_id Int NOT NULL,
 year Int NOT NULL
        CONSTRAINT year_check_4 CHECK ((year >= 1900) and (year <= 2100) ),
 car_model_set_code Varchar(30) NOT NULL,
 car_model_set_name Nvarchar(100) NOT NULL,
 car_model_set_description Nvarchar(max) NULL,
 active Bit NOT NULL,
 created_by Int NOT NULL,
 created_at Datetime2(3) NOT NULL,
 changed_by Int NOT NULL,
 changed_at Datetime2(3) NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lca_car_model_set_1 ON lca_car_model_set (mandant_id)
go

CREATE INDEX idx_lca_car_model_set_2 ON lca_car_model_set (created_by)
go

CREATE INDEX idx_lca_car_model_set_3 ON lca_car_model_set (changed_by)
go

ALTER TABLE lca_car_model_set ADD CONSTRAINT pk_lca_car_model_set PRIMARY KEY (car_model_set_id)
go

ALTER TABLE lca_car_model_set ADD CONSTRAINT ak_lca_car_model_set_1 UNIQUE (mandant_id,year,car_model_set_code)
go

ALTER TABLE lca_car_model_set ADD CONSTRAINT ak_lca_car_model_set_2 UNIQUE (mandant_id,year,car_model_set_name)
go

CREATE TRIGGER tiu_lca_car_model_set
  ON lca_car_model_set
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lca_car_model_set SET change_date = CURRENT_TIMESTAMP FROM lca_car_model_set as entity     INNER JOIN inserted as i ON entity.car_model_set_id = i.car_model_set_id END
go



CREATE TABLE lca_car_model_set_item
(
 car_model_set_item_id Char(1) NOT NULL,
 car_model_set_id Int NOT NULL,
 car_model_id Int NOT NULL,
 sort_order Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lca_car_model_set_item_1 ON lca_car_model_set_item (car_model_set_id)
go

CREATE INDEX idx_lca_car_model_set_item_2 ON lca_car_model_set_item (car_model_id)
go

ALTER TABLE lca_car_model_set_item ADD CONSTRAINT pk_lca_car_model_set_item PRIMARY KEY (car_model_set_item_id)
go

ALTER TABLE lca_car_model_set_item ADD CONSTRAINT ak_lca_car_model_set_item_1 UNIQUE (car_model_set_id,car_model_id)
go


ALTER TABLE lca_car_model_set_item ADD CONSTRAINT ak_lca_car_model_set_item_2 UNIQUE (car_model_set_id,sort_order)
go

CREATE TRIGGER tiu_lca_car_model_set_item
  ON lca_car_model_set_item
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lca_car_model_set_item SET change_date = CURRENT_TIMESTAMP FROM lca_car_model_set_item as entity     INNER JOIN inserted as i ON entity.car_model_set_item_id = i.car_model_set_item_id END
go



CREATE TABLE dca_car_model_number_sequence
(
 car_model_number_sequence_id Int NOT NULL,
 mandant_id Int NOT NULL,
 year Int NOT NULL
        CONSTRAINT year_check_5 CHECK ((year >= 1900) and (year <= 2100) ),
 next_car_model_number Int NOT NULL,
 next_car_model_set_number Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dca_car_model_number_sequence_1 ON dca_car_model_number_sequence (mandant_id)
go

ALTER TABLE dca_car_model_number_sequence ADD CONSTRAINT pk_dca_car_model_number_sequence PRIMARY KEY (car_model_number_sequence_id)
go

ALTER TABLE dca_car_model_number_sequence ADD CONSTRAINT ak_dca_car_model_number_sequence_1 UNIQUE (mandant_id,year)
go

CREATE TRIGGER tiu_dca_car_model_number_sequence
  ON dca_car_model_number_sequence
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dca_car_model_number_sequence SET change_date = CURRENT_TIMESTAMP FROM dca_car_model_number_sequence as entity     INNER JOIN inserted as i ON entity.car_model_number_sequence_id = i.car_model_number_sequence_id END
go



ALTER TABLE lca_car_model_attribute ADD CONSTRAINT rel_lca_car_model_attribute_1 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE lca_car_model ADD CONSTRAINT rel_lca_car_model_2 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE lca_car_model ADD CONSTRAINT rel_lca_car_model_3 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE lca_car_model_set ADD CONSTRAINT rel_lca_car_model_set_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE lca_car_model_set ADD CONSTRAINT rel_lca_car_model_set_2 FOREIGN KEY (created_by) REFERENCES dsy_user (user_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE lca_car_model_set ADD CONSTRAINT rel_lca_car_model_set_3 FOREIGN KEY (changed_by) REFERENCES dsy_user (user_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE lca_car_model_set_item ADD CONSTRAINT rel_lca_car_model_set_item_1 FOREIGN KEY (car_model_set_id) REFERENCES lca_car_model_set (car_model_set_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE lca_car_model_set_item ADD CONSTRAINT rel_lca_car_model_set_item_2 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE lcu_contract_condition ADD CONSTRAINT rel_lcu_contract_condition_2 FOREIGN KEY (car_model_set_id) REFERENCES lca_car_model_set (car_model_set_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE dca_car_model_number_sequence ADD CONSTRAINT rel_dca_car_model_number_sequence_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
