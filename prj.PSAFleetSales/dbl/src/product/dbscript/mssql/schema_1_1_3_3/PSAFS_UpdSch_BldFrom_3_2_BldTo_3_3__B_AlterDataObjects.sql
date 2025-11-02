/*
  Alter database objects

  (c) 2015 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dcu_customer ADD max_customer_users Int NULL
go

ALTER TABLE dcu_customer ADD next_employee_certificate_number Int NULL
go



ALTER TABLE dcu_contract ADD max_employee_certificates Int NULL
go


ALTER TABLE eca_external_car ADD production_order_number Varchar(20) NULL
go

ALTER TABLE eca_external_car ADD car_external_equipment_name Nvarchar(50) NULL
go

ALTER TABLE eca_external_car ADD car_internal_equipment_name Nvarchar(50) NULL
go

ALTER TABLE eca_external_car ADD car_internal_colour_name Nvarchar(50) NULL
go



CREATE TABLE dcu_customer_user
(
 customer_user_id Int NOT NULL,
 customer_id Int NOT NULL,
 user_id Int NOT NULL,
 salutation_id Int NULL,
 job_name Nvarchar(100) NULL,
 street Nvarchar(50) NULL,
 street_number Varchar(20) NULL,
 city Nvarchar(50) NULL,
 zip Varchar(10) NULL,
 business_phone Varchar(20) NULL,
 fax Varchar(20) NULL,
 password_sent_by Int NULL,
 password_sent_at Datetime2(3) NULL,
 first_login_date Datetime2(3) NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dcu_customer_user_1 ON dcu_customer_user (customer_id)
go

CREATE UNIQUE INDEX idx_dcu_customer_user_2 ON dcu_customer_user (user_id)
go

CREATE INDEX idx_dcu_customer_user_3 ON dcu_customer_user (salutation_id)
go

CREATE INDEX idx_dcu_customer_user_4 ON dcu_customer_user (password_sent_by)
go

ALTER TABLE dcu_customer_user ADD CONSTRAINT pk_dcu_customer_user PRIMARY KEY (customer_user_id)
go

ALTER TABLE dcu_customer_user ADD CONSTRAINT ak_dcu_customer_user_1 UNIQUE (user_id)
go

CREATE TRIGGER tiu_dcu_customer_user
  ON dcu_customer_user
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_customer_user SET change_date = CURRENT_TIMESTAMP FROM dcu_customer_user as entity     INNER JOIN inserted as i ON entity.customer_user_id = i.customer_user_id END
go



CREATE TABLE dcu_contract_employee_certificate
(
 contract_employee_certificate_id Int NOT NULL,
 contract_id Int NOT NULL,
 certificate_number Varchar(30) NOT NULL,
 valid_until Datetime2(3) NOT NULL,
 first_name Nvarchar(30) NOT NULL,
 last_name Nvarchar(50) NOT NULL,
 street Nvarchar(50) NULL,
 street_number Varchar(20) NULL,
 city Nvarchar(50) NULL,
 zip Varchar(10) NULL,
 generated_by Int NOT NULL,
 generated_at Datetime2(3) NOT NULL,
 is_used Bit NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dcu_contract_employee_certificate_1 ON dcu_contract_employee_certificate (contract_id)
go

CREATE INDEX idx_dcu_contract_employee_certificate_2 ON dcu_contract_employee_certificate (generated_by)
go

ALTER TABLE dcu_contract_employee_certificate ADD CONSTRAINT pk_dcu_contract_employee_certificate PRIMARY KEY (contract_employee_certificate_id)
go

CREATE TRIGGER tiu_dcu_contract_employee_certificate
  ON dcu_contract_employee_certificate
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dcu_contract_employee_certificate SET change_date = CURRENT_TIMESTAMP FROM dcu_contract_employee_certificate as entity     INNER JOIN inserted as i ON entity.contract_employee_certificate_id = i.contract_employee_certificate_id END
go


ALTER FUNCTION resolveCarBonusApplicationState (@aCarBonusApplicationId bigint)
RETURNS Char(1)
BEGIN
  DECLARE @carBonusApplicationExportLogId bigint;     
  DECLARE @registrationDate datetime2(3);     
  DECLARE @amount Numeric(10,2);     
  DECLARE @state char(1);     
  DECLARE @deleted Bit;     
           
  select @carBonusApplicationExportLogId = cba.car_bonus_application_export_log_id,
         @registrationDate = ec.registration_date, 
         @deleted = cba.deleted 
  from dca_car_bonus_application cba
       left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)
  where cba.car_bonus_application_id = @aCarBonusApplicationId;
  
  if (@deleted = 1) begin
    SET @state = 'D'
  end else
  begin
  
    select @amount = sum(cbap.amount)
    from dca_car_bonus_application_payment cbap
    where cbap.car_bonus_application_id = @aCarBonusApplicationId;

    if ((@amount is null) or (@amount = 0)) begin

      if (@carBonusApplicationExportLogId is null) begin
        if (@registrationDate is null)  
          SET @state = 'A';
        else
          SET @state = 'R';
      end else     
        SET @state = 'T';  
        
    end else  
      SET @state = 'P';
  end;    

  return @state;
END

go


ALTER TABLE dcu_customer_user ADD CONSTRAINT rel_dcu_customer_user_1 FOREIGN KEY (customer_id) REFERENCES dcu_customer (customer_id)
go
ALTER TABLE dcu_customer_user ADD CONSTRAINT rel_dcu_customer_user_2 FOREIGN KEY (user_id) REFERENCES dsy_user (user_id)
go
ALTER TABLE dcu_customer_user ADD CONSTRAINT rel_dcu_customer_user_3 FOREIGN KEY (salutation_id) REFERENCES lsy_salutation (salutation_id)
go
ALTER TABLE dcu_customer_user ADD CONSTRAINT rel_dcu_customer_user_4 FOREIGN KEY (password_sent_by) REFERENCES dsy_user (user_id)
go
ALTER TABLE dcu_contract_employee_certificate ADD CONSTRAINT rel_dcu_contract_employee_certificate_1 FOREIGN KEY (contract_id) REFERENCES dcu_contract (contract_id)
go
ALTER TABLE dcu_contract_employee_certificate ADD CONSTRAINT rel_dcu_contract_employee_certificate_2 FOREIGN KEY (generated_by) REFERENCES dsy_user (user_id)
go