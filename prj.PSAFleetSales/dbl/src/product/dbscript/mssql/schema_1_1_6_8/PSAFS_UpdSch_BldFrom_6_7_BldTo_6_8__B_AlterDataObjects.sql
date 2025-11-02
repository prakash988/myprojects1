/*
  Alter database objects

  (c) 2018 Baader Computer, Roman Kunovsky

*/



ALTER TABLE lca_car_model ADD lcdv_code Varchar(16) NULL
go

ALTER TABLE lca_car_model ADD is_specific_car_model Bit NULL
go

begin transaction
go

update lca_car_model
set is_specific_car_model = 0;

commit
go

ALTER TABLE lca_car_model ALTER COLUMN is_specific_car_model Bit NOT NULL
go

ALTER TABLE lca_car_model ADD CONSTRAINT check_lca_car_model_1 CHECK ((is_specific_car_model = 0 and lcdv_code is null) or
(is_specific_car_model = 1 and lcdv_code is not null))
go



ALTER TABLE lca_car_model_set ADD car_model_set_type Char(1) NULL CONSTRAINT car_model_set_type_check CHECK (car_model_set_type in ('S', 'M'))
go

begin transaction
go

update lca_car_model_set
set car_model_set_type = 'M';

commit
go

ALTER TABLE lca_car_model_set ALTER COLUMN car_model_set_type Char(1) NOT NULL
go




CREATE TABLE eca_external_car_model_version
(
 external_car_model_version_id Int NOT NULL,
 mandant_id Int NOT NULL,
 lcdv_code Varchar(16) NOT NULL,
 car_line_code Varchar(4) NOT NULL,
 car_body_code Varchar(2) NOT NULL,
 car_design_code Varchar(1) NOT NULL,
 car_engine_code Varchar(2) NOT NULL,
 car_gear_box_code Varchar(1) NOT NULL,
 car_country_code Varchar(2) NOT NULL,
 car_customer_segment_code Varchar(2) NOT NULL,
 car_model_year_code Varchar(1) NOT NULL,
 car_model_year_version_code Varchar(1) NOT NULL,
 car_model_year_name Varchar(30) NOT NULL,
 car_utilization_code Varchar(2) NOT NULL,
 car_fuel_code Varchar(3) NOT NULL,
 car_tax_code Varchar(2) NOT NULL,
 car_model_version_name Nvarchar(100) NOT NULL,
 state Char(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check CHECK (state in ('0', '1', '2', '3')),
 sort_order Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_eca_external_car_model_version_1 ON eca_external_car_model_version (mandant_id)
go

ALTER TABLE eca_external_car_model_version ADD CONSTRAINT pk_eca_external_car_model_version PRIMARY KEY (external_car_model_version_id)
go

ALTER TABLE eca_external_car_model_version ADD CONSTRAINT ak_eca_external_car_model_version_1 UNIQUE (mandant_id,lcdv_code)
go

CREATE TRIGGER tiu_eca_external_car_model_version
  ON eca_external_car_model_version
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE eca_external_car_model_version SET change_date = CURRENT_TIMESTAMP FROM eca_external_car_model_version as entity     INNER JOIN inserted as i ON entity.external_car_model_version_id = i.external_car_model_version_id END
go



CREATE TABLE eca_external_car_line
(
 external_car_line_id Int NOT NULL,
 mandant_id Int NOT NULL,
 car_line_code Varchar(4) NOT NULL,
 car_line_name Nvarchar(50) NOT NULL,
 state Char(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check_2 CHECK (state in ('0', '1', '2', '3')),
 sort_order Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_eca_external_car_line_1 ON eca_external_car_line (mandant_id)
go

ALTER TABLE eca_external_car_line ADD CONSTRAINT pk_eca_external_car_line PRIMARY KEY (external_car_line_id)
go

ALTER TABLE eca_external_car_line ADD CONSTRAINT ak_eca_external_car_line_1 UNIQUE (mandant_id,car_line_code)
go

CREATE TRIGGER tiu_eca_external_car_line
  ON eca_external_car_line
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE eca_external_car_line SET change_date = CURRENT_TIMESTAMP FROM eca_external_car_line as entity     INNER JOIN inserted as i ON entity.external_car_line_id = i.external_car_line_id END
go



CREATE TABLE eca_external_car_body
(
 external_car_body_id Int NOT NULL,
 external_car_line_id Int NOT NULL,
 car_body_code Varchar(2) NOT NULL,
 car_body_name Nvarchar(50) NOT NULL,
 state Char(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check_3 CHECK (state in ('0', '1', '2', '3')),
 sort_order Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_eca_external_car_body_1 ON eca_external_car_body (external_car_line_id)
go

ALTER TABLE eca_external_car_body ADD CONSTRAINT pk_eca_external_car_body PRIMARY KEY (external_car_body_id)
go

ALTER TABLE eca_external_car_body ADD CONSTRAINT ak_eca_external_car_body_1 UNIQUE (external_car_line_id,car_body_code)
go

CREATE TRIGGER tiu_eca_external_car_body
  ON eca_external_car_body
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE eca_external_car_body SET change_date = CURRENT_TIMESTAMP FROM eca_external_car_body as entity     INNER JOIN inserted as i ON entity.external_car_body_id = i.external_car_body_id END
go



CREATE TABLE eca_external_car_design
(
 external_car_design_id Int NOT NULL,
 external_car_line_id Int NOT NULL,
 car_design_code Varchar(1) NOT NULL,
 car_design_name Nvarchar(50) NOT NULL,
 state Char(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check_4 CHECK (state in ('0', '1', '2', '3')),
 sort_order Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_eca_external_car_design_1 ON eca_external_car_design (external_car_line_id)
go

ALTER TABLE eca_external_car_design ADD CONSTRAINT pk_eca_external_car_design PRIMARY KEY (external_car_design_id)
go

ALTER TABLE eca_external_car_design ADD CONSTRAINT ak_eca_external_car_design_1 UNIQUE (external_car_line_id,car_design_code)
go

CREATE TRIGGER tiu_eca_external_car_design
  ON eca_external_car_design
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE eca_external_car_design SET change_date = CURRENT_TIMESTAMP FROM eca_external_car_design as entity     INNER JOIN inserted as i ON entity.external_car_design_id = i.external_car_design_id END
go



CREATE TABLE eca_external_car_engine
(
 external_car_engine_id Int NOT NULL,
 external_car_line_id Int NOT NULL,
 car_engine_code Varchar(2) NOT NULL,
 car_engine_name Nvarchar(50) NOT NULL,
 state Char(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check_5 CHECK (state in ('0', '1', '2', '3')),
 sort_order Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_eca_external_car_engine_1 ON eca_external_car_engine (external_car_line_id)
go

ALTER TABLE eca_external_car_engine ADD CONSTRAINT pk_eca_external_car_engine PRIMARY KEY (external_car_engine_id)
go

ALTER TABLE eca_external_car_engine ADD CONSTRAINT ak_eca_external_car_engine_1 UNIQUE (external_car_line_id,car_engine_code)
go

CREATE TRIGGER tiu_eca_external_car_engine
  ON eca_external_car_engine
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE eca_external_car_engine SET change_date = CURRENT_TIMESTAMP FROM eca_external_car_engine as entity     INNER JOIN inserted as i ON entity.external_car_engine_id = i.external_car_engine_id END
go



CREATE TABLE eca_external_car_gear_box
(
 external_car_gear_box_id Int NOT NULL,
 external_car_line_id Int NOT NULL,
 car_gear_box_code Varchar(1) NOT NULL,
 car_gear_box_name Nvarchar(50) NOT NULL,
 state Char(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check_6 CHECK (state in ('0', '1', '2', '3')),
 sort_order Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_eca_external_car_gear_box_1 ON eca_external_car_gear_box (external_car_line_id)
go

ALTER TABLE eca_external_car_gear_box ADD CONSTRAINT pk_eca_external_car_gear_box PRIMARY KEY (external_car_gear_box_id)
go

ALTER TABLE eca_external_car_gear_box ADD CONSTRAINT ak_eca_external_car_gear_box_1 UNIQUE (external_car_line_id,car_gear_box_code)
go

CREATE TRIGGER tiu_eca_external_car_gear_box
  ON eca_external_car_gear_box
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE eca_external_car_gear_box SET change_date = CURRENT_TIMESTAMP FROM eca_external_car_gear_box as entity     INNER JOIN inserted as i ON entity.external_car_gear_box_id = i.external_car_gear_box_id END
go



CREATE TABLE eca_external_car_country
(
 external_car_country_id Int NOT NULL,
 external_car_line_id Int NOT NULL,
 car_country_code Varchar(2) NOT NULL,
 car_country_name Nvarchar(50) NOT NULL,
 state Char(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check_7 CHECK (state in ('0', '1', '2', '3')),
 sort_order Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_eca_external_car_country_1 ON eca_external_car_country (external_car_line_id)
go

ALTER TABLE eca_external_car_country ADD CONSTRAINT pk_eca_external_car_country PRIMARY KEY (external_car_country_id)
go

ALTER TABLE eca_external_car_country ADD CONSTRAINT ak_eca_external_car_country_1 UNIQUE (external_car_line_id,car_country_code)
go

CREATE TRIGGER tiu_eca_external_car_country
  ON eca_external_car_country
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE eca_external_car_country SET change_date = CURRENT_TIMESTAMP FROM eca_external_car_country as entity     INNER JOIN inserted as i ON entity.external_car_country_id = i.external_car_country_id END
go



CREATE TABLE eca_external_car_customer_segment
(
 external_car_customer_segment_id Int NOT NULL,
 external_car_line_id Int NOT NULL,
 car_customer_segment_code Varchar(2) NOT NULL,
 car_customer_segment_name Nvarchar(50) NOT NULL,
 state Char(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check_8 CHECK (state in ('0', '1', '2', '3')),
 sort_order Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_eca_external_car_customer_segment_1 ON eca_external_car_customer_segment (external_car_line_id)
go

ALTER TABLE eca_external_car_customer_segment ADD CONSTRAINT pk_eca_external_car_customer_segment PRIMARY KEY (external_car_customer_segment_id)
go

ALTER TABLE eca_external_car_customer_segment ADD CONSTRAINT ak_eca_external_car_customer_segment_1 UNIQUE (external_car_line_id,car_customer_segment_code)
go

CREATE TRIGGER tiu_eca_external_car_customer_segment
  ON eca_external_car_customer_segment
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE eca_external_car_customer_segment SET change_date = CURRENT_TIMESTAMP FROM eca_external_car_customer_segment as entity     INNER JOIN inserted as i ON entity.external_car_customer_segment_id = i.external_car_customer_segment_id END
go



CREATE TABLE eca_external_car_fuel
(
 external_car_fuel_id Int NOT NULL,
 mandant_id Int NOT NULL,
 car_fuel_code Varchar(3) NOT NULL,
 car_fuel_name Nvarchar(50) NOT NULL,
 state Char(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check_9 CHECK (state in ('0', '1', '2', '3')),
 sort_order Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_eca_external_car_fuel_1 ON eca_external_car_fuel (mandant_id)
go

ALTER TABLE eca_external_car_fuel ADD CONSTRAINT pk_eca_external_car_fuel PRIMARY KEY (external_car_fuel_id)
go

ALTER TABLE eca_external_car_fuel ADD CONSTRAINT ak_eca_external_car_fuel_1 UNIQUE (mandant_id,car_fuel_code)
go

CREATE TRIGGER tiu_eca_external_car_fuel
  ON eca_external_car_fuel
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE eca_external_car_fuel SET change_date = CURRENT_TIMESTAMP FROM eca_external_car_fuel as entity     INNER JOIN inserted as i ON entity.external_car_fuel_id = i.external_car_fuel_id END
go



CREATE TABLE eca_external_car_tax
(
 external_car_tax_id Int NOT NULL,
 mandant_id Int NOT NULL,
 car_tax_code Varchar(2) NOT NULL,
 car_tax_name Nvarchar(50) NOT NULL,
 state Char(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check_10 CHECK (state in ('0', '1', '2', '3')),
 sort_order Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_eca_external_car_tax_1 ON eca_external_car_tax (mandant_id)
go

ALTER TABLE eca_external_car_tax ADD CONSTRAINT pk_eca_external_car_tax PRIMARY KEY (external_car_tax_id)
go

ALTER TABLE eca_external_car_tax ADD CONSTRAINT ak_eca_external_car_tax_1 UNIQUE (mandant_id,car_tax_code)
go

CREATE TRIGGER tiu_eca_external_car_tax
  ON eca_external_car_tax
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE eca_external_car_tax SET change_date = CURRENT_TIMESTAMP FROM eca_external_car_tax as entity     INNER JOIN inserted as i ON entity.external_car_tax_id = i.external_car_tax_id END
go



CREATE TABLE eca_external_car_utilization
(
 external_car_utilization_id Int NOT NULL,
 mandant_id Int NOT NULL,
 car_utilization_code Varchar(2) NOT NULL,
 car_utilization_name Nvarchar(50) NOT NULL,
 state Char(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check_11 CHECK (state in ('0', '1', '2', '3')),
 sort_order Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_eca_external_car_utilization_1 ON eca_external_car_utilization (mandant_id)
go

ALTER TABLE eca_external_car_utilization ADD CONSTRAINT pk_eca_external_car_utilization PRIMARY KEY (external_car_utilization_id)
go

ALTER TABLE eca_external_car_utilization ADD CONSTRAINT ak_eca_external_car_utilization_1 UNIQUE (mandant_id,car_utilization_code)
go

CREATE TRIGGER tiu_eca_external_car_utilization
  ON eca_external_car_utilization
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE eca_external_car_utilization SET change_date = CURRENT_TIMESTAMP FROM eca_external_car_utilization as entity     INNER JOIN inserted as i ON entity.external_car_utilization_id = i.external_car_utilization_id END
go



CREATE TABLE eca_external_car_property
(
 external_car_property_id Int NOT NULL,
 mandant_id Int NOT NULL,
 car_property_code Varchar(30) NOT NULL,
 car_property_name Nvarchar(500) NOT NULL,
 state Char(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check_12 CHECK (state in ('0', '1', '2', '3')),
 sort_order Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go


go

CREATE INDEX idx_eca_external_car_property_1 ON eca_external_car_property (mandant_id)
go

ALTER TABLE eca_external_car_property ADD CONSTRAINT pk_eca_external_car_property PRIMARY KEY (external_car_property_id)
go

ALTER TABLE eca_external_car_property ADD CONSTRAINT ak_eca_external_car_property_1 UNIQUE (mandant_id,car_property_code)
go

CREATE TRIGGER tiu_eca_external_car_property
  ON eca_external_car_property
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE eca_external_car_property SET change_date = CURRENT_TIMESTAMP FROM eca_external_car_property as entity     INNER JOIN inserted as i ON entity.external_car_property_id = i.external_car_property_id END
go



CREATE TABLE eca_external_car_property_type
(
 external_car_property_type_id Int NOT NULL,
 external_car_property_id Int NOT NULL,
 car_property_type_code Varchar(30) NOT NULL,
 car_property_type_name Nvarchar(500) NOT NULL,
 state Char(1) NOT NULL
        CONSTRAINT car_model_attribute_state_check_13 CHECK (state in ('0', '1', '2', '3')),
 sort_order Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_eca_external_car_property_type_1 ON eca_external_car_property_type (external_car_property_id)
go

ALTER TABLE eca_external_car_property_type ADD CONSTRAINT pk_eca_external_car_property_type PRIMARY KEY (external_car_property_type_id)
go

ALTER TABLE eca_external_car_property_type ADD CONSTRAINT ak_eca_external_car_property_type_1 UNIQUE (external_car_property_id,car_property_type_code)
go

CREATE TRIGGER tiu_eca_external_car_property_type
  ON eca_external_car_property_type
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE eca_external_car_property_type SET change_date = CURRENT_TIMESTAMP FROM eca_external_car_property_type as entity     INNER JOIN inserted as i ON entity.external_car_property_type_id = i.external_car_property_type_id END
go



CREATE TABLE eca_external_car_model_property_value
(
 external_car_model_property_value_id Int NOT NULL,
 external_car_model_version_id Int NOT NULL,
 external_car_property_type_id Int NOT NULL,
 property_value Nvarchar(500) NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_eca_external_car_model_property_value_1 ON eca_external_car_model_property_value (external_car_model_version_id)
go

CREATE INDEX idx_eca_external_car_model_property_value_2 ON eca_external_car_model_property_value (external_car_property_type_id)
go

ALTER TABLE eca_external_car_model_property_value ADD CONSTRAINT pk_eca_external_car_model_property_value PRIMARY KEY (external_car_model_property_value_id)
go

ALTER TABLE eca_external_car_model_property_value ADD CONSTRAINT ak_eca_external_car_model_property_value_1 UNIQUE (external_car_model_version_id,external_car_property_type_id)
go

CREATE TRIGGER tiu_eca_external_car_model_property_value
  ON eca_external_car_model_property_value
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE eca_external_car_model_property_value SET change_date = CURRENT_TIMESTAMP FROM eca_external_car_model_property_value as entity     INNER JOIN inserted as i ON entity.external_car_model_property_value_id = i.external_car_model_property_value_id END
go


ALTER TABLE eca_external_car_model_version ADD CONSTRAINT rel_eca_external_car_model_version_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE eca_external_car_line ADD CONSTRAINT rel_eca_external_car_line_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE eca_external_car_body ADD CONSTRAINT rel_eca_external_car_body_1 FOREIGN KEY (external_car_line_id) REFERENCES eca_external_car_line (external_car_line_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE eca_external_car_design ADD CONSTRAINT rel_eca_external_car_design_1 FOREIGN KEY (external_car_line_id) REFERENCES eca_external_car_line (external_car_line_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE eca_external_car_engine ADD CONSTRAINT rel_eca_external_car_engine_1 FOREIGN KEY (external_car_line_id) REFERENCES eca_external_car_line (external_car_line_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE eca_external_car_gear_box ADD CONSTRAINT rel_eca_external_car_gear_box_1 FOREIGN KEY (external_car_line_id) REFERENCES eca_external_car_line (external_car_line_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE eca_external_car_country ADD CONSTRAINT rel_eca_external_car_country_1 FOREIGN KEY (external_car_line_id) REFERENCES eca_external_car_line (external_car_line_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE eca_external_car_customer_segment ADD CONSTRAINT rel_eca_external_car_customer_segment_1 FOREIGN KEY (external_car_line_id) REFERENCES eca_external_car_line (external_car_line_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE eca_external_car_fuel ADD CONSTRAINT rel_eca_external_car_fuel_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE eca_external_car_tax ADD CONSTRAINT rel_eca_external_car_tax_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE eca_external_car_utilization ADD CONSTRAINT rel_eca_external_car_utilization_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE eca_external_car_property ADD CONSTRAINT rel_eca_external_car_property_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE eca_external_car_property_type ADD CONSTRAINT rel_eca_external_car_property_type_1 FOREIGN KEY (external_car_property_id) REFERENCES eca_external_car_property (external_car_property_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE eca_external_car_model_property_value ADD CONSTRAINT rel_eca_external_car_model_property_value_1 FOREIGN KEY (external_car_model_version_id) REFERENCES eca_external_car_model_version (external_car_model_version_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE eca_external_car_model_property_value ADD CONSTRAINT rel_eca_external_car_model_property_value_2 FOREIGN KEY (external_car_property_type_id) REFERENCES eca_external_car_property_type (external_car_property_type_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

