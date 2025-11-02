/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/


ALTER TABLE eca_car_registration DROP CONSTRAINT rel_eca_car_registration_1
go

DROP TRIGGER tiu_eca_car_registration
go

DROP INDEX idx_eca_car_registration_1 ON eca_car_registration
go

ALTER TABLE eca_car_registration DROP CONSTRAINT ak_eca_car_registration_1
go

ALTER TABLE eca_car_registration DROP CONSTRAINT pk_eca_car_registration
go

DROP TABLE eca_car_registration
go


ALTER TABLE dcu_customer DROP
  COLUMN external_customer_ident
go



CREATE TABLE eca_external_car
(
 external_car_id Int NOT NULL,
 mandant_id Int NOT NULL,
 order_number Varchar(20) NOT NULL,
 order_date Datetime2(3) NULL,
 sales_contract_number Varchar(30) NULL,
 sales_contract_date Datetime2(3) NULL,
 registration_date Datetime2(3) NULL,
 vin Varchar(17) NULL,
 car_line_code Varchar(30) NULL,
 car_line_name Nvarchar(50) NULL,
 car_body_code Varchar(30) NULL,
 car_design_code Varchar(30) NULL,
 car_engine_type Varchar(30) NULL,
 car_gear_type Varchar(30) NULL,
 car_country_code Varchar(30) NULL,
 car_customer_segment Varchar(30) NULL,
 car_model_year Varchar(30) NULL,
 car_model_year_version Varchar(30) NULL,
 car_model_version Varchar(30) NULL,
 car_external_equipment Varchar(30) NULL,
 car_external_colour_code Varchar(30) NULL,
 car_external_colour_name Nvarchar(50) NULL,
 car_internal_equipment Varchar(30) NULL,
 car_internal_colour_code Varchar(30) NULL,
 car_licence_plate Varchar(30) NULL,
 customer_contract_usage_type Varchar(10) NULL,
 customer_care_type Int NULL,
 customer_salutation_type Int NULL,
 customer_name_1 Nvarchar(100) NULL,
 customer_name_2 Nvarchar(100) NULL,
 street_and_number Nvarchar(50) NULL,
 street_and_number_2 Nvarchar(50) NULL,
 city Nvarchar(50) NULL,
 zip Varchar(10) NULL,
 region Nvarchar(50) NULL,
 country Nvarchar(50) NULL,
 phone Varchar(20) NULL,
 birthday Date NULL,
 dealer_number Varchar(10) NULL,
 dealer_subsidiary_number Varchar(10) NULL,
 salesman_number Varchar(30) NULL,
 export_date Datetime2(3) NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_eca_external_car_1 ON eca_external_car (mandant_id)
go

ALTER TABLE eca_external_car ADD CONSTRAINT pk_eca_external_car PRIMARY KEY (external_car_id)
go

ALTER TABLE eca_external_car ADD CONSTRAINT ak_eca_external_car_1 UNIQUE (mandant_id,order_number)
go

CREATE TRIGGER tiu_eca_external_car
  ON eca_external_car
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE eca_external_car SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),        change_date = @current_timestamp FROM eca_external_car as entity     INNER JOIN inserted as i ON entity.external_car_id = i.external_car_id END
go



CREATE TABLE esy_external_dealer_person
(
 external_dealer_person_id Int NOT NULL,
 external_system_id Int NOT NULL,
 dealer_person_id Int NOT NULL,
 external_dealer_person_ident Varchar(30) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_esy_external_dealer_person_1 ON esy_external_dealer_person (external_system_id)
go

CREATE INDEX idx_esy_external_dealer_person_2 ON esy_external_dealer_person (dealer_person_id)
go

ALTER TABLE esy_external_dealer_person ADD CONSTRAINT pk_esy_external_dealer_person PRIMARY KEY (external_dealer_person_id)
go

ALTER TABLE esy_external_dealer_person ADD CONSTRAINT ak_esy_external_dealer_person_1 UNIQUE (external_system_id,dealer_person_id)
go

ALTER TABLE esy_external_dealer_person ADD CONSTRAINT ak_esy_external_dealer_person_2 UNIQUE (external_system_id,external_dealer_person_ident)
go

CREATE TRIGGER tiu_esy_external_dealer_person
  ON esy_external_dealer_person
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE esy_external_dealer_person SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),        change_date = @current_timestamp FROM esy_external_dealer_person as entity     INNER JOIN inserted as i ON entity.external_dealer_person_id = i.external_dealer_person_id END
go



CREATE TABLE dca_car_bonus_application
(
 car_bonus_application_id Int NOT NULL,
 customer_id Int NOT NULL,
 dealer_id Int NOT NULL,
 sales_contract_date Datetime2(3) NOT NULL,
 short_vin Varchar(17) NULL,
 order_number Varchar(20) NULL,
 external_car_id Int NULL,
 contract_car_model_bonus_id Int NULL,
 discount Numeric(4,2) NOT NULL,
 bonus Numeric(4,2) NOT NULL,
 employee_certificate_number Varchar(30) NULL,
 financing_type_id Int NULL,
 financing_contract_end_date Datetime2(3) NULL,
 buy_back_type Char(1) NULL
        CONSTRAINT buy_back_type_check CHECK (buy_back_type in ('C', 'O')),
 other_buy_back_party Nvarchar(100) NULL,
 document_id Int NULL,
 sent_to_external_system_at Datetime2(3) NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL,
  CONSTRAINT check_dca_car_bonus_application_1 CHECK ((short_vin is not null and order_number is null) or
(short_vin is null and order_number is not null))
)
go

CREATE INDEX idx_dca_car_bonus_application_1 ON dca_car_bonus_application (customer_id)
go

CREATE INDEX idx_dca_car_bonus_application_2 ON dca_car_bonus_application (dealer_id)
go

CREATE INDEX idx_dca_car_bonus_application_3 ON dca_car_bonus_application (external_car_id)
go

CREATE INDEX idx_dca_car_bonus_application_4 ON dca_car_bonus_application (contract_car_model_bonus_id)
go

CREATE INDEX idx_dca_car_bonus_application_5 ON dca_car_bonus_application (financing_type_id)
go

CREATE INDEX idx_dca_car_bonus_application_6 ON dca_car_bonus_application (document_id)
go

ALTER TABLE dca_car_bonus_application ADD CONSTRAINT pk_dca_car_bonus_application PRIMARY KEY (car_bonus_application_id)
go

CREATE TRIGGER tiu_dca_car_bonus_application
  ON dca_car_bonus_application
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dca_car_bonus_application SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),        change_date = @current_timestamp FROM dca_car_bonus_application as entity     INNER JOIN inserted as i ON entity.car_bonus_application_id = i.car_bonus_application_id END
go



CREATE TABLE dca_car_bonus_application_payment
(
 car_bonus_application_payment_id Int NOT NULL,
 car_bonus_application_id Int NOT NULL,
 payment_number Varchar(30) NOT NULL,
 payment_date Datetime2(3) NOT NULL,
 amount Numeric(10,2) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_car_bonus_application_payment_1 ON dca_car_bonus_application_payment (car_bonus_application_id)
go

ALTER TABLE dca_car_bonus_application_payment ADD CONSTRAINT pk_dca_car_bonus_application_payment PRIMARY KEY (car_bonus_application_payment_id)
go

CREATE TRIGGER tiu_dca_car_bonus_application_payment
  ON dca_car_bonus_application_payment
  AFTER INSERT, UPDATE
  AS
BEGIN DECLARE @current_timestamp datetime SET @current_timestamp = CURRENT_TIMESTAMP  UPDATE dca_car_bonus_application_payment SET create_date = (CASE WHEN NOT EXISTS (SELECT * FROM deleted) THEN @current_timestamp ELSE entity.create_date END),        change_date = @current_timestamp FROM dca_car_bonus_application_payment as entity     INNER JOIN inserted as i ON entity.car_bonus_application_payment_id = i.car_bonus_application_payment_id END
go

CREATE FUNCTION resolveCarBonusApplicationState (@aCarBonusApplicationId bigint)
RETURNS Char(1)
BEGIN
  DECLARE @sentToExternalSystemAt datetime2(3);     
  DECLARE @amount Numeric(10,2);     
  DECLARE @state char(1);     
  
  select @sentToExternalSystemAt = cba.sent_to_external_system_at
  from dca_car_bonus_application cba
  where cba.car_bonus_application_id = @aCarBonusApplicationId;
  
  if (@sentToExternalSystemAt is null) begin
    SET @state = 'A';  
  end else
  begin
    select @amount = sum(cbap.amount)
    from dca_car_bonus_application_payment cbap
    where cbap.car_bonus_application_id = @aCarBonusApplicationId;
    
    if ((@amount is null) or (@amount = 0))
      SET @state = 'T';
    else  
      SET @state = 'P';
  end;

  return @state;
END
go

CREATE VIEW v_car_bonus_application_for_grid AS
  select
  cba.car_bonus_application_id as car_bonus_application_id,
  d.mandant_id as mandant_id,
  d.dealer_id as dealer_id,
  c.customer_id as customer_id,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  cba.car_bonus_application_id as application_number,   
  dbo.resolveCarBonusApplicationState(cba.car_bonus_application_id) as application_state,
  cba.create_date as application_created_at,   
  dbo.resolveDisplayName(u.first_name, u.last_name) as application_created_by_user_name, 
  cba.sales_contract_date as sales_contract_date,
  cba.short_vin as short_vin,
  cba.order_number as order_number,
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
     left outer join dsy_user u on (u.user_id = cba.create_user_id)    
     left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)  
     left outer join dca_car_bonus_application_payment cbap on (cbap.car_bonus_application_id = cba.car_bonus_application_id)
where (cbap.car_bonus_application_payment_id is null) or (cbap.payment_date = (select max(cbap2.payment_date) from dca_car_bonus_application_payment cbap2 where cbap2.car_bonus_application_id = cba.car_bonus_application_id)) 
go

ALTER TABLE eca_external_car ADD CONSTRAINT rel_eca_external_car_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
ALTER TABLE esy_external_dealer_person ADD CONSTRAINT rel_esy_external_dealer_person_1 FOREIGN KEY (external_system_id) REFERENCES lsy_external_system (external_system_id)
go
ALTER TABLE esy_external_dealer_person ADD CONSTRAINT rel_esy_external_dealer_person_2 FOREIGN KEY (dealer_person_id) REFERENCES dsy_dealer_person (dealer_person_id)
go
ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id)
go
ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_2 FOREIGN KEY (dealer_id) REFERENCES dsy_dealer (dealer_id)
go
ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_3 FOREIGN KEY (external_car_id) REFERENCES eca_external_car (external_car_id)
go
ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_4 FOREIGN KEY (contract_car_model_bonus_id) REFERENCES dcu_contract_car_model_bonus (contract_car_model_bonus_id)
go
ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_5 FOREIGN KEY (financing_type_id) REFERENCES lsy_financing_type (financing_type_id)
go
ALTER TABLE dca_car_bonus_application_payment ADD CONSTRAINT rel_car_bonus_application_payment_1 FOREIGN KEY (car_bonus_application_id) REFERENCES dca_car_bonus_application (car_bonus_application_id)
go
ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_6 FOREIGN KEY (document_id) REFERENCES dre_document (document_id)
go