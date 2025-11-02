/*
  Alter database objects

  (c) 2019 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dca_car_bonus_application ADD mandant_id Int NULL
go

ALTER TABLE dca_car_bonus_application ADD order_number_index Int NULL
go

ALTER TABLE dca_car_bonus_application ADD application_state Char(1) NULL
        CONSTRAINT car_bonus_application_state_check CHECK (application_state in ('A', 'R', 'F', 'T', 'L', 'P', 'D'))
go

ALTER TABLE dca_car_bonus_application DROP CONSTRAINT check_dca_car_bonus_application_1
go


begin transaction
go

update cba
set cba.mandant_id = cbag.mandant_id,
    cba.application_state = cbag.application_state,
	cba.order_number_index = case when deleted = 0 then 0 else 1 end

from dca_car_bonus_application cba
     join v_car_bonus_application_for_grid cbag on (cbag.car_bonus_application_id = cba.car_bonus_application_id)

commit
go


begin transaction
go

update cba
set cba.order_number = ec.order_number

from dca_car_bonus_application cba
     join eca_external_car ec on (ec.external_car_id = cba.external_car_id) 
where cba.order_number is null     

commit
go



begin transaction
go

update cba
set cba.order_number = coalesce((select ec.order_number from eca_external_car ec where (ec.mandant_id = cba.mandant_id and ec.vin like ('%' + cba.short_vin))), substring(short_vin, 1, 6))

from dca_car_bonus_application cba
where cba.order_number is null     

commit
go



begin transaction
go

update cba
set cba.order_number_index = x.order_number_index 
from dca_car_bonus_application cba
     join (
       select cba.car_bonus_application_id, 
              (ROW_NUMBER() OVER(PARTITION BY cba.mandant_id, cba.order_number ORDER BY car_bonus_application_id)) as order_number_index
       from dca_car_bonus_application cba
       where cba.deleted = 1) x on (x.car_bonus_application_id = cba.car_bonus_application_id);     

commit
go


ALTER TABLE dca_car_bonus_application ALTER COLUMN mandant_id Int NOT NULL
go

ALTER TABLE dca_car_bonus_application ALTER COLUMN order_number Varchar(6) NOT NULL
go

ALTER TABLE dca_car_bonus_application ALTER COLUMN order_number_index Int NOT NULL
go

ALTER TABLE dca_car_bonus_application ALTER COLUMN application_state Char(1) NOT NULL

ALTER TABLE dca_car_bonus_application ADD CONSTRAINT check_dca_car_bonus_application_1 CHECK ((deleted = 0 and order_number_index = 0) or
(deleted = 1 and order_number_index > 0))
go


CREATE INDEX idx_dca_car_bonus_application_6 ON dca_car_bonus_application (mandant_id)
go

ALTER TABLE dca_car_bonus_application ADD CONSTRAINT ak_dca_car_bonus_application_1 UNIQUE (mandant_id,order_number,order_number_index)
go




ALTER TABLE lcu_contract_condition_special_bonus ADD is_bank_product Bit NULL
go


begin transaction
go

update lcu_contract_condition_special_bonus
set is_bank_product = (case when action_name like '%Bankprodukte%' then 1 else 0 end)
go

commit
go


ALTER TABLE lcu_contract_condition_special_bonus ALTER COLUMN is_bank_product Bit NOT NULL
go




ALTER TABLE dsy_system_configuration ADD advertising_subsidy_export_since Datetime2(3) NULL
go

begin transaction
go

update dsy_system_configuration
set advertising_subsidy_export_since = case when mandant_id = 1 then '2014-01-01 00:00:00.000' else '2019-01-01 00:00:00.000' end;

commit
go

ALTER TABLE dsy_system_configuration ALTER COLUMN advertising_subsidy_export_since Datetime2(3) NOT NULL
go



ALTER VIEW v_car_bonus_application_for_grid
 AS
  select
  cba.car_bonus_application_id as car_bonus_application_id,
  cba.mandant_id as mandant_id,
  d.dealer_id as dealer_id,
  c.customer_id as customer_id, 
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  dbo.resolveDisplayName(kamu.first_name, kamu.last_name) as responsible_sales_area_kam_user_name,
  (select sum(cvs.total_vehicle_count) from dcu_customer_vehicle_segment cvs join lca_vehicle_segment vs on (cvs.vehicle_segment_id = vs.vehicle_segment_id) where cvs.customer_id = c.customer_id and vs.is_estimated_total = 0) as total_vehicle_count,
  (select cvs.total_vehicle_count from dcu_customer_vehicle_segment cvs join lca_vehicle_segment vs on (cvs.vehicle_segment_id = vs.vehicle_segment_id) where cvs.customer_id = c.customer_id and vs.is_estimated_total = 1) as estimated_total_vehicle_count,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  cba.car_bonus_application_number as application_number,   
  dbo.resolveCarBonusApplicationState(cba.car_bonus_application_id) as application_state,
  cba.create_date as application_created_at,   
  dbo.resolveDisplayName(u.first_name, u.last_name) as application_created_by_user_name,  
  su.user_ident as application_created_by_user_ident,
  dpd.dealer_number as application_created_by_dealer_number,
  dpdsa.sales_area_name as application_created_by_sales_area_name, 
  ct.contract_type_name as contract_type_name, 
  cba.sales_contract_date as sales_contract_date,
  coalesce(ec.sales_contract_date, cba.sales_contract_date) as current_sales_contract_date,
  cba.short_vin as short_vin,
  cba.order_number as order_number,
  cm.car_model_name as car_model_name,
  cba.discount as discount,
  cba.bonus as bonus,
  cba.employee_certificate_number as employee_certificate_number,   
  (select sum(cbap2.amount) from dca_car_bonus_application_payment cbap2 where cbap2.car_bonus_application_id = cba.car_bonus_application_id) as amount,   
  cbap.payment_number as payment_number, 
  cbap.payment_date as payment_date, 
  case when ((select count(cbap2.car_bonus_application_payment_id) from dca_car_bonus_application_payment cbap2 where cbap2.car_bonus_application_id = cba.car_bonus_application_id) > 1) then 1 else 0 end as is_more_payments,
  ec.external_car_id as external_car_id,
  ec.order_number as external_order_number,
  ec.production_order_number as external_production_order_number,
  ec.order_date as external_order_date,
  ec.sales_contract_number as external_sales_contract_number,
  ec.sales_contract_date as external_sales_contract_date,
  ec.registration_date as external_registration_date,
  ec.vin as external_vin,
  ec.car_line_code as external_car_line_code,
  ec.car_line_name as external_car_line_name,
  ec.car_body_code as external_car_body_code,
  ec.car_design_code as external_car_design_code,
  ec.car_engine_type as external_car_engine_type,
  ec.car_gear_type as external_car_gear_type,
  ec.car_country_code as external_car_country_code,
  ec.car_customer_segment as external_car_customer_segment,
  ec.car_model_year as external_car_model_year,
  ec.car_model_year_version as external_car_model_year_version,
  ec.car_model_version as external_car_model_version,
  ec.car_external_equipment as external_car_external_equipment,
  ec.car_external_equipment_name as external_car_external_equipment_name,
  ec.car_external_colour_code as external_car_external_colour_code,
  ec.car_external_colour_name as external_car_external_colour_name,
  ec.car_internal_equipment as external_car_internal_equipment,
  ec.car_internal_equipment_name as external_car_internal_equipment_name,
  ec.car_internal_colour_code as external_car_internal_colour_code,
  ec.car_internal_colour_name as external_car_internal_colour_name,
  (ec.car_line_code + ec.car_body_code + ec.car_design_code + ec.car_engine_type + ec.car_gear_type + ec.car_country_code + ec.car_customer_segment + ec.car_model_year + ec.car_model_version) as external_car_version,
  ec.car_licence_plate as external_car_licence_plate,
  ec.customer_contract_usage_type as external_customer_contract_usage_type,
  ec.customer_care_type as external_customer_car_type,
  ec.customer_salutation_type as external_customer_salutation_type,
  dbo.resolveDisplayName(ec.customer_name_2, ec.customer_name_1) as external_customer_name,  
  ec.customer_name_1 as external_customer_name_1,
  ec.customer_name_2 as external_customer_name_2,
  ec.street_and_number as external_customer_street_and_number,
  ec.street_and_number_2 as external_customer_street_and_number_2,
  ec.city as external_customer_city,
  ec.zip as external_customer_zip,
  ec.region as external_customer_region,
  ec.country as external_customer_country,
  ec.phone as external_customer_phone,
  ec.birthday as external_customer_birthday,
  ec.dealer_number as external_dealer_number,
  ec.dealer_subsidiary_number as external_dealer_subsidiary_number,
  ec.salesman_number as external_salesman_number
   
from dca_car_bonus_application cba
     join dcu_customer c on (c.customer_id = cba.customer_id)
     join dsy_dealer d on (d.dealer_id = cba.dealer_id)
     join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
     join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     join lcu_contract_condition cc on (cc.contract_condition_id = cccm.contract_condition_id)
     join lcu_contract_type ct on (ct.contract_type_id = cc.contract_type_id)
     join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
     left outer join lsy_sales_area kamsa on (kamsa.sales_area_id = coalesce(c.preferred_kam_sales_area_id, c.kam_sales_area_id))
     left outer join dsy_user_sales_area kamusa on (kamusa.mandant_id = d.mandant_id and kamusa.sales_area_id = kamsa.sales_area_id and kamusa.responsibility_type = 'K')
     left outer join dsy_user kamu on (kamu.user_id = kamusa.user_id)   
     left outer join dsy_user u on (u.user_id = cba.create_user_id)    
     left outer join esy_sso_user su on (su.user_id = u.user_id)
     left outer join dsy_dealer_person dp on (dp.sso_user_id = su.sso_user_id)
     left outer join dsy_dealer dpd on (dpd.dealer_id = dp.dealer_id)
     left outer join lsy_sales_area dpdsa on (dpdsa.sales_area_id = coalesce(dpd.preferred_sales_area_id, dpd.sales_area_id))
     left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)  
     left outer join dca_car_bonus_application_payment cbap on (cbap.car_bonus_application_id = cba.car_bonus_application_id)
where (cbap.car_bonus_application_payment_id is null) or 
      (cbap.car_bonus_application_payment_id = (select max(cbap2.car_bonus_application_payment_id) from dca_car_bonus_application_payment cbap2 where cbap2.car_bonus_application_id = cba.car_bonus_application_id and 
        (cbap2.payment_date = (select max(cbap3.payment_date) from dca_car_bonus_application_payment cbap3 where cbap3.car_bonus_application_id = cba.car_bonus_application_id))))


go


ALTER TABLE dca_car_bonus_application ADD CONSTRAINT rel_dca_car_bonus_application_6 FOREIGN KEY (mandant_id) REFERENCES lsy_mandant (mandant_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
