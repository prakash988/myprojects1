/*
  Alter database objects

  (c) 2013 Baader Computer, Roman Kunovsky

*/


/* dsy_dealer_person */
 
ALTER TABLE dsy_dealer_person ADD job_id Int NULL
go

CREATE INDEX idx_dsy_dealer_person_4 ON dsy_dealer_person (job_id)
go



/* dta_task_history */


CREATE TABLE dta_task_history
(
 task_history_id Int NOT NULL,
 task_id Int NOT NULL,
 deadline Datetime2(3) NOT NULL,
 state Char(1) NOT NULL
        CONSTRAINT task_state_check CHECK (state in ('O', 'P', 'D', 'C')),
 state_changed_by Int NOT NULL,
 state_changed_at Datetime2(3) NOT NULL,
 responsible_user_id Int NULL,
 comment Nvarchar(max) NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL,
  CONSTRAINT responsible_user_check CHECK ((state in ('O', 'P') and (responsible_user_id is not null)) or
(state in ('D', 'C') and (responsible_user_id is null)))
)
go

CREATE INDEX idx_dta_task_history_1 ON dta_task_history (task_id)
go

CREATE INDEX idx_dta_task_history_2 ON dta_task_history (state_changed_by)
go

CREATE INDEX idx_dta_task_history_3 ON dta_task_history (responsible_user_id)
go

ALTER TABLE dta_task_history ADD CONSTRAINT pk_dta_task_history PRIMARY KEY (task_history_id)
go


/* lta_task_category */

CREATE TABLE lta_task_category
(
 task_category_id Int NOT NULL,
 task_category_name Nvarchar(50) NOT NULL,
 mandant_id Int NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lta_task_category_1 ON lta_task_category (mandant_id)
go

ALTER TABLE lta_task_category ADD CONSTRAINT pk_lta_task_category PRIMARY KEY (task_category_id)
go

ALTER TABLE lta_task_category ADD CONSTRAINT ak_lta_task_category_1 UNIQUE (task_category_name,mandant_id)
go


/* dta_task */

CREATE TABLE dta_task
(
 task_id Int NOT NULL,
 last_task_history_id Int NULL,
 mandant_id Int NOT NULL,
 dealer_id Int NULL,
 task_category_id Int NOT NULL,
 serial_action_id Int NULL,
 task_created_by Int NOT NULL,
 task_created_at Datetime2(3) NOT NULL,
 description Nvarchar(max) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE UNIQUE INDEX uidx_dta_task_1 ON dta_task (last_task_history_id)
go

CREATE INDEX idx_dta_task_2 ON dta_task (mandant_id)
go

CREATE INDEX idx_dta_task_3 ON dta_task (dealer_id)
go

CREATE INDEX idx_dta_task_4 ON dta_task (task_category_id)
go

CREATE INDEX idx_dta_task_5 ON dta_task (serial_action_id)
go

CREATE INDEX idx_dta_task_6 ON dta_task (task_created_by)
go

ALTER TABLE dta_task ADD CONSTRAINT pk_dta_task PRIMARY KEY (task_id)
go



/* dta_task_document_history */

CREATE TABLE dta_task_document_history
(
 task_document_history_id Int NOT NULL,
 task_history_id Int NOT NULL,
 document_id Int NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dta_task_document_history_1 ON dta_task_document_history (task_history_id)
go

CREATE INDEX idx_dta_task_document_history_2 ON dta_task_document_history (document_id)
go

ALTER TABLE dta_task_document_history ADD CONSTRAINT pk_dta_task_document_history PRIMARY KEY (task_document_history_id)
go



/* dco_contact */

CREATE TABLE dco_contact
(
 contact_id Int NOT NULL,
 dealer_id Int NULL,
 customer_id Int NULL,
 contact_state Char(1) NOT NULL
        CONSTRAINT contact_state_check CHECK (contact_state in ('P', 'C')),
 contact_type Char(1) NOT NULL
        CONSTRAINT contact_type_check CHECK (contact_type in ('V', 'P', 'O')),
 contact_start_date Datetime2(3) NOT NULL,
 contact_end_date Datetime2(3) NULL,
 contact_by Int NOT NULL,
 contact_at Datetime2(3) NOT NULL,
 participants Nvarchar(max) NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL,
  CONSTRAINT check_dco_contact_1 CHECK (((dealer_id is null) and (customer_id is not null)) or
((dealer_id is not null) and (customer_id is null)))
)
go

CREATE INDEX idx_dco_contact_1 ON dco_contact (dealer_id)
go

CREATE INDEX idx_dco_contact_2 ON dco_contact (customer_id)
go

CREATE INDEX idx_dco_contact_3 ON dco_contact (contact_by)
go

ALTER TABLE dco_contact ADD CONSTRAINT pk_dco_contact PRIMARY KEY (contact_id)
go


/* dco_contact_participant */

CREATE TABLE dco_contact_participant
(
 contact_participant_id Int NOT NULL,
 contact_id Int NOT NULL,
 dealer_person_id Int NULL,
 customer_person_id Int NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL,
  CONSTRAINT check_dco_contact_participant_1 CHECK (((dealer_person_id is null) and (customer_person_id is not null)) or
((dealer_person_id is not null) and (customer_person_id is null))
)
)
go

CREATE INDEX idx_dco_contact_participant_1 ON dco_contact_participant (contact_id)
go

CREATE INDEX idx_dco_contact_participant_2 ON dco_contact_participant (dealer_person_id)
go

CREATE INDEX idx_dco_contact_participant_3 ON dco_contact_participant (customer_person_id)
go

ALTER TABLE dco_contact_participant ADD CONSTRAINT pk_dco_contact_participant PRIMARY KEY (contact_participant_id)
go


/* dco_contact_document */

CREATE TABLE dco_contact_document
(
 contact_document_id Int NOT NULL,
 contact_id Int NOT NULL,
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

CREATE INDEX idx_dco_contact_document_1 ON dco_contact_document (contact_id)
go

CREATE INDEX idx_dco_contact_document_2 ON dco_contact_document (document_id)
go

ALTER TABLE dco_contact_document ADD CONSTRAINT pk_dco_contact_document PRIMARY KEY (contact_document_id)
go

ALTER TABLE dco_contact_document ADD CONSTRAINT ak_dco_contact_document_1 UNIQUE (contact_id,sort_order)
go


/* lsy_job */

CREATE TABLE lsy_job
(
 job_id Int NOT NULL,
 job_code Varchar(30) NOT NULL,
 job_name Nvarchar(50) NOT NULL,
 is_dealer_job Bit NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

ALTER TABLE lsy_job ADD CONSTRAINT pk_lsy_job PRIMARY KEY (job_id)
go

ALTER TABLE lsy_job ADD CONSTRAINT ak_lsy_job_1 UNIQUE (job_code)
go



/* dcu_customer_person */

CREATE TABLE dcu_customer_person
(
 customer_person_id Int NOT NULL,
 customer_id Int NOT NULL,
 salutation_id Int NULL,
 first_name Nvarchar(30) NOT NULL,
 last_name Nvarchar(50) NOT NULL,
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
 job_id Int NULL,
 is_main Bit NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dcu_customer_person_1 ON dcu_customer_person (customer_id)
go

CREATE INDEX idx_dcu_customer_person_2 ON dcu_customer_person (salutation_id)
go

CREATE INDEX idx_dcu_customer_person_3 ON dcu_customer_person (country_id)
go

CREATE INDEX idx_dcu_customer_person_4 ON dcu_customer_person (job_id)
go

ALTER TABLE dcu_customer_person ADD CONSTRAINT pk_dcu_customer_person PRIMARY KEY (customer_person_id)
go


/* dsy_dealer_mandant_group */

CREATE TABLE dsy_dealer_mandant_group
(
 dealer_mandant_group_id Int NOT NULL,
 peugeot_dealer_id Int NOT NULL,
 citroen_dealer_id Int NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE UNIQUE INDEX uidx_dsy_dealer_mandant_group_1 ON dsy_dealer_mandant_group (peugeot_dealer_id)
go

CREATE UNIQUE INDEX uidx_dsy_dealer_mandant_group_2 ON dsy_dealer_mandant_group (citroen_dealer_id)
go

ALTER TABLE dsy_dealer_mandant_group ADD CONSTRAINT pk_dsy_dealer_mandant_group PRIMARY KEY (dealer_mandant_group_id)
go







ALTER TABLE dta_task_history ADD CONSTRAINT rel_dta_task_history_2 FOREIGN KEY (state_changed_by) REFERENCES dsy_user (user_id)
go
ALTER TABLE dta_task_history ADD CONSTRAINT rel_dta_task_history_3 FOREIGN KEY (responsible_user_id) REFERENCES dsy_user (user_id)
go
ALTER TABLE dta_task_history ADD CONSTRAINT rel_dta_task_history_1 FOREIGN KEY (task_id) REFERENCES dta_task (task_id)
go
ALTER TABLE dta_task ADD CONSTRAINT rel_dta_task_1 FOREIGN KEY (last_task_history_id) REFERENCES dta_task_history (task_history_id)
go
ALTER TABLE dta_task_document_history ADD CONSTRAINT rel_dta_task_document_history_1 FOREIGN KEY (task_history_id) REFERENCES dta_task_history (task_history_id)
go
ALTER TABLE dta_task_document_history ADD CONSTRAINT rel_dta_task_document_history_2 FOREIGN KEY (document_id) REFERENCES dre_document (document_id)
go
ALTER TABLE dco_contact ADD CONSTRAINT rel_dco_contact_1 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id)
go
ALTER TABLE dco_contact_participant ADD CONSTRAINT rel_dco_contact_participant_1 FOREIGN KEY (contact_id) REFERENCES dco_contact (contact_id)
go
ALTER TABLE dco_contact_participant ADD CONSTRAINT rel_dco_contact_participant_2 FOREIGN KEY (dealer_person_id) REFERENCES dsy_dealer_person (dealer_person_id)
go
ALTER TABLE lta_task_category ADD CONSTRAINT rel_lsc_task_category_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
ALTER TABLE dta_task ADD CONSTRAINT rel_dta_task_2 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
ALTER TABLE dta_task ADD CONSTRAINT rel_dta_task_3 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id)
go
ALTER TABLE dta_task ADD CONSTRAINT rel_dta_task_4 FOREIGN KEY (task_category_id) REFERENCES lta_task_category (task_category_id)
go
/*ALTER TABLE dta_task ADD CONSTRAINT rel_dta_task_5 FOREIGN KEY (serial_action_id) REFERENCES dsc_serial_action (serial_action_id)
go*/
ALTER TABLE dta_task ADD CONSTRAINT rel_dta_task_6 FOREIGN KEY (task_created_by) REFERENCES dsy_user (user_id)
go
ALTER TABLE dco_contact ADD CONSTRAINT rel_dco_contact_3 FOREIGN KEY (contact_by) REFERENCES dsy_user (user_id)
go
ALTER TABLE dco_contact_document ADD CONSTRAINT rel_dco_contact_document_1 FOREIGN KEY (contact_id) REFERENCES dco_contact (contact_id)
go
ALTER TABLE dco_contact_document ADD CONSTRAINT rel_dco_contact_document_2 FOREIGN KEY (document_id) REFERENCES dre_document (document_id)
go
ALTER TABLE dsy_dealer_person ADD CONSTRAINT rel_dsy_dealer_person_4 FOREIGN KEY (job_id) REFERENCES lsy_job (job_id)
go
ALTER TABLE dcu_customer_person ADD CONSTRAINT rel_dcu_customer_person_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id)
go
ALTER TABLE dcu_customer_person ADD CONSTRAINT rel_dcu_customer_person_2 FOREIGN KEY (salutation_id) REFERENCES lsy_salutation (salutation_id)
go
ALTER TABLE dcu_customer_person ADD CONSTRAINT rel_dcu_customer_person_3 FOREIGN KEY (country_id) REFERENCES lsy_country (country_id)
go
ALTER TABLE dco_contact_participant ADD CONSTRAINT rel_dco_contact_participant_3 FOREIGN KEY (customer_person_id) REFERENCES dcu_customer_person (customer_person_id)
go
ALTER TABLE dco_contact ADD CONSTRAINT rel_dco_contact_2 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id)
go
ALTER TABLE dcu_customer_person ADD CONSTRAINT rel_dcu_customer_person_4 FOREIGN KEY (job_id) REFERENCES lsy_job (job_id)
go
ALTER TABLE dsy_dealer_mandant_group ADD CONSTRAINT rel_dsy_dealer_mandant_group_1 FOREIGN KEY (peugeot_dealer_id) REFERENCES dsy_dealer (dealer_id)
go
ALTER TABLE dsy_dealer_mandant_group ADD CONSTRAINT rel_dsy_dealer_mandant_group_2 FOREIGN KEY (citroen_dealer_id) REFERENCES dsy_dealer (dealer_id)
go