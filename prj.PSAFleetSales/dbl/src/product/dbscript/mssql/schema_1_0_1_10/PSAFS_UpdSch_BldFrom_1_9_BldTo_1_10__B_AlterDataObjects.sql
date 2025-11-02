/*
  Alter database objects

  (c) 2013 Baader Computer, Roman Kunovsky

*/

DROP INDEX idx_lcu_customer_6 ON dcu_customer
go


ALTER TABLE dcu_customer ADD customer_branch_id Int NULL
go

ALTER TABLE dcu_customer ADD employee_count Int NULL
go

ALTER TABLE dcu_customer ADD employee_count_changed_at Datetime2(3) NULL
go

ALTER TABLE dcu_customer ADD private_vehicle_lifetime Int NULL
go

ALTER TABLE dcu_customer ADD annual_private_vehicle_mileage Int NULL
go

ALTER TABLE dcu_customer ADD commercial_vehicle_lifetime Int NULL
go

ALTER TABLE dcu_customer ADD annual_commercial_vehicle_mileage Int NULL
go

ALTER TABLE dcu_customer ADD vehicle_annual_demand Int NULL
go

ALTER TABLE dcu_customer ADD vehicle_annual_demand_for_mandant Int NULL
go

ALTER TABLE dcu_customer ADD financing_type_id Int NULL
go

ALTER TABLE dcu_customer ADD financing_provider_id Int NULL
go


CREATE INDEX idx_dcu_customer_6 ON dcu_customer (customer_classification_id)
go

CREATE INDEX idx_dcu_customer_7 ON dcu_customer (customer_branch_id)
go

CREATE INDEX idx_dcu_customer_8 ON dcu_customer (financing_type_id)
go

CREATE INDEX idx_dcu_customer_9 ON dcu_customer (financing_provider_id)
go




CREATE TABLE lcu_customer_branch
(
 customer_branch_id Int NOT NULL,
 customer_branch_group_id Int NOT NULL,
 customer_branch_code Varchar(30) NOT NULL,
 customer_branch_name Nvarchar(50) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lcu_customer_branch_1 ON lcu_customer_branch (customer_branch_group_id)
go

ALTER TABLE lcu_customer_branch ADD CONSTRAINT pk_lcu_customer_branch PRIMARY KEY (customer_branch_id)
go

ALTER TABLE lcu_customer_branch ADD CONSTRAINT ak_lcu_customer_branch_1 UNIQUE (customer_branch_group_id,customer_branch_code)
go



CREATE TABLE lcu_customer_branch_group
(
 customer_branch_group_id Int NOT NULL,
 mandant_id Int NOT NULL,
 customer_branch_group_code Varchar(30) NOT NULL,
 customer_branch_group_name Nvarchar(50) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lcu_customer_branch_group_1 ON lcu_customer_branch_group (mandant_id)
go

ALTER TABLE lcu_customer_branch_group ADD CONSTRAINT pk_lcu_customer_branch_group PRIMARY KEY (customer_branch_group_id)
go

ALTER TABLE lcu_customer_branch_group ADD CONSTRAINT ak_lcu_customer_branch_group_1 UNIQUE (mandant_id,customer_branch_group_code)
go



CREATE TABLE lsy_financing_type
(
 financing_type_id Int NOT NULL,
 financing_type_code Varchar(30) NOT NULL,
 financing_type_name Nvarchar(50) NOT NULL,
 is_financing_provider_necessary Bit NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

ALTER TABLE lsy_financing_type ADD CONSTRAINT pk_lsy_financing_type PRIMARY KEY (financing_type_id)
go

ALTER TABLE lsy_financing_type ADD CONSTRAINT ak_lsy_financing_type_1 UNIQUE (financing_type_code)
go



CREATE TABLE lsy_financing_provider
(
 financing_provider_id Int NOT NULL,
 financing_provider_name Nvarchar(100) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

ALTER TABLE lsy_financing_provider ADD CONSTRAINT pk_lsy_financing_provider PRIMARY KEY (financing_provider_id)
go

ALTER TABLE lsy_financing_provider ADD CONSTRAINT ak_lsy_financing_provider_1 UNIQUE (financing_provider_name)
go



CREATE TABLE lca_vehicle_segment
(
 vehicle_segment_id Int NOT NULL,
 mandant_id Int NOT NULL,
 vehicle_segment_code Varchar(30) NOT NULL,
 vehicle_segment_name Nvarchar(50) NOT NULL,
 vehicle_segment_description Nvarchar(100) NULL, 
 active Bit NOT NULL,
 is_estimated_total Bit NOT NULL,
 sort_order Int NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lca_vehicle_segment_1 ON lca_vehicle_segment (mandant_id)
go

ALTER TABLE lca_vehicle_segment ADD CONSTRAINT pk_lca_vehicle_segment PRIMARY KEY (vehicle_segment_id)
go

ALTER TABLE lca_vehicle_segment ADD CONSTRAINT ak_lca_vehicle_segment_1 UNIQUE (mandant_id,vehicle_segment_code)
go

ALTER TABLE lca_vehicle_segment ADD CONSTRAINT ak_lca_vehicle_segment_2 UNIQUE (mandant_id,sort_order)
go



CREATE TABLE dcu_customer_vehicle_segment
(
 customer_vehicle_segment_id Int NOT NULL,
 customer_id Int NOT NULL,
 vehicle_segment_id Int NOT NULL,
 total_vehicle_count Int NULL,
 mandant_vehicle_count Int NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dcu_customer_vehicle_segment_1 ON dcu_customer_vehicle_segment (customer_id)
go

CREATE INDEX idx_dcu_customer_vehicle_segment_2 ON dcu_customer_vehicle_segment (vehicle_segment_id)
go

ALTER TABLE dcu_customer_vehicle_segment ADD CONSTRAINT pk_dcu_customer_vehicle_segment PRIMARY KEY (customer_vehicle_segment_id)
go

ALTER TABLE dcu_customer_vehicle_segment ADD CONSTRAINT ak_dcu_customer_vehicle_segment_1 UNIQUE (customer_id,vehicle_segment_id)
go



ALTER TABLE lcu_customer_branch_group ADD CONSTRAINT rel_lcu_customer_branch_group_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
ALTER TABLE lcu_customer_branch ADD CONSTRAINT rel_lcu_customer_branch_1 FOREIGN KEY (customer_branch_group_id) REFERENCES lcu_customer_branch_group (customer_branch_group_id)
go
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_7 FOREIGN KEY (customer_branch_id) REFERENCES lcu_customer_branch (customer_branch_id)
go
ALTER TABLE dcu_customer ADD CONSTRAINT rel_lcu_customer_8 FOREIGN KEY (financing_type_id) REFERENCES lsy_financing_type (financing_type_id)
go
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_9 FOREIGN KEY (financing_provider_id) REFERENCES lsy_financing_provider (financing_provider_id)
go
ALTER TABLE lca_vehicle_segment ADD CONSTRAINT rel_lca_vehicle_segment_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
ALTER TABLE dcu_customer_vehicle_segment ADD CONSTRAINT rel_dcu_customer_vehicle_segment_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id)
go
ALTER TABLE dcu_customer_vehicle_segment ADD CONSTRAINT rel_dcu_customer_vehicle_segment_2 FOREIGN KEY (vehicle_segment_id) REFERENCES lca_vehicle_segment (vehicle_segment_id)
go

