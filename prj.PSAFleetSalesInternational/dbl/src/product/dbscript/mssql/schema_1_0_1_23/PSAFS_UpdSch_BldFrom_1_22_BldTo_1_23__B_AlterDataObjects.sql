/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/


CREATE TABLE lsy_system_message
(
 system_message_id Int NOT NULL,
 mandant_id Int NOT NULL,
 system_message_code Varchar(30) NOT NULL,
 active Bit NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lsy_system_message_1 ON lsy_system_message (mandant_id)
go

ALTER TABLE lsy_system_message ADD CONSTRAINT pk_lsy_system_message PRIMARY KEY (system_message_id)
go

ALTER TABLE lsy_system_message ADD CONSTRAINT ak_lsy_system_message_1 UNIQUE (mandant_id,system_message_code)
go

CREATE TRIGGER tiu_lsy_system_message
  ON lsy_system_message
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE lsy_system_message SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),        change_date = @current_timestamp FROM lsy_system_message as entity     INNER JOIN inserted as i ON entity.system_message_id = i.system_message_id END
go



CREATE TABLE dsy_user_system_message
(
 user_system_message_id Int NOT NULL,
 system_message_id Int NOT NULL,
 user_id Int NOT NULL,
 confirmed_at Datetime2(3) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dsy_user_system_message_1 ON dsy_user_system_message (system_message_id)
go

CREATE INDEX idx_dsy_user_system_message_2 ON dsy_user_system_message (user_id)
go

ALTER TABLE dsy_user_system_message ADD CONSTRAINT pk_dsy_user_system_message PRIMARY KEY (user_system_message_id)
go

ALTER TABLE dsy_user_system_message ADD CONSTRAINT ak_dsy_use_system_message_1 UNIQUE (system_message_id,user_id)
go

CREATE TRIGGER tiu_dsy_user_system_message
  ON dsy_user_system_message
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dsy_user_system_message SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),        change_date = @current_timestamp FROM dsy_user_system_message as entity     INNER JOIN inserted as i ON entity.user_system_message_id = i.user_system_message_id END
go


ALTER VIEW v_car_bonus_application_for_grid
 AS
  select
  cba.car_bonus_application_id as car_bonus_application_id,
  d.mandant_id as mandant_id,
  d.dealer_id as dealer_id,
  c.customer_id as customer_id,
  cba.document_id as document_id,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  cba.car_bonus_application_number as application_number,   
  dbo.resolveCarBonusApplicationState(cba.car_bonus_application_id) as application_state,
  cba.create_date as application_created_at,   
  dbo.resolveDisplayName(u.first_name, u.last_name) as application_created_by_user_name, 
  cba.sales_contract_date as sales_contract_date,
  cba.short_vin as short_vin,
  cba.order_number as order_number,
  cm.car_model_name as car_model_name,
  cba.discount as discount,
  cba.bonus as bonus,
  cba.employee_certificate_number as employee_certificate_number,   
  ec.vin as external_vin,
  ec.car_licence_plate as external_licence_plate,
  ec.sales_contract_date as external_sales_contract_date,
  ec.sales_contract_number as external_sales_contract_number,
  ec.registration_date as external_registration_date,
  dbo.resolveDisplayName(ec.customer_name_2, ec.customer_name_1) as external_customer_name,  
  ec.car_line_name as external_car_line_name,       
  (ec.car_line_code + ec.car_body_code + ec.car_design_code + ec.car_engine_type + ec.car_gear_type + ec.car_country_code + ec.car_customer_segment + ec.car_model_year + ec.car_model_version) as external_car_version,
  ec.customer_contract_usage_type as external_customer_contract_usage_type,
  (select sum(cbap2.amount) from dca_car_bonus_application_payment cbap2 where cbap2.car_bonus_application_id = cba.car_bonus_application_id) as amount,   
  cbap.payment_number as payment_number, 
  cbap.payment_date as payment_date, 
  case when ((select count(cbap2.car_bonus_application_payment_id) from dca_car_bonus_application_payment cbap2 where cbap2.car_bonus_application_id = cba.car_bonus_application_id) > 1) then 1 else 0 end as is_more_payments   
   
from dca_car_bonus_application cba
     join dcu_customer c on (c.customer_id = cba.customer_id)
     join dsy_dealer d on (d.dealer_id = cba.dealer_id)
     join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
     left outer join dsy_user u on (u.user_id = cba.create_user_id)    
     left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)  
     left outer join dca_car_bonus_application_payment cbap on (cbap.car_bonus_application_id = cba.car_bonus_application_id)
where (cbap.car_bonus_application_payment_id is null) or (cbap.payment_date = (select max(cbap2.payment_date) from dca_car_bonus_application_payment cbap2 where cbap2.car_bonus_application_id = cba.car_bonus_application_id)) 
go



ALTER TABLE lsy_system_message ADD CONSTRAINT rel_lsy_system_message_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
ALTER TABLE dsy_user_system_message ADD CONSTRAINT rel_dsy_user_system_message_1 FOREIGN KEY (system_message_id) REFERENCES lsy_system_message (system_message_id)
go
ALTER TABLE dsy_user_system_message ADD CONSTRAINT rel_dsy_user_system_message_2 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id)
go