/*
  Alter database objects

  (c) 2013 Baader Computer, Roman Kunovsky

*/


/* dsy_user_sales_area */

ALTER TABLE dsy_user_sales_area ADD responsible Bit NOT NULL;
go

ALTER TABLE dsy_user_sales_area DROP CONSTRAINT ak_dsy_user_sales_area_1;
go

ALTER TABLE dsy_user_sales_area ADD CONSTRAINT ak_dsy_user_sales_area_1 UNIQUE (user_id,sales_area_id,mandant_id,responsible)
go


/* dsy_dealer */

ALTER TABLE dsy_dealer ADD used_car_dealer_type_id Int NULL;
go

ALTER TABLE dsy_dealer ADD comment Nvarchar(max) NULL;
go

CREATE INDEX idx_dsy_dealer_4 ON dsy_dealer (used_car_dealer_type_id)
go


/* lsy_used_car_dealer_type */

CREATE TABLE lsy_used_car_dealer_type
(
 used_car_dealer_type_id Int NOT NULL,
 used_car_dealer_type_code Varchar(30) NOT NULL,
 used_car_dealer_type_name Nvarchar(50) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

ALTER TABLE lsy_used_car_dealer_type ADD CONSTRAINT pk_lsy_used_car_dealer_type PRIMARY KEY (used_car_dealer_type_id)
go


/* dsy_business_salesman */

CREATE TABLE dsy_business_salesman
(
 business_salesman_id Int NOT NULL,
 valid_since Datetime2(3) NULL,
 valid_until Datetime2(3) NULL,
 funding_dvm Bit NOT NULL,
 funding_b1 Bit NOT NULL,
 funding_b2 Bit NOT NULL,
 comment Nvarchar(max) NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

ALTER TABLE dsy_business_salesman ADD CONSTRAINT pk_dsy_business_salesman PRIMARY KEY (business_salesman_id)
go


/* dcu_customer */

CREATE TABLE dcu_customer
(
 customer_id Int NOT NULL,
 dealer_id Int NOT NULL,
 responsible_dealer_person_id Int NULL,
 preferred_sales_area_id Int NULL,
 business_customer_number Varchar(10) NULL,
 customer_name Nvarchar(100) NOT NULL,
 street Nvarchar(50) NULL,
 street_number Varchar(10) NULL,
 city Nvarchar(50) NULL,
 zip Varchar(10) NULL,
 country_id Int NOT NULL,
 phone Varchar(20) NULL,
 phone2 Varchar(20) NULL,
 fax Varchar(20) NULL,
 mobile Varchar(20) NULL,
 email Varchar(100) NULL,
 www Varchar(200) NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dcu_customer_1 ON dcu_customer (dealer_id)
go

CREATE INDEX idx_dcu_customer_2 ON dcu_customer (responsible_dealer_person_id)
go

CREATE INDEX idx_dcu_customer_3 ON dcu_customer (country_id)
go

CREATE INDEX idx_dcu_customer_4 ON dcu_customer (preferred_sales_area_id)
go

ALTER TABLE dcu_customer ADD CONSTRAINT pk_dcu_customer PRIMARY KEY (customer_id)
go


/* lsy_country */

CREATE TABLE lsy_country
(
 country_id Int NOT NULL,
 country_code Varchar(30) NOT NULL,
 country_name Nvarchar(50) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

ALTER TABLE lsy_country ADD CONSTRAINT pk_lsy_country PRIMARY KEY (country_id)
go

ALTER TABLE lsy_country ADD CONSTRAINT ak_lsy_country_1 UNIQUE (country_code)
go





ALTER TABLE dre_resource_data ALTER COLUMN text_resource_data Nvarchar(max) NULL
go


ALTER TABLE dre_document ALTER COLUMN comment Nvarchar(max) NULL
go


ALTER TABLE dsy_news ALTER COLUMN description Nvarchar(max) NOT NULL
go

ALTER TABLE dsy_email ALTER COLUMN body Nvarchar(max) NOT NULL
go




ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_4 FOREIGN KEY (used_car_dealer_type_id) REFERENCES lsy_used_car_dealer_type (used_car_dealer_type_id)
go
ALTER TABLE dsy_business_salesman ADD CONSTRAINT rel_dsy_business_salesman_1 FOREIGN KEY (business_salesman_id) REFERENCES dsy_dealer_person (dealer_person_id)
go
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_1 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id)
go
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_2 FOREIGN KEY (responsible_dealer_person_id) REFERENCES dsy_dealer_person (dealer_person_id)
go
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_3 FOREIGN KEY (country_id) REFERENCES lsy_country (country_id)
go
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_4 FOREIGN KEY (preferred_sales_area_id) REFERENCES lsy_sales_area (sales_area_id)
go