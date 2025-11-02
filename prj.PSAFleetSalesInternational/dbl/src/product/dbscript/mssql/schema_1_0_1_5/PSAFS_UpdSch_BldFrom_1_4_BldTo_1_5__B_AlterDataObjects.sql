/*
  Alter database objects

  (c) 2013 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dcu_customer_person DROP CONSTRAINT rel_dcu_customer_person_4
go

ALTER TABLE dcu_customer_person DROP CONSTRAINT rel_dcu_customer_person_3
go

DROP INDEX idx_dcu_customer_person_4 ON dcu_customer_person
go

DROP INDEX idx_dcu_customer_person_3 ON dcu_customer_person
go



ALTER TABLE dcu_customer DROP CONSTRAINT rel_dcu_customer_3
go

ALTER TABLE dcu_customer DROP CONSTRAINT rel_dcu_customer_4
go

DROP INDEX idx_dcu_customer_4 ON dcu_customer
go

DROP INDEX idx_dcu_customer_3 ON dcu_customer
go



ALTER TABLE lsy_country DROP CONSTRAINT ak_lsy_country_1
go

ALTER TABLE lsy_country DROP CONSTRAINT pk_lsy_country
go

DROP TABLE lsy_country
go


ALTER TABLE dsy_business_salesman DROP CONSTRAINT rel_dsy_business_salesman_1
go

ALTER TABLE dsy_business_salesman DROP CONSTRAINT pk_dsy_business_salesman
go

DROP TABLE dsy_business_salesman
go



ALTER TABLE dcu_customer_person ADD title Nvarchar(50) NULL;
go
 
ALTER TABLE dcu_customer_person ADD birthday Date NULL;
go

ALTER TABLE dcu_customer_person ADD comment Nvarchar(max) NULL;
go

ALTER TABLE dcu_customer_person ADD last_consent_to_personal_data_processing_id Int NULL;
go

ALTER TABLE dcu_customer_person DROP COLUMN fax;
go

ALTER TABLE dcu_customer_person DROP COLUMN country_id;
go


CREATE INDEX idx_dcu_customer_person_3 ON dcu_customer_person (job_id)
go

CREATE INDEX idx_dcu_customer_person_4 ON dcu_customer_person (last_consent_to_personal_data_processing_id)
go



ALTER TABLE dcu_customer ADD customer_type Char(1) NULL
go

ALTER TABLE dcu_customer ADD customer_buy_phase_state Char(1) NULL
go

ALTER TABLE dcu_customer ADD customer_origin_id Int NULL
go

ALTER TABLE dcu_customer ADD master_customer_id Int NULL
go

ALTER TABLE dcu_customer ADD external_customer_ident Varchar(30) NULL
go

ALTER TABLE dcu_customer DROP COLUMN country_id
go

ALTER TABLE dcu_customer DROP COLUMN phone2
go

ALTER TABLE dcu_customer DROP COLUMN mobile
go

ALTER TABLE dcu_customer ADD CONSTRAINT customer_type_check CHECK (customer_type in ('C', 'P', 'F', 'E'))
go
ALTER TABLE dcu_customer ADD CONSTRAINT customer_buy_phase_state_check CHECK (customer_buy_phase_state in ('U', 'F', 'C', 'W', 'H'))
go

begin transaction;

update dcu_customer
set customer_type = 'C', customer_buy_phase_state = 'F';


commit;


ALTER TABLE dcu_customer ALTER COLUMN customer_type Char(1) NOT NULL
go

ALTER TABLE dcu_customer ALTER COLUMN customer_buy_phase_state Char(1) NOT NULL
go



CREATE INDEX idx_dcu_customer_3 ON dcu_customer (preferred_sales_area_id)
go

CREATE INDEX idx_dcu_customer_4 ON dcu_customer (customer_origin_id)
go

CREATE INDEX idx_dcu_customer_5 ON dcu_customer (master_customer_id)
go




ALTER TABLE dsy_dealer DROP
  COLUMN comment
go



ALTER TABLE dco_contact DROP COLUMN participants
go

ALTER TABLE dco_contact ADD contact_category_id Int NOT NULL
go

ALTER TABLE dco_contact ADD customer_buy_phase_state Char(1) NULL
go

ALTER TABLE dco_contact ADD is_confidential Bit NOT NULL
go

ALTER TABLE dco_contact ADD CONSTRAINT check_dco_contact_2 CHECK ((dealer_id is null and customer_buy_phase_state is null) or
(dealer_id is not null and customer_buy_phase_state is not null))
go

ALTER TABLE dco_contact DROP CONSTRAINT contact_type_check
go

ALTER TABLE dco_contact ADD CONSTRAINT contact_type_check CHECK (contact_type in ('R', 'D', 'E', 'P', 'O'))
go

ALTER TABLE dco_contact ADD CONSTRAINT contact_customer_buy_phase_state_check CHECK (customer_buy_phase_state in ('U', 'F', 'C', 'W', 'H'))
go

CREATE INDEX idx_dco_contact_4 ON dco_contact (contact_category_id)
go




CREATE TABLE dco_contact_protocol
(
 contact_protocol_id Int NOT NULL,
 contact_id Int NOT NULL,
 keyword Nvarchar(100) NOT NULL,
 description Nvarchar(max) NULL,
 deadline Datetime2(3) NULL,
 sort_order Int NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dco_contact_protocol_1 ON dco_contact_protocol (contact_id)
go

ALTER TABLE dco_contact_protocol ADD CONSTRAINT pk_dco_contact_protocol PRIMARY KEY (contact_protocol_id)
go

ALTER TABLE dco_contact_protocol ADD CONSTRAINT ak_dco_contact_protocol_1 UNIQUE (contact_id,sort_order)
go



CREATE TABLE lcu_customer_origin
(
 customer_origin_id Int NOT NULL,
 customer_origin_group_id Int NOT NULL,
 customer_origin_code Varchar(30) NOT NULL,
 customer_origin_name Nvarchar(50) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lcu_customer_origin_1 ON lcu_customer_origin (customer_origin_group_id)
go

ALTER TABLE lcu_customer_origin ADD CONSTRAINT pk_lcu_customer_origin PRIMARY KEY (customer_origin_id)
go

ALTER TABLE lcu_customer_origin ADD CONSTRAINT ak_lcu_customer_origin_1 UNIQUE (customer_origin_code)
go



CREATE TABLE lcu_customer_origin_group
(
 customer_origin_group_id Int NOT NULL,
 customer_origin_group_code Varchar(30) NOT NULL,
 customer_origin_group_name Nvarchar(50) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

ALTER TABLE lcu_customer_origin_group ADD CONSTRAINT pk_lcu_customer_origin_group PRIMARY KEY (customer_origin_group_id)
go

ALTER TABLE lcu_customer_origin_group ADD CONSTRAINT ak_lcu_customer_origin_group_1 UNIQUE (customer_origin_group_code)
go



CREATE TABLE dcu_customer_document
(
 customer_document_id Int NOT NULL,
 customer_id Int NOT NULL,
 document_id Int NULL,
 keyword Nvarchar(100) NOT NULL,
 description Nvarchar(max) NULL,
 sort_order Int NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dcu_customer_document_1 ON dcu_customer_document (customer_id)
go

CREATE INDEX idx_dcu_customer_document_2 ON dcu_customer_document (document_id)
go

ALTER TABLE dcu_customer_document ADD CONSTRAINT pk_dcu_customer_document PRIMARY KEY (customer_document_id)
go

ALTER TABLE dcu_customer_document ADD CONSTRAINT ak_dcu_customer_document_1 UNIQUE (customer_id,sort_order)
go



CREATE TABLE lcu_customer_interest_group
(
 customer_interest_group_id Int NOT NULL,
 mandant_id Int NOT NULL,
 customer_interest_group_code Varchar(30) NOT NULL,
 customer_interest_group_name Nvarchar(50) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lcu_customer_origin_group_1 ON lcu_customer_interest_group (mandant_id)
go

ALTER TABLE lcu_customer_interest_group ADD CONSTRAINT pk_lcu_customer_interest_group PRIMARY KEY (customer_interest_group_id)
go

ALTER TABLE lcu_customer_interest_group ADD CONSTRAINT ak_lcu_customer_interest_group_1 UNIQUE (mandant_id,customer_interest_group_code)
go



CREATE TABLE lcu_customer_interest
(
 customer_interest_id Int NOT NULL,
 customer_interest_group_id Int NOT NULL,
 customer_interest_code Varchar(30) NOT NULL,
 customer_interest_name Nvarchar(50) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lcu_customer_interest_1 ON lcu_customer_interest (customer_interest_group_id)
go

ALTER TABLE lcu_customer_interest ADD CONSTRAINT pk_lcu_customer_interest PRIMARY KEY (customer_interest_id)
go

ALTER TABLE lcu_customer_interest ADD CONSTRAINT ak_lcu_customer_interest_1 UNIQUE (customer_interest_group_id,customer_interest_code)
go



CREATE TABLE dcu_customer_person_interest
(
 customer_person_interest_id Int NOT NULL,
 customer_person_id Int NOT NULL,
 customer_interest_id Int NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dcu_customer_person_interest_1 ON dcu_customer_person_interest (customer_person_id)
go

CREATE INDEX idx_dcu_customer_person_interest_2 ON dcu_customer_person_interest (customer_interest_id)
go

ALTER TABLE dcu_customer_person_interest ADD CONSTRAINT pk_dcu_customer_person_interest PRIMARY KEY (customer_person_interest_id)
go

ALTER TABLE dcu_customer_person_interest ADD CONSTRAINT ak_dcu_customer_person_interest_1 UNIQUE (customer_person_id,customer_interest_id)
go



CREATE TABLE dcu_consent_to_personal_data_processing
(
 consent_to_personal_data_processing_id Int NOT NULL,
 customer_person_id Int NOT NULL,
 consent_given Bit NOT NULL,
 consent_changed_by Int NOT NULL,
 consent_changed_at Datetime2(3) NOT NULL,
 phone_allowed Bit NOT NULL,
 mobile_allowed Bit NOT NULL,
 post_allowed Bit NOT NULL,
 email_allowed Bit NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dcu_consent_to_personal_data_processing_1 ON dcu_consent_to_personal_data_processing (customer_person_id)
go

CREATE INDEX idx_dcu_consent_to_personal_data_processing_2 ON dcu_consent_to_personal_data_processing (consent_changed_by)
go

ALTER TABLE dcu_consent_to_personal_data_processing ADD CONSTRAINT pk_dcu_consent_to_personal_data_processing PRIMARY KEY (consent_to_personal_data_processing_id)
go



CREATE TABLE dco_contact_category
(
 contact_category_id Int NOT NULL,
 mandant_id Int NOT NULL,
 contact_category_code Varchar(30) NOT NULL,
 contact_category_name Nvarchar(50) NOT NULL,
 is_dealer_category Bit NOT NULL,
 is_customer_category Bit NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dco_contact_category_1 ON dco_contact_category (mandant_id)
go

ALTER TABLE dco_contact_category ADD CONSTRAINT pk_dco_contact_category PRIMARY KEY (contact_category_id)
go

ALTER TABLE dco_contact_category ADD CONSTRAINT ak_dco_contact_category_1 UNIQUE (mandant_id,contact_category_code)
go



CREATE TABLE dsy_dealer_document
(
 dealer_document_id Int NOT NULL,
 dealer_id Int NOT NULL,
 document_id Int NULL,
 keyword Nvarchar(100) NOT NULL,
 description Nvarchar(max) NULL,
 sort_order Int NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dsy_dealer_document_1 ON dsy_dealer_document (dealer_id)
go

CREATE INDEX idx_dsy_dealer_document_2 ON dsy_dealer_document (document_id)
go

ALTER TABLE dsy_dealer_document ADD CONSTRAINT pk_dsy_dealer_document PRIMARY KEY (dealer_document_id)
go

ALTER TABLE dsy_dealer_document ADD CONSTRAINT ak_dsy_dealer_document_1 UNIQUE (dealer_id,sort_order)
go


ALTER TABLE lsy_used_car_dealer_type ADD CONSTRAINT ak_lsy_used_car_dealer_type_1 UNIQUE (used_car_dealer_type_code)
go



ALTER TABLE dco_contact_protocol ADD CONSTRAINT rel_dco_contact_protocol_1 FOREIGN KEY (contact_id) REFERENCES dco_contact (contact_id)
go
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_3 FOREIGN KEY (preferred_sales_area_id) REFERENCES lsy_sales_area (sales_area_id)
go
ALTER TABLE dcu_customer_person ADD CONSTRAINT rel_dcu_customer_person_3 FOREIGN KEY (job_id) REFERENCES lsy_job (job_id)
go
ALTER TABLE lcu_customer_origin ADD CONSTRAINT rel_lcu_customer_origin_1 FOREIGN KEY (customer_origin_group_id) REFERENCES lcu_customer_origin_group (customer_origin_group_id)
go
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_4 FOREIGN KEY (customer_origin_id) REFERENCES lcu_customer_origin (customer_origin_id)
go
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_5 FOREIGN KEY (master_customer_id) REFERENCES dcu_customer (customer_id)
go
ALTER TABLE dcu_customer_document ADD CONSTRAINT rel_dcu_customer_document_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id)
go
ALTER TABLE dcu_customer_document ADD CONSTRAINT rel_dcu_customer_document_2 FOREIGN KEY (document_id) REFERENCES dre_document (document_id)
go
ALTER TABLE lcu_customer_interest_group ADD CONSTRAINT rel_lcu_customer_interest_group_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
ALTER TABLE lcu_customer_interest ADD CONSTRAINT rel_lcu_customer_interest_1 FOREIGN KEY (customer_interest_group_id) REFERENCES lcu_customer_interest_group (customer_interest_group_id)
go
ALTER TABLE dcu_customer_person_interest ADD CONSTRAINT rel_dcu_customer_person_interest_1 FOREIGN KEY (customer_person_id) REFERENCES dcu_customer_person (customer_person_id)
go
ALTER TABLE dcu_customer_person_interest ADD CONSTRAINT rel_dcu_customer_person_interest_2 FOREIGN KEY (customer_interest_id) REFERENCES lcu_customer_interest (customer_interest_id)
go
ALTER TABLE dcu_consent_to_personal_data_processing ADD CONSTRAINT rel_dcu_consent_to_personal_data_processing_1 FOREIGN KEY (customer_person_id) REFERENCES dcu_customer_person (customer_person_id)
go
ALTER TABLE dcu_consent_to_personal_data_processing ADD CONSTRAINT rel_dcu_consent_to_personal_data_processing_2 FOREIGN KEY (consent_changed_by) REFERENCES dsy_user (user_id)
go
ALTER TABLE dco_contact_category ADD CONSTRAINT rel_dco_contact_category_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
ALTER TABLE dco_contact ADD CONSTRAINT rel_dco_contact_4 FOREIGN KEY (contact_category_id) REFERENCES dco_contact_category (contact_category_id)
go
ALTER TABLE dsy_dealer_document ADD CONSTRAINT rel_dsy_dealer_document_1 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id)
go
ALTER TABLE dsy_dealer_document ADD CONSTRAINT rel_dsy_dealer_document_2 FOREIGN KEY (document_id) REFERENCES dre_document (document_id)
go
ALTER TABLE dcu_customer_person ADD CONSTRAINT rel_dcu_customer_person_4 FOREIGN KEY (last_consent_to_personal_data_processing_id) REFERENCES dcu_consent_to_personal_data_processing (consent_to_personal_data_processing_id)
go



