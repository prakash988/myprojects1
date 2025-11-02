/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dcu_customer ADD last_contract_id Int NULL
go

CREATE INDEX idx_dcu_customer_13 ON dcu_customer (last_contract_id)
go




ALTER TABLE dcu_contract ADD follow_up_contract_id Int NULL
go

ALTER TABLE dcu_contract ADD certificate_subsidiaries Bit NOT NULL
go

ALTER TABLE dcu_contract ADD certificate_employee Bit NOT NULL
go

ALTER TABLE dcu_contract ADD appendix_a Bit NOT NULL
go

ALTER TABLE dcu_contract ADD comment Nvarchar(max) NULL
go

ALTER TABLE dcu_contract ADD internal_comment Nvarchar(max) NULL
go

ALTER TABLE dcu_contract ADD advertising_subsidy Bit NOT NULL
go

ALTER TABLE dcu_contract ADD dealer_number_for_customer Varchar(10) NULL
go

ALTER TABLE dcu_contract ADD advertising_subsidy_type Char(1) NULL
        CONSTRAINT advertising_subsidy_type_check CHECK (advertising_subsidy_type in ('P', 'E'))
go

ALTER TABLE dcu_contract ADD global_advertising_subsidy Numeric(10,2) NULL
go



ALTER TABLE dcu_contract ADD CONSTRAINT check_dcu_contract_1 CHECK (((advertising_subsidy = 1) and (dealer_number_for_customer is not null) and
(advertising_subsidy_type is not null)) or
((advertising_subsidy = 0) and (dealer_number_for_customer is null) and
(advertising_subsidy_type is null) and (global_advertising_subsidy is null)))
go

CREATE INDEX idx_dcu_contract_4 ON dcu_contract (follow_up_contract_id)
go



ALTER TABLE lcu_contract_type ADD contract_usage_type Varchar(10) NOT NULL
go



ALTER TABLE dcu_contract_history ADD contract_state_changed_by Int NOT NULL
go

ALTER TABLE dcu_contract_history ADD contract_state_changed_at Datetime2(3) NOT NULL
go

ALTER TABLE dcu_contract_history ADD responsible_user_role_def_id Int NULL
go

CREATE INDEX idx_dcu_contract_history_3 ON dcu_contract_history (responsible_user_role_def_id)
go

CREATE INDEX idx_dcu_contract_history_4 ON dcu_contract_history (contract_state_changed_by)
go




CREATE TABLE lca_car_model
(
 car_model_id Int NOT NULL,
 mandant_id Int NOT NULL,
 car_model_code Varchar(30) NULL,
 car_model_name Nvarchar(100) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lca_car_model_1 ON lca_car_model (mandant_id)
go

ALTER TABLE lca_car_model ADD CONSTRAINT pk_lca_car_model PRIMARY KEY (car_model_id)
go

ALTER TABLE lca_car_model ADD CONSTRAINT ak_lca_car_model_1 UNIQUE (mandant_id,car_model_name)
go



CREATE TABLE lcu_contract_condition
(
 contract_condition_id Int NOT NULL,
 contract_type_id Int NOT NULL,
 valid_since Datetime2(3) NOT NULL,
 valid_until Datetime2(3) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lcu_contract_condition_1 ON lcu_contract_condition (contract_type_id)
go

ALTER TABLE lcu_contract_condition ADD CONSTRAINT pk_lcu_contract_condition PRIMARY KEY (contract_condition_id)
go

ALTER TABLE lcu_contract_condition ADD CONSTRAINT ak_lcu_contract_condition_1 UNIQUE (contract_type_id,valid_since)
go

ALTER TABLE lcu_contract_condition ADD CONSTRAINT ak_lcu_contract_condition_2 UNIQUE (contract_type_id,valid_until)
go



CREATE TABLE lcu_contract_condition_car_model
(
 contract_condition_car_model_id Int NOT NULL,
 contract_condition_id Int NOT NULL,
 car_model_id Int NOT NULL,
 active Bit NOT NULL,
 action_code Varchar(30) NULL,
 sort_order Int NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lcu_contract_condition_car_model_1 ON lcu_contract_condition_car_model (contract_condition_id)
go

CREATE INDEX idx_lcu_contract_condition_car_model_2 ON lcu_contract_condition_car_model (car_model_id)
go

ALTER TABLE lcu_contract_condition_car_model ADD CONSTRAINT pk_lcu_contract_condition_car_model PRIMARY KEY (contract_condition_car_model_id)
go

ALTER TABLE lcu_contract_condition_car_model ADD CONSTRAINT ak_lcu_contract_condition_car_model_1 UNIQUE (contract_condition_id,car_model_id)
go

ALTER TABLE lcu_contract_condition_car_model ADD CONSTRAINT ak_lcu_contract_condition_car_model_2 UNIQUE (contract_condition_id,sort_order)
go



CREATE TABLE lcu_contract_condition_car_model_bonus
(
 contract_condition_car_model_bonus_id Int NOT NULL,
 contract_condition_car_model_id Int NOT NULL,
 discount_from Numeric(4,2) NOT NULL,
 discount_to Numeric(4,2) NOT NULL,
 bonus Numeric(4,2) NOT NULL,
 is_default Bit NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL,
  CONSTRAINT check_lcu_contract_condition_car_model_bonus_1 CHECK ((discount_to >= discount_from) )
)
go

CREATE INDEX idx_lcu_contract_condition_car_model_bonus_1 ON lcu_contract_condition_car_model_bonus (contract_condition_car_model_id)
go

ALTER TABLE lcu_contract_condition_car_model_bonus ADD CONSTRAINT pk_lcu_contract_condition_car_model_bonus PRIMARY KEY (contract_condition_car_model_bonus_id)
go

ALTER TABLE lcu_contract_condition_car_model_bonus ADD CONSTRAINT ak_lcu_contract_condition_car_model_bonus_1 UNIQUE (contract_condition_car_model_id,discount_from)
go

ALTER TABLE lcu_contract_condition_car_model_bonus ADD CONSTRAINT ak_lcu_contract_condition_car_model_bonus_2 UNIQUE (contract_condition_car_model_id,discount_to)
go



CREATE TABLE dcu_contract_period
(
 contract_period_id Int NOT NULL,
 contract_id Int NOT NULL,
 contract_condition_id Int NOT NULL,
 valid_since Datetime2(3) NOT NULL,
 valid_until Datetime2(3) NOT NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dcu_contract_period_1 ON dcu_contract_period (contract_id)
go

CREATE INDEX idx_dcu_contract_period_2 ON dcu_contract_period (contract_condition_id)
go

ALTER TABLE dcu_contract_period ADD CONSTRAINT pk_dcu_contract_period PRIMARY KEY (contract_period_id)
go

ALTER TABLE dcu_contract_period ADD CONSTRAINT ak_dcu_contract_period_1 UNIQUE (contract_id,contract_condition_id)
go



CREATE TABLE dcu_contract_car_model_bonus
(
 contract_car_model_bonus_id Int NOT NULL,
 contract_period_id Int NOT NULL,
 contract_condition_car_model_id Int NOT NULL,
 car_count Int NULL,
 discount Numeric(4,2) NULL,
 bonus Numeric(4,2) NULL,
 advertising_subsidy Numeric(10,2) NULL,
 comment Nvarchar(max) NULL,
 create_date Datetime2(3) NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dcu_contract_car_model_bonus_1 ON dcu_contract_car_model_bonus (contract_period_id)
go

CREATE INDEX idx_dcu_contract_car_model_bonus_2 ON dcu_contract_car_model_bonus (contract_condition_car_model_id)
go

ALTER TABLE dcu_contract_car_model_bonus ADD CONSTRAINT pk_dcu_contract_car_model_bonus PRIMARY KEY (contract_car_model_bonus_id)
go

ALTER TABLE dcu_contract_car_model_bonus ADD CONSTRAINT ak_dcu_contract_car_model_bonus_1 UNIQUE (contract_period_id,contract_condition_car_model_id)
go


ALTER TABLE dcu_contract_history ADD CONSTRAINT rel_dcu_contract_history_3 FOREIGN KEY (responsible_user_role_def_id) REFERENCES lsy_user_role_def (user_role_def_id)
go
ALTER TABLE dcu_contract ADD CONSTRAINT rel_dcu_contract_4 FOREIGN KEY (follow_up_contract_id) REFERENCES dcu_contract (contract_id)
go
ALTER TABLE dcu_contract_history ADD CONSTRAINT rel_dcu_contract_history_4 FOREIGN KEY (contract_state_changed_by) REFERENCES dsy_user (user_id)
go
ALTER TABLE lca_car_model ADD CONSTRAINT rel_lca_car_model_1 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id)
go
ALTER TABLE lcu_contract_condition ADD CONSTRAINT rel_lcu_contract_condition_1 FOREIGN KEY (contract_type_id) REFERENCES lcu_contract_type (contract_type_id)
go
ALTER TABLE lcu_contract_condition_car_model ADD CONSTRAINT rel_lcu_contract_condition_car_model_1 FOREIGN KEY (contract_condition_id) REFERENCES lcu_contract_condition (contract_condition_id)
go
ALTER TABLE lcu_contract_condition_car_model ADD CONSTRAINT rel_lcu_contract_condition_car_model_2 FOREIGN KEY (car_model_id) REFERENCES lca_car_model (car_model_id)
go
ALTER TABLE lcu_contract_condition_car_model_bonus ADD CONSTRAINT rel_lcu_contract_condition_car_model_bonus_1 FOREIGN KEY (contract_condition_car_model_id) REFERENCES lcu_contract_condition_car_model (contract_condition_car_model_id)
go
ALTER TABLE dcu_contract_period ADD CONSTRAINT rel_dcu_contract_period_1 FOREIGN KEY (contract_id) REFERENCES dcu_contract (contract_id)
go
ALTER TABLE dcu_contract_period ADD CONSTRAINT rel_dcu_contract_period_2 FOREIGN KEY (contract_condition_id) REFERENCES lcu_contract_condition (contract_condition_id)
go
ALTER TABLE dcu_contract_car_model_bonus ADD CONSTRAINT rel_dcu_contract_car_model_bonus_1 FOREIGN KEY (contract_period_id) REFERENCES dcu_contract_period (contract_period_id)
go
ALTER TABLE dcu_contract_car_model_bonus ADD CONSTRAINT rel_dcu_contract_car_model_bonus_2 FOREIGN KEY (contract_condition_car_model_id) REFERENCES lcu_contract_condition_car_model (contract_condition_car_model_id)
go
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_13 FOREIGN KEY (last_contract_id) REFERENCES dcu_contract (contract_id)
go



CREATE FUNCTION resolveContractExtensionType (@aFollowUpContractId BigInt,
@aContractState Char(1),
 @aNewContractNotRequired Bit)
RETURNS char(1)
BEGIN
  DECLARE @contractExtensionType Char(1);     
  
  if (@aContractState = 'A') or (@aContractState = 'E') begin
    if (@aFollowUpContractId is not null) begin
      SET @contractExtensionType = 'E';
    end  
    else if (@aNewContractNotRequired = 1) begin
      SET @contractExtensionType = 'N';
    end
    else begin
      SET @contractExtensionType = 'P';
    end;
  
  end else
  begin
    SET @contractExtensionType = null;
  end;                         

  return @contractExtensionType;
END
go


CREATE VIEW v_contract_for_grid
 AS
  select
  c.contract_id as contract_id,       
  d.mandant_id as mandant_id, 
  c.customer_id as customer_id, 
  c.dealer_id as dealer_id,    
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
  0 as car_count   
  
from dcu_contract c
     join dcu_contract_history ch on (ch.contract_history_id = c.last_contract_history_id)
     join lcu_contract_type ct on (ct.contract_type_id = ch.contract_type_id)
     join dsy_user csu on (csu.user_id = ch.contract_state_changed_by)
     left outer join lsy_user_role_def urd on (urd.user_role_def_id = ch.responsible_user_role_def_id)
     join dcu_customer cu on (cu.customer_id = c.customer_id)
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(cu.preferred_sales_area_id, d.sales_area_id))
     left outer join dsy_user_sales_area usa on (usa.mandant_id = d.mandant_id and usa.sales_area_id = sa.sales_area_id and usa.responsible = 1)
     left outer join dsy_user u on (u.user_id = usa.user_id) 
go


ALTER VIEW v_customer_for_grid
 AS
  select 
  c.customer_id as customer_id, 
  d.dealer_id as dealer_id,   
  d.mandant_id as mandant_id,
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  c.city as city,
  c.zip as zip,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  dbo.resolveDisplayName(dp.first_name, dp.last_name) as responsible_dealer_person_name,
  dbo.resolveDisplayName(u.first_name, u.last_name) as responsible_sales_area_user_name,
  sa.sales_area_name as sales_area_name, 
  c.customer_type as customer_type,
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then 1 else 0 end as is_direct_customer_care,
  dbo.resolveCustomerRelationType(c.customer_id) as customer_relation_type, 
  ct.contract_type_name as contract_type_name,
  ch.contract_state as contract_state,
  co.valid_until as contract_valid_until
  
from dcu_customer c 
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join dsy_dealer_person dp on (dp.dealer_person_id = c.responsible_dealer_person_id)
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(c.preferred_sales_area_id, d.sales_area_id))
     left outer join dsy_user_sales_area usa on (usa.mandant_id = d.mandant_id and usa.sales_area_id = sa.sales_area_id and usa.responsible = 1)
     left outer join dsy_user u on (u.user_id = usa.user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)
     left outer join dcu_contract co on (co.contract_id = c.last_contract_id)
     left outer join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id)
     left outer join lcu_contract_type ct on (ct.contract_type_id = ch.contract_type_id)
     

go


