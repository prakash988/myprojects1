/*
  Alter database objects

  (c) 2019 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dca_car_bonus_application DROP CONSTRAINT rel_dca_car_bonus_application_11
go

DROP INDEX idx_dca_car_bonus_application_11 ON dca_car_bonus_application
go

ALTER TABLE dca_car_bonus_application DROP COLUMN external_bank_product_id
go



ALTER TABLE esy_external_bank_product DROP CONSTRAINT ak_esy_external_bank_product_1
go

ALTER TABLE esy_external_bank_product ADD amount Numeric(10,2) NULL
go

ALTER TABLE esy_external_bank_product ADD deleted Bit NOT NULL
go

ALTER TABLE esy_external_bank_product ADD CONSTRAINT ak_esy_external_bank_product_1 UNIQUE (bank_product_number)
go




CREATE TABLE dca_car_bonus_application_bank_product
(
 car_bonus_application_bank_product_id Int NOT NULL,
 car_bonus_application_id Int NOT NULL,
 external_bank_product_id Int NOT NULL,
 create_date Datetime2(3) DEFAULT CURRENT_TIMESTAMP NULL,
 create_user_id Int NULL,
 change_date Datetime2(3) NULL,
 change_user_id Int NULL
)
go

CREATE INDEX idx_dca_car_bonus_application_bank_product_1 ON dca_car_bonus_application_bank_product (car_bonus_application_id)
go

CREATE UNIQUE INDEX uidx_dca_car_bonus_application_bank_product_1 ON dca_car_bonus_application_bank_product (external_bank_product_id)
go

ALTER TABLE dca_car_bonus_application_bank_product ADD CONSTRAINT pk_dca_car_bonus_application_bank_product PRIMARY KEY (car_bonus_application_bank_product_id)
go

CREATE TRIGGER tiu_dca_car_bonus_application_bank_product
  ON dca_car_bonus_application_bank_product
  AFTER INSERT, UPDATE
  AS
BEGIN  UPDATE dca_car_bonus_application_bank_product SET change_date = CURRENT_TIMESTAMP FROM dca_car_bonus_application_bank_product as entity     INNER JOIN inserted as i ON entity.car_bonus_application_bank_product_id = i.car_bonus_application_bank_product_id END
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
  dbo.resolveDisplayName(b2bu.first_name, b2bu.last_name) as responsible_sales_area_b2b_user_name,
  (select sum(cvs.total_vehicle_count) from dcu_customer_vehicle_segment cvs join lca_vehicle_segment vs on (cvs.vehicle_segment_id = vs.vehicle_segment_id) where cvs.customer_id = c.customer_id and vs.is_estimated_total = 0) as total_vehicle_count,
  (select cvs.total_vehicle_count from dcu_customer_vehicle_segment cvs join lca_vehicle_segment vs on (cvs.vehicle_segment_id = vs.vehicle_segment_id) where cvs.customer_id = c.customer_id and vs.is_estimated_total = 1) as estimated_total_vehicle_count,
  d.dealer_number as dealer_number,
  d.dealer_name as dealer_name,
  cba.car_bonus_application_number as application_number,   
  cba.application_state as application_state,
  case cba.application_state
    when 'E' then dbo.resolveCarBonusApplicationFaults(cba.car_bonus_application_id)
    else null
  end as application_faults,
  cba.is_charged_back as is_charged_back, 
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
  cba.bank_product_number as bank_product_number, 
  (select sum(cbap.amount) from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'C') as amount,   
  (select cbap.payment_number from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_payment_id = (select max(cbap2.car_bonus_application_payment_id) from dca_car_bonus_application_payment cbap2 where cbap2.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'C' and 
        (cbap2.payment_date = (select max(cbap3.payment_date) from dca_car_bonus_application_payment cbap3 where cbap3.car_bonus_application_id = cba.car_bonus_application_id and cbap3.payment_type = 'C')))) as payment_number,
  (select max(cbap.payment_date) from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'C') as payment_date,
  case when ((select count(cbap.car_bonus_application_payment_id) from dca_car_bonus_application_payment cbap where cbap.car_bonus_application_id = cba.car_bonus_application_id and cbap.payment_type = 'C') > 1) then 1 else 0 end as is_more_payments,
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
     left outer join lsy_sales_area sa on (sa.sales_area_id = coalesce(d.preferred_sales_area_id, d.sales_area_id))
     left outer join dsy_user_sales_area kamusa on (kamusa.mandant_id = d.mandant_id and kamusa.sales_area_id = kamsa.sales_area_id and kamusa.responsibility_type = 'K')
     left outer join dsy_user kamu on (kamu.user_id = kamusa.user_id)   
     left outer join dsy_user_sales_area b2busa on (b2busa.mandant_id = d.mandant_id and b2busa.sales_area_id = sa.sales_area_id and b2busa.responsibility_type = 'B')
     left outer join dsy_user b2bu on (b2bu.user_id = b2busa.user_id)   
     left outer join dsy_user u on (u.user_id = cba.create_user_id)    
     left outer join esy_sso_user su on (su.user_id = u.user_id)
     left outer join dsy_dealer_person dp on (dp.sso_user_id = su.sso_user_id)
     left outer join dsy_dealer dpd on (dpd.dealer_id = dp.dealer_id)
     left outer join lsy_sales_area dpdsa on (dpdsa.sales_area_id = coalesce(dpd.preferred_sales_area_id, dpd.sales_area_id))
     left outer join eca_external_car ec on (ec.external_car_id = cba.external_car_id)  


go

ALTER TABLE dca_car_bonus_application_bank_product ADD CONSTRAINT rel_dca_car_bonus_application_bank_product_1 FOREIGN KEY (car_bonus_application_id) REFERENCES dca_car_bonus_application (car_bonus_application_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go
ALTER TABLE dca_car_bonus_application_bank_product ADD CONSTRAINT rel_dca_car_bonus_application_bank_product_2 FOREIGN KEY (external_bank_product_id) REFERENCES esy_external_bank_product (external_bank_product_id) ON UPDATE NO ACTION ON DELETE NO ACTION
go

