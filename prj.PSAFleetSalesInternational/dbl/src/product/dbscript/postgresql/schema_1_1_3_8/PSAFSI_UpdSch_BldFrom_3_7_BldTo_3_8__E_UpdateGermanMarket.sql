/*
  Update German "market" 

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_market
set is_ds_rrdi_shared_with_citroen = true
where market_id = 2;

insert into lsy_market_mandant (
  	market_mandant_id,
	market_id,
	mandant_id,
	external_mandant_code
)
values (
  24,
  2,
  4,
  'OV'
);

insert into dsy_system_configuration (
 system_configuration_id,	
 market_mandant_id,	
 new_customer_contract_minimal_customer_total_vehicle_count,
 new_customer_contract_minimal_contract_total_vehicle_count,
 usage_of_expired_protocol_in_days,
 opt_in_email_response_in_days,
 imported_car_model_set_name,
 profitability_study_progress_duration_in_minutes	
)
select 
 market_mandant_id - 10,	
 market_mandant_id - 10,	
 new_customer_contract_minimal_customer_total_vehicle_count,
 new_customer_contract_minimal_contract_total_vehicle_count,
 usage_of_expired_protocol_in_days,
 opt_in_email_response_in_days,
 imported_car_model_set_name,
 profitability_study_progress_duration_in_minutes
from dsy_system_configuration
where market_mandant_id = 34;

update dsy_system_configuration
set new_customer_contract_minimal_customer_total_vehicle_count = 0,
    new_customer_contract_minimal_contract_total_vehicle_count = 0,
    usage_of_expired_protocol_in_days = 365,
    opt_in_email_response_in_days = 45
where market_mandant_id in (21, 22, 23);


insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_import_supported,
  is_export_supported,
  export_file_name_pattern
)
select 
  external_system_configuration_id - 10,
  external_system_id,
  market_mandant_id - 10,
  case external_market_code when 'IT' then 'DE' else null end,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_import_supported,
  is_export_supported,
  case 
    when export_file_name_pattern like '%01%' then replace(export_file_name_pattern, '01', '13')
    when export_file_name_pattern like '%02%' then replace(export_file_name_pattern, '02', '14')
    when export_file_name_pattern like '%03%' then replace(export_file_name_pattern, '03', '15')
  end
from lsy_external_system_configuration
where market_mandant_id = 34;

update lsy_external_system_configuration
set export_file_name_pattern = case 
    when export_file_name_pattern like '%04%' then replace(export_file_name_pattern, '04', '13')
    when export_file_name_pattern like '%05%' then replace(export_file_name_pattern, '05', '14')
  end
where market_mandant_id in (21, 22, 23);

update lcu_customer_classification
set customer_classification_code = 'High',
    customer_classification_name = 'High'
where market_id = 2 and customer_classification_id = 201;

update lcu_customer_classification
set customer_classification_code = 'Low',
    customer_classification_name = 'Low'
where market_id = 2 and customer_classification_id = 202;

update lcu_customer_classification
set customer_classification_code = 'Medium',
    customer_classification_name = 'Medium'
where market_id = 2 and customer_classification_id = 203;

update dcu_customer
set customer_classification_id = 203
where customer_classification_id = 204;

delete from lcu_customer_classification
where customer_classification_id = 204;



commit;
