/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/




ALTER TABLE dca_car_bonus_application_payment ADD external_payment_ident Varchar(30) NULL
go

ALTER TABLE dca_car_bonus_application_payment ADD dealer_number Varchar(10) NULL
go

ALTER TABLE dca_car_bonus_application_payment ADD invoice_number Varchar(30) NULL
go

ALTER TABLE dca_car_bonus_application_payment ADD invoice_date Datetime2(3) NULL
go

ALTER TABLE dca_car_bonus_application_payment ADD car_price Numeric(10,2) NULL
go

ALTER TABLE dca_car_bonus_application_payment ADD action_code Varchar(30) NULL
go

ALTER TABLE dca_car_bonus_application_payment ADD action_description Nvarchar(100) NULL
go

ALTER TABLE dca_car_bonus_application_payment ADD external_payment_created_at Datetime2(3) NULL
go


begin transaction
go

update dca_car_bonus_application_payment
set external_payment_ident = car_bonus_application_payment_id
go 

commit;
go


ALTER TABLE dca_car_bonus_application_payment ALTER COLUMN external_payment_ident Varchar(30) NOT NULL
go




ALTER TABLE dca_car_bonus_application_payment ADD CONSTRAINT ak_dca_car_bonus_application_payment_1 UNIQUE (external_payment_ident)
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
    (select max(cp.contract_period_id) from dcu_contract_period cp where (cp.contract_id = c.contract_id) and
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

