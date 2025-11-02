/*
  Alter database objects

  (c) 2016 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dsy_dealer ADD kam_sales_area_id Int NULL
go

CREATE INDEX idx_dsy_dealer_7 ON dsy_dealer (kam_sales_area_id)
go


EXEC sp_rename 'lsy_sales_area.is_virtual', 'is_kam_sales_area', 'COLUMN';
GO


EXEC sp_rename 'dcu_customer.preferred_sales_area_id', 'preferred_kam_sales_area_id', 'COLUMN';
GO

ALTER TABLE dcu_customer ADD kam_sales_area_id Int NULL
go

CREATE INDEX idx_dcu_customer_16 ON dcu_customer (kam_sales_area_id)
go


CREATE TABLE lsy_zip_sales_area
(
 zip_sales_area_id Int NOT NULL,
 sales_area_id Int NOT NULL,
 zip_rule Varchar(30) NOT NULL,
 included Bit NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_lsy_zip_sales_area_1 ON lsy_zip_sales_area (sales_area_id)
go

ALTER TABLE lsy_zip_sales_area ADD CONSTRAINT pk_lsy_zip_sales_area PRIMARY KEY (zip_sales_area_id)
go

CREATE TRIGGER tiu_lsy_zip_sales_area
  ON lsy_zip_sales_area
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE lsy_zip_sales_area SET change_date = CURRENT_TIMESTAMP FROM lsy_zip_sales_area as entity     INNER JOIN inserted as i ON entity.zip_sales_area_id = i.zip_sales_area_id END
go



ALTER VIEW v_dealer_for_grid
 AS
  select 
  d.dealer_id as dealer_id,   
  d.mandant_id as mandant_id,  
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  dbo.resolveDealerActivity(dst.status_code) as active,
  d.city as city,
  d.zip as zip,      
  kamsa.sales_area_name as kam_sales_area_name, 
  sa.sales_area_name as sales_area_name, 
  dbo.resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_sales_area_kam_user_name,
  dbo.resolveDisplayName(b2bu.first_name, b2bu.last_name) as responsible_sales_area_b2b_user_name,
  dt.used_car_dealer_type_name as used_car_dealer_type_name
  
from dsy_dealer d
     join lsy_dealer_status dst on (dst.dealer_status_id = d.dealer_status_id)  
     left outer join lsy_sales_area kamsa on (kamsa.sales_area_id = d.kam_sales_area_id)
     left outer join lsy_sales_area sa on (sa.sales_area_id = d.sales_area_id)
     left outer join dsy_user_sales_area kamusa on (kamusa.mandant_id = d.mandant_id and kamusa.sales_area_id = kamsa.sales_area_id and kamusa.responsibility_type = 'K')
     left outer join dsy_user kamu on (kamu.user_id = kamusa.user_id)   
     left outer join dsy_user_sales_area b2busa on (b2busa.mandant_id = d.mandant_id and b2busa.sales_area_id = sa.sales_area_id and b2busa.responsibility_type = 'B')
     left outer join dsy_user b2bu on (b2bu.user_id = b2busa.user_id)   
     left outer join lsy_used_car_dealer_type dt on (dt.used_car_dealer_type_id = d.used_car_dealer_type_id)
     
go

ALTER VIEW v_customer_for_grid
 AS
  select 
  c.customer_id as customer_id, 
  d.dealer_id as dealer_id,   
  d.mandant_id as mandant_id,
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  c.street as street,
  c.street_number as street_number,
  c.city as city,
  c.zip as zip,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  case when d.is_mandant_dealer = 1 then 0 else 1 end as is_local_dealer,
  case when d.is_mandant_dealer = 1 then dbo.resolveDisplayName(kamu.first_name, kamu.last_name) else dbo.resolveDisplayName(dp.first_name, dp.last_name) end as responsible_dealer_person_name,
  dbo.resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_sales_area_kam_user_name,
  dbo.resolveDisplayName(b2bu.first_name, b2bu.last_name) as responsible_sales_area_b2b_user_name,
  kamsa.sales_area_name as kam_sales_area_name, 
  sa.sales_area_name as sales_area_name, 
  c.customer_type as customer_type,
  cc.customer_classification_name as customer_classification_name, 
  c.customer_buy_phase_state as customer_buy_phase_state,
  case when c.customer_care_type = 'K' then 1 else 0 end as is_direct_customer_care,
  dbo.resolveCustomerRelationType(c.customer_id) as customer_relation_type, 
  c.vehicle_annual_demand as vehicle_annual_demand, 
  c.vehicle_annual_demand_for_mandant as vehicle_annual_demand_for_mandant, 
  ct.contract_type_name as contract_type_name,
  ch.contract_state as contract_state,
  co.valid_until as contract_valid_until
  
from dcu_customer c 
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     left outer join dsy_dealer_person dp on (dp.dealer_person_id = c.responsible_dealer_person_id)
     left outer join lsy_sales_area kamsa on (kamsa.sales_area_id = coalesce(c.preferred_kam_sales_area_id, c.kam_sales_area_id))
     left outer join lsy_sales_area sa on (sa.sales_area_id = d.sales_area_id)
     left outer join dsy_user_sales_area kamusa on (kamusa.mandant_id = d.mandant_id and kamusa.sales_area_id = kamsa.sales_area_id and kamusa.responsibility_type = 'K')
     left outer join dsy_user kamu on (kamu.user_id = kamusa.user_id)   
     left outer join dsy_user_sales_area b2busa on (b2busa.mandant_id = d.mandant_id and b2busa.sales_area_id = sa.sales_area_id and b2busa.responsibility_type = 'B')
     left outer join dsy_user b2bu on (b2bu.user_id = b2busa.user_id)   
     left outer join lcu_customer_classification cc on (cc.customer_classification_id = c.customer_classification_id)
     left outer join dcu_customer mc on (mc.customer_id = c.master_customer_id)
     left outer join dcu_contract co on (co.contract_id = (case when mc.customer_id is not null then mc.last_contract_id else c.last_contract_id end))
     left outer join dcu_contract_history ch on (ch.contract_history_id = co.last_contract_history_id)
     left outer join lcu_contract_type ct on (ct.contract_type_id = ch.contract_type_id)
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
  dbo.resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_sales_area_kam_user_name,
  dbo.resolveDisplayName(b2bu.first_name, b2bu.last_name) as responsible_sales_area_b2b_user_name,
  kamsa.sales_area_name as kam_sales_area_name,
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
     left outer join lsy_sales_area kamsa on (kamsa.sales_area_id = coalesce(cu.preferred_kam_sales_area_id, cu.kam_sales_area_id))
     left outer join lsy_sales_area sa on (sa.sales_area_id = d.sales_area_id)
     left outer join dsy_user_sales_area kamusa on (kamusa.mandant_id = d.mandant_id and kamusa.sales_area_id = kamsa.sales_area_id and kamusa.responsibility_type = 'K')
     left outer join dsy_user kamu on (kamu.user_id = kamusa.user_id)  
     left outer join dsy_user_sales_area b2busa on (b2busa.mandant_id = d.mandant_id and b2busa.sales_area_id = d.sales_area_id and b2busa.responsibility_type = 'B')
     left outer join dsy_user b2bu on (b2bu.user_id = b2busa.user_id)  
     
where cu.master_customer_id is null     
go

ALTER VIEW v_contract_employee_certificate_for_grid
 AS
  select
  cec.contract_employee_certificate_id as contract_employee_certificate_id,
  cec.contract_id as contract_id,
  co.customer_id as customer_id,
  cec.certificate_number as certificate_number,
  cec.valid_until as valid_until,
  dbo.resolveDisplayName(cec.first_name, cec.last_name) as employee_name,   
  cec.street as street,
  cec.street_number as street_number,
  cec.city as city,
  cec.zip as zip,  
  dbo.resolveDisplayName(gu.first_name, gu.last_name) as generated_by_user_name,
  cec.generated_at as generated_at,
  cec.is_used as is_used
  
from dcu_contract_employee_certificate cec
     join dcu_contract co on (co.contract_id = cec.contract_id)  
     join dsy_user gu on (gu.user_id = cec.generated_by)
go

ALTER VIEW v_customer_user_for_grid
 AS
  select 
  cu.customer_user_id as customer_user_id,
  u.user_id as user_id,
  cu.customer_id as customer_id,
  d.mandant_id as mandant_id,   
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,  
  s.salutation_name as salutation,
  u.first_name as first_name,
  u.last_name as last_name,
  cu.job_name as job_name,
  cu.street as street,
  cu.street_number as street_number,
  cu.city as city,
  cu.zip as zip,
  cu.business_phone as business_phone,
  cu.fax as fax,
  u.email as email,
  ur.user_role_code as user_role_code,
  dbo.resolveDisplayName(cuu.first_name, cuu.last_name) as created_by_user_name,
  cu.create_date as created_at,
  case when u.active = 1 and cu.first_login_date is not null then 1 else 0 end as active
  
from dcu_customer_user cu
     join dsy_user u on (u.user_id = cu.user_id)
     join dcu_customer c on (c.customer_id = cu.customer_id)
     join dsy_dealer d on (d.dealer_id = c.dealer_id)
     join lsy_salutation s on (s.salutation_id = cu.salutation_id)
     left outer join (
       select ur.user_id, urd.user_role_code, m.mandant_id
       from dsy_user_role ur
            join lsy_user_role_def urd on (urd.user_role_def_id = ur.user_role_def_id)
            join lsy_mandant m on (m.mandant_id = ur.mandant_id)
     ) ur on (ur.user_id = u.user_id and ur.mandant_id = d.mandant_id)
     left outer join dsy_user cuu on (cuu.user_id = cu.create_user_id)

go


ALTER TABLE dsy_dealer ADD CONSTRAINT rel_dsy_dealer_7 FOREIGN KEY (kam_sales_area_id) REFERENCES lsy_sales_area (sales_area_id)
go
ALTER TABLE dcu_customer ADD CONSTRAINT rel_dcu_customer_16 FOREIGN KEY (kam_sales_area_id) REFERENCES lsy_sales_area (sales_area_id)
go
ALTER TABLE lsy_zip_sales_area ADD CONSTRAINT rel_lsy_zip_sales_area_1 FOREIGN KEY (sales_area_id) REFERENCES lsy_sales_area (sales_area_id)
go

