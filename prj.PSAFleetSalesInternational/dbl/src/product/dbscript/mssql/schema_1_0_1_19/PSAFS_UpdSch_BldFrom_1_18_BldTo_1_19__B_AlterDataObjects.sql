/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/


CREATE TABLE lsy_external_system
(
 external_system_id Int NOT NULL,
 mandant_id Int NOT NULL,
 external_system_code Varchar(30) NOT NULL,
 external_system_name Nvarchar(50) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lsy_external_system_1 ON lsy_external_system (mandant_id)
go

ALTER TABLE lsy_external_system ADD CONSTRAINT pk_lsy_external_system PRIMARY KEY (external_system_id)
go

ALTER TABLE lsy_external_system ADD CONSTRAINT ak_lsy_external_system_1 UNIQUE (mandant_id,external_system_code)
go

CREATE TRIGGER tiu_lsy_external_system
  ON lsy_external_system
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lsy_external_system SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),        change_date = @current_timestamp FROM lsy_external_system as entity     INNER JOIN inserted as i ON entity.external_system_id = i.external_system_id END
go



CREATE TABLE ecu_external_customer_person
(
 external_customer_person_id Int NOT NULL,
 external_system_id Int NOT NULL,
 customer_person_id Int NOT NULL,
 external_customer_person_ident Varchar(30) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_ecu_external_customer_person_1 ON ecu_external_customer_person (external_system_id)
go

CREATE INDEX idx_ecu_external_customer_person_2 ON ecu_external_customer_person (customer_person_id)
go

ALTER TABLE ecu_external_customer_person ADD CONSTRAINT pk_ecu_external_customer_person PRIMARY KEY (external_customer_person_id)
go

ALTER TABLE ecu_external_customer_person ADD CONSTRAINT ak_ecu_external_customer_person_1 UNIQUE (external_system_id,customer_person_id)
go

ALTER TABLE ecu_external_customer_person ADD CONSTRAINT ak_ecu_external_customer_person_2 UNIQUE (external_system_id,external_customer_person_ident)
go

CREATE TRIGGER tiu_ecu_external_customer_person
  ON ecu_external_customer_person
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE ecu_external_customer_person SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),        change_date = @current_timestamp FROM ecu_external_customer_person as entity     INNER JOIN inserted as i ON entity.external_customer_person_id = i.external_customer_person_id END
go



CREATE TABLE ecu_external_customer
(
 external_customer_id Int NOT NULL,
 external_system_id Int NOT NULL,
 customer_id Int NOT NULL,
 external_customer_ident Varchar(30) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_ecu_external_customer_1 ON ecu_external_customer (external_system_id)
go

CREATE INDEX idx_ecu_external_customer_2 ON ecu_external_customer (customer_id)
go

ALTER TABLE ecu_external_customer ADD CONSTRAINT pk_ecu_external_customer PRIMARY KEY (external_customer_id)
go

ALTER TABLE ecu_external_customer ADD CONSTRAINT ak_ecu_external_customer_1 UNIQUE (external_system_id,customer_id)
go

ALTER TABLE ecu_external_customer ADD CONSTRAINT ak_ecu_external_customer_2 UNIQUE (external_system_id,external_customer_ident)
go

CREATE TRIGGER tiu_ecu_external_customer
  ON ecu_external_customer
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE ecu_external_customer SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),        change_date = @current_timestamp FROM ecu_external_customer as entity     INNER JOIN inserted as i ON entity.external_customer_id = i.external_customer_id END
go


ALTER VIEW v_contract_for_grid
 AS
  select
  c.contract_id as contract_id,       
  d.mandant_id as mandant_id, 
  cu.customer_id as customer_id, 
  d.dealer_id as dealer_id,    
  cu.business_customer_number as business_customer_number,
  cu.customer_name as customer_name,
  d.dealer_number as dealer_number,  
  d.dealer_name as dealer_name,  
  dbo.resolveDisplayName(u.first_name, u.last_name) as responsible_sales_area_user_name,
  sa.sales_area_name as sales_area_name,
  c.valid_since as valid_since,
  c.valid_until as valid_until,      
  ct.contract_type_name as contract_type_name,
  ch.contract_state as contract_state,
  dbo.resolveContractExtensionType(c.follow_up_contract_id, ch.contract_state, ch.new_contract_not_required) as contract_extension_type,
  dbo.resolveDisplayName(csu.first_name, csu.last_name) as contract_state_changed_by_user_name,
  ch.contract_state_changed_at as contract_state_changed_at,
  urd.user_role_code as responsible_user_role_code,
  (select sum(ccmb.car_count) from dcu_contract_car_model_bonus ccmb where ccmb.contract_period_id = 
    (select cp.contract_period_id from dcu_contract_period cp where (cp.contract_id = c.contract_id) and
    ((cp.valid_since <= CURRENT_TIMESTAMP and cp.valid_until <= CURRENT_TIMESTAMP) or 
     (not (cp.valid_since <= CURRENT_TIMESTAMP and cp.valid_until <= CURRENT_TIMESTAMP) and (cp.valid_until = (select max(cpm.valid_until) from dcu_contract_period cpm where cpm.contract_id = c.contract_id )) )))
  )  as car_count   
  
from dcu_contract c
     join dcu_contract_history ch on (ch.contract_history_id = c.last_contract_history_id)
     join lcu_contract_type ct on (ct.contract_type_id = ch.contract_type_id)
     join dsy_user csu on (csu.user_id = ch.contract_state_changed_by)
     left outer join lsy_user_role_def urd on (urd.user_role_def_id = ch.responsible_user_role_def_id)
     join dcu_customer cu on (cu.customer_id = c.customer_id)
     join dsy_dealer d on (d.dealer_id = cu.dealer_id)
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(cu.preferred_sales_area_id, d.sales_area_id))
     left outer join dsy_user_sales_area usa on (usa.mandant_id = d.mandant_id and usa.sales_area_id = sa.sales_area_id and usa.responsible = 1)
     left outer join dsy_user u on (u.user_id = usa.user_id) 
go

ALTER TABLE lsy_external_system ADD CONSTRAINT rel_lsy_external_system_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
ALTER TABLE ecu_external_customer_person ADD CONSTRAINT rel_ecu_external_customer_person_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id)
go
ALTER TABLE ecu_external_customer_person ADD CONSTRAINT rel_ecu_external_customer_person_2 FOREIGN KEY (customer_person_id) REFERENCES dcu_customer_person (customer_person_id)
go
ALTER TABLE ecu_external_customer ADD CONSTRAINT rel_ecu_external_customer_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id)
go
ALTER TABLE ecu_external_customer ADD CONSTRAINT rel_ecu_external_customer_2 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id)
go