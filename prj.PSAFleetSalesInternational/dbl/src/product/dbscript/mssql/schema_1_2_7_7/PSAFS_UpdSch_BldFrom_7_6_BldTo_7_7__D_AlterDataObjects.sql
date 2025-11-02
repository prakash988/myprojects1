/*
  Alter database objects

  (c) 2019 Baader Computer, Roman Kunovsky

*/

ALTER VIEW v_external_car_for_grid
 AS
  select
  ec.external_car_id as external_car_id,
  ec.mandant_id as mandant_id,
  cba.car_bonus_application_id as car_bonus_application_id,
  cba.car_bonus_application_number as application_number,   
  cba.application_state as application_state,
  ct.contract_type_name as contract_type_name, 
  c.business_customer_number as business_customer_number,
  c.customer_name as customer_name,
  ec.order_number as order_number,
  ec.order_date as order_date,
  ec.production_order_number as production_order_number,
  ec.sales_contract_number as sales_contract_number,
  ec.sales_contract_date as sales_contract_date,
  ec.registration_date as registration_date,
  ec.vin as vin,
  ec.car_line_code as car_line_code,
  ec.car_line_name as car_line_name,
  ec.car_body_code as car_body_code,
  ec.car_design_code as car_design_code,
  ec.car_engine_type as car_engine_type,
  ec.car_gear_type as car_gear_type,
  ec.car_country_code as car_country_code,
  ec.car_customer_segment as car_customer_segment,
  ec.car_model_year as car_model_year,
  ec.car_model_year_version as car_model_year_version,
  ec.car_model_version as car_model_version,
  ec.car_external_equipment as car_external_equipment,
  ec.car_external_equipment_name as car_external_equipment_name,
  ec.car_external_colour_code as car_external_colour_code,
  ec.car_external_colour_name as car_external_colour_name,
  ec.car_internal_equipment as car_internal_equipment,
  ec.car_internal_equipment_name as car_internal_equipment_name,
  ec.car_internal_colour_code as car_internal_colour_code,
  ec.car_internal_colour_name as car_internal_colour_name,
  ecmv.car_fuel_code as car_fuel_code,
  ecmv.car_tax_code as car_tax_code,   
  ecmv.car_utilization_code as car_utilization_code, 
  (ec.car_line_code + ec.car_body_code + ec.car_design_code + ec.car_engine_type + ec.car_gear_type + ec.car_country_code + ec.car_customer_segment + ec.car_model_year + ec.car_model_year_version) as lcdv_code,
  ec.car_licence_plate as car_licence_plate,
  ec.customer_contract_usage_type as customer_contract_usage_type,
  ec.customer_care_type as customer_car_type,
  ec.customer_salutation_type as customer_salutation_type,
  ec.customer_name_1 as customer_name_1,
  ec.customer_name_2 as customer_name_2,
  ec.street_and_number as customer_street_and_number,
  ec.street_and_number_2 as customer_street_and_number_2,
  ec.city as customer_city,
  ec.zip as customer_zip,
  ec.region as customer_region,
  ec.country as customer_country,
  ec.phone as customer_phone,
  ec.birthday as customer_birthday,
  ec.dealer_number as dealer_number,
  ec.dealer_subsidiary_number as dealer_subsidiary_number,
  ec.salesman_number as salesman_number,
  ec.export_date as export_date
   
from eca_external_car ec  
     left outer join dca_car_bonus_application cba on (cba.external_car_id = ec.external_car_id)  
     left outer join dcu_customer c on (c.customer_id = cba.customer_id)
     left outer join dcu_contract_car_model_bonus ccmb on (ccmb.contract_car_model_bonus_id = cba.contract_car_model_bonus_id)
     left outer join lcu_contract_condition_car_model cccm on (cccm.contract_condition_car_model_id = ccmb.contract_condition_car_model_id)
     left outer join lcu_contract_condition cc on (cc.contract_condition_id = cccm.contract_condition_id)
     left outer join lcu_contract_type ct on (ct.contract_type_id = cc.contract_type_id)
     left outer join eca_external_car_model_version ecmv on (ecmv.mandant_id = ec.mandant_id and ecmv.lcdv_code = (ec.car_line_code + ec.car_body_code + ec.car_design_code + ec.car_engine_type + ec.car_gear_type + ec.car_country_code + ec.car_customer_segment + ec.car_model_year + ec.car_model_year_version))

go
