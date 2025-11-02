/*
  Inserts Italy "market" 

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lsy_market_mandant (
  	market_mandant_id,
	market_id,
	mandant_id
)
values (
  31,
  3,
  1	
);

insert into lsy_market_mandant (
  	market_mandant_id,
	market_id,
	mandant_id
)
values (
  32,
  3,
  2	
);

insert into lsy_market_mandant (
  	market_mandant_id,
	market_id,
	mandant_id
)
values (
  33,
  3,
  3	
);

insert into dsy_system_configuration (
 system_configuration_id,	
 market_mandant_id,	
 new_customer_contract_minimal_customer_total_vehicle_count,
 new_customer_contract_minimal_contract_total_vehicle_count,
 usage_of_expired_customer_contract_in_days,
 opt_in_email_response_in_days,
 max_diff_between_application_and_sales_contract_date_in_days,
 max_diff_between_application_and_sales_contract_date_warning,
 max_diff_between_new_application_and_missing_ext_car_in_days,
 min_diff_between_ext_car_first_reg_date_and_app_exp_in_days ,
 advertising_subsidy_export_since,
 profleets_contract_export_since,
 profleets_application_export_since,
 customer_contract_period_split_required_since,
 last_dialog_import_at
)
select 
  5,
  31,
 new_customer_contract_minimal_customer_total_vehicle_count,
 new_customer_contract_minimal_contract_total_vehicle_count,
 usage_of_expired_customer_contract_in_days,
 opt_in_email_response_in_days,
 max_diff_between_application_and_sales_contract_date_in_days,
 max_diff_between_application_and_sales_contract_date_warning,
 max_diff_between_new_application_and_missing_ext_car_in_days,
 min_diff_between_ext_car_first_reg_date_and_app_exp_in_days ,
 advertising_subsidy_export_since,
 profleets_contract_export_since,
 profleets_application_export_since,
 customer_contract_period_split_required_since,
 last_dialog_import_at
from dsy_system_configuration
where system_configuration_id = 3;

insert into dsy_system_configuration (
 system_configuration_id,	
 market_mandant_id,	
 new_customer_contract_minimal_customer_total_vehicle_count,
 new_customer_contract_minimal_contract_total_vehicle_count,
 usage_of_expired_customer_contract_in_days,
 opt_in_email_response_in_days,
 max_diff_between_application_and_sales_contract_date_in_days,
 max_diff_between_application_and_sales_contract_date_warning,
 max_diff_between_new_application_and_missing_ext_car_in_days,
 min_diff_between_ext_car_first_reg_date_and_app_exp_in_days ,
 advertising_subsidy_export_since,
 profleets_contract_export_since,
 profleets_application_export_since,
 customer_contract_period_split_required_since,
 last_dialog_import_at
)
select 
  6,
  32,
 new_customer_contract_minimal_customer_total_vehicle_count,
 new_customer_contract_minimal_contract_total_vehicle_count,
 usage_of_expired_customer_contract_in_days,
 opt_in_email_response_in_days,
 max_diff_between_application_and_sales_contract_date_in_days,
 max_diff_between_application_and_sales_contract_date_warning,
 max_diff_between_new_application_and_missing_ext_car_in_days,
 min_diff_between_ext_car_first_reg_date_and_app_exp_in_days ,
 advertising_subsidy_export_since,
 profleets_contract_export_since,
 profleets_application_export_since,
 customer_contract_period_split_required_since,
 last_dialog_import_at
from dsy_system_configuration
where system_configuration_id = 3;

insert into dsy_system_configuration (
 system_configuration_id,	
 market_mandant_id,	
 new_customer_contract_minimal_customer_total_vehicle_count,
 new_customer_contract_minimal_contract_total_vehicle_count,
 usage_of_expired_customer_contract_in_days,
 opt_in_email_response_in_days,
 max_diff_between_application_and_sales_contract_date_in_days,
 max_diff_between_application_and_sales_contract_date_warning,
 max_diff_between_new_application_and_missing_ext_car_in_days,
 min_diff_between_ext_car_first_reg_date_and_app_exp_in_days ,
 advertising_subsidy_export_since,
 profleets_contract_export_since,
 profleets_application_export_since,
 customer_contract_period_split_required_since,
 last_dialog_import_at
)
select 
  7,
  33,
 new_customer_contract_minimal_customer_total_vehicle_count,
 new_customer_contract_minimal_contract_total_vehicle_count,
 usage_of_expired_customer_contract_in_days,
 opt_in_email_response_in_days,
 max_diff_between_application_and_sales_contract_date_in_days,
 max_diff_between_application_and_sales_contract_date_warning,
 max_diff_between_new_application_and_missing_ext_car_in_days,
 min_diff_between_ext_car_first_reg_date_and_app_exp_in_days ,
 advertising_subsidy_export_since,
 profleets_contract_export_since,
 profleets_application_export_since,
 customer_contract_period_split_required_since,
 last_dialog_import_at
from dsy_system_configuration
where system_configuration_id = 3;


insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_import_supported,
  is_export_supported
)
values (
  4031,
  4,
  31,
  'IT',
  'AP',
  null,
  true,
  false
);

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_import_supported,
  is_export_supported
)
values (
  4032,
  4,
  32,
  'IT',
  'AC',
  null,
  true,
  false
);

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_import_supported,
  is_export_supported
)
values (
  4033,
  4,
  33,
  'IT',
  'DS',
  null,
  true,
  false
);

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_import_supported,
  is_export_supported
)
values (
  9031,
  9,
  31,
  'IT',
  'AP',
  'P',
  true,
  false
);

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_import_supported,
  is_export_supported
)
values (
  9032,
  9,
  32,
  'IT',
  'AC',
  'C',
  true,
  false
);

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_import_supported,
  is_export_supported
)
values (
  9033,
  9,
  33,
  'IT',
  'AC',
  'S',
  true,
  false
);

update lsy_external_system_configuration
set external_mandant_subsidiary_code = 'G'
where external_system_configuration_id = 9034;



update lsy_external_system_configuration
set external_mandant_subsidiary_code = 'P'
where external_system_configuration_id = 9021;

update lsy_external_system_configuration
set external_mandant_subsidiary_code = 'C'
where external_system_configuration_id = 9022;

update lsy_external_system_configuration
set external_mandant_subsidiary_code = 'S'
where external_system_configuration_id = 9023;


insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_import_supported,
  is_export_supported
)
values (
  11031,
  11,
  31,
  'IT',
  'AP',
  null,
  false,
  true
);

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_import_supported,
  is_export_supported
)
values (
  11032,
  11,
  32,
  'IT',
  'AC',
  'AC',
  false,
  true
);

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_import_supported,
  is_export_supported
)
values (
  11033,
  11,
  33,
  'IT',
  'AC',
  'AC',
  false,
  true
);

insert into lsy_external_system_configuration (
  external_system_configuration_id,
  external_system_id,
  market_mandant_id,
  external_market_code,
  external_mandant_code,
  external_mandant_subsidiary_code,
  is_import_supported,
  is_export_supported
)
values (
  11034,
  11,
  34,
  'IT',
  'OV',
  null,
  false,
  true
);


insert into lcu_customer_branch_group (
  customer_branch_group_id,
  market_id,
  customer_branch_group_code,
  customer_branch_group_name
)
values (
  3,
  3,
  '3',
  'ITALY - customer branches'	
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active	
)
values (
  3001,
  3,
  'AHKA-EUKI8',
  'Automotive',
  true	
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active	
)
values (
  3002,
  3,
  'AHKA-TFWM7',
  'Chemicals & Petroleum',
  true	
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active	
)
values (
  3003,
  3,
  'AHKA-TFWM9',
  'Conglomerate',
  true	
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active	
)
values (
  3004,
  3,
  'AHKA-TFWMB',
  'Consulting & Services',
  true	
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active	
)
values (
  3005,
  3,
  'AHKA-TFZX9',
  'Energy to beg/Provider',
  true	
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active	
)
values (
  3006,
  3,
  'AHKA-TFZXB',
  'Engineering & Construction',
  true	
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active	
)
values (
  3007,
  3,
  'AHKA-TFZXE',
  'Financial & Insurance services',
  true	
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active	
)
values (
  3008,
  3,
  'AHKA-TFZXG',
  'Food Industry/Beverage',
  true	
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active	
)
values (
  3009,
  3,
  'AHKA-TFZXI',
  'Grocery/Retail/Distribution',
  true	
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active	
)
values (
  3010,
  3,
  'AHKA-TG01G',
  'IT & Electronics',
  true	
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active	
)
values (
  3011,
  3,
  'AHKA-TG01I',
  'Logistics/Transport',
  true	
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active	
)
values (
  3012,
  3,
  'AHKA-EUKIJ',
  'Not-profit',
  true	
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active	
)
values (
  3013,
  3,
  'AHKA-TG01L',
  'Others',
  true	
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active	
)
values (
  3014,
  3,
  'AHKA-TG01N',
  'Pharmaceutical Industries/Cosmetics',
  true	
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active	
)
values (
  3015,
  3,
  'AHKA-EUKIK',
  'Sector public',
  true	
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active	
)
values (
  3016,
  3,
  'AHKA-TG02T',
  'Telecom/Media/Communication',
  true	
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  active	
)
values (
  3017,
  3,
  'AHKA-TG02V',
  'Tourism/Hostelry',
  true	
);



insert into lcu_customer_classification (
	customer_classification_id,
	market_id,
	customer_classification_code,
	customer_classification_name,
	customer_care_type
)
values (
  301,
  3,
  'High',
  'High',
  'K'	
);

insert into lcu_customer_classification (
	customer_classification_id,
	market_id,
	customer_classification_code,
	customer_classification_name,
	customer_care_type
)
values (
  302,
  3,
  'Low',
  'Low',
  'K'	
);


insert into lcu_customer_classification (
	customer_classification_id,
	market_id,
	customer_classification_code,
	customer_classification_name,
	customer_care_type
)
values (
  303,
  3,
  'Medium',
  'Medium',
  'K'	
);


insert into lcu_customer_traffic_light (
  customer_traffic_light_id,
  customer_traffic_light_code,
  customer_traffic_light_name,
  is_international,
  color
)
values (
  101,
  'Green',
  'Green',
  false,
  '#02FF02'	
);

insert into lcu_customer_traffic_light (
  customer_traffic_light_id,
  customer_traffic_light_code,
  customer_traffic_light_name,
  is_international,
  color
)
values (
  102,
  'Orange',
  'Orange',
  false,
  '#FFD800'	
);

insert into lcu_customer_traffic_light (
  customer_traffic_light_id,
  customer_traffic_light_code,
  customer_traffic_light_name,
  is_international,
  color
)
values (
  103,
  'Red',	
  'Red',	
  false,
  '#FF0116'	
);



insert into lcu_customer_traffic_light (
  customer_traffic_light_id,
  customer_traffic_light_code,
  customer_traffic_light_name,
  is_international,
  color
)
values (
  201,
  'Green',
  'Green',
  true,
  '#02FF02'	
);

insert into lcu_customer_traffic_light (
  customer_traffic_light_id,
  customer_traffic_light_code,
  customer_traffic_light_name,
  is_international,
  color
)
values (
  202,
  'Orange',
  'Orange',
  true,
  '#FFD800'	
);

insert into lcu_customer_traffic_light (
  customer_traffic_light_id,
  customer_traffic_light_code,
  customer_traffic_light_name,
  is_international,
  color
)
values (
  203,
  'Red',	
  'Red',	
  true,
  '#FF0116'
);


insert into lcu_customer_origin_group (
  customer_origin_group_id,
  market_id,
  customer_origin_group_code,
  customer_origin_group_name,
  is_dealer_group	
)
values (
  301,
  3,
  '1',
  'Default',
  false	
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active	
)
values (
  30101,
  301,
  'Direct dealer Contact',  	
  'Direct dealer Contact',  	
  true	
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active	
)
values (
  30102,
  301,
  'PSA Purchasing Input',  	
  'PSA Purchasing Input',  	
  true	
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active	
)
values (
  30103,
  301,
  'IKAM Prospection',  	
  'IKAM Prospection',  	
  true	
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active	
)
values (
  30104,
  301,
  'Brandeting Vent',  	
  'Brandeting Vent',  	
  true	
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active	
)
values (
  30105,
  301,
  'Cold Lists',  	
  'Cold Lists',  	
  true	
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active	
)
values (
  30106,
  301,
  'Direct BOKAM Contact',  	
  'Direct BOKAM Contact',  	
  true	
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active	
)
values (
  30107,
  301,
  'NKAM Prospection',  	
  'NKAM Prospection',  	
  true	
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active	
)
values (
  30108,
  301,
  'Fleeter',  	
  'Fleeter',  	
  true	
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active	
)
values (
  30109,
  301,
  'Direct Contact',  	
  'Direct Contact',  	
  true	
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active	
)
values (
  30110,
  301,
  'Leaser',  	
  'Leaser',  	
  true	
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active	
)
values (
  30111,
  301,
  'Others',  	
  'Others',  	
  true	
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active	
)
values (
  30112,
  301,
  'WebSite',  	
  'WebSite',  	
  true	
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active	
)
values (
  30113,
  301,
  'DB Database',  	
  'DB Database',  	
  true	
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active	
)
values (
  30114,
  301,
  'Lead Local',  	
  'Lead Local',  	
  true	
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active	
)
values (
  30115,
  301,
  'Partner Lists',  	
  'Partner Lists',  	
  true	
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active	
)
values (
  30116,
  301,
  'Direct E-mail',  	
  'Direct E-mail',  	
  true	
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  active	
)
values (
  30117,
  301,
  'Advertisement',  	
  'Advertisement',  	
  true	
);


insert into lcu_customer_category (
  customer_category_id,
  customer_category_code,
  customer_category_name
)
values (
  1,
  'HQ WW = Total ultimate',	
  'HQ WW = Total ultimate'	
);

insert into lcu_customer_category (
  customer_category_id,
  customer_category_code,
  customer_category_name
)
values (
  2,
  'Regional HQ = Subsidiary',	
  'Regional HQ = Subsidiary'	
);

insert into lcu_customer_category (
  customer_category_id,
  customer_category_code,
  customer_category_name
)
values (
  3,
  'Affiliate = Subsidiary',	
  'Affiliate = Subsidiary'	
);


insert into lcu_customer_perimeter (
  customer_perimeter_id,
  customer_perimeter_code,
  customer_perimeter_name,
  is_international	
)
values (
  101,
  'Leaser Level',
  'Leaser Level',
  false	
);

insert into lcu_customer_perimeter (
  customer_perimeter_id,
  customer_perimeter_code,
  customer_perimeter_name,
  is_international	
)
values (
  102,
  'National',
  'National',
  false	
);

insert into lcu_customer_perimeter (
  customer_perimeter_id,
  customer_perimeter_code,
  customer_perimeter_name,
  is_international	
)
values (
  103,
  'Not To qualify',
  'Not To qualify',
  false	
);

insert into lcu_customer_perimeter (
  customer_perimeter_id,
  customer_perimeter_code,
  customer_perimeter_name,
  is_international	
)
values (
  104,
  'Dealer Level',
  'Dealer Level',
  false	
);



insert into lcu_customer_perimeter (
  customer_perimeter_id,
  customer_perimeter_code,
  customer_perimeter_name,
  is_international	
)
values (
  201,
  'International',
  'International',
  true	
);

insert into lcu_customer_perimeter (
  customer_perimeter_id,
  customer_perimeter_code,
  customer_perimeter_name,
  is_international	
)
values (
  202,
  'Not Qualified',
  'Not Qualified',
  true	
);

insert into lcu_customer_perimeter (
  customer_perimeter_id,
  customer_perimeter_code,
  customer_perimeter_name,
  is_international	
)
values (
  203,
  'National',
  'National',
  true	
);


insert into lcu_customer_business_type (
  customer_business_type_id,
  customer_business_type_code,
  customer_business_type_name,
  customer_care_type,
  is_international	
)
values (
  101,  
  'Total Key Account', 	
  'Total Key Account',
  'K',
  true	
);

insert into lcu_customer_business_type (
  customer_business_type_id,
  customer_business_type_code,
  customer_business_type_name,
  customer_care_type,
  is_international	
)
values (
  102,  
  'Total Length Term Rental', 	
  'Total Length Term Rental',
  'K',
  true	
);

insert into lcu_customer_business_type (
  customer_business_type_id,
  customer_business_type_code,
  customer_business_type_name,
  customer_care_type,
  is_international	
)
values (
  103,  
  'Total Prescriber', 	
  'Total Prescriber',
  'K',
  true	
);

insert into lcu_customer_business_type (
  customer_business_type_id,
  customer_business_type_code,
  customer_business_type_name,
  customer_care_type,
  is_international	
)
values (
  104,  
  'Total Shorts Term Rental', 	
  'Total Shorts Term Rental',
  'K',
  true	
);

insert into lcu_customer_business_type (
  customer_business_type_id,
  customer_business_type_code,
  customer_business_type_name,
  customer_care_type,
  is_international	
)
values (
  105,  
  'PSA Affiliate', 	
  'PSA Affiliate',
  'K',
  true	
);


insert into lcu_customer_business_type (
  customer_business_type_id,
  customer_business_type_code,
  customer_business_type_name,
  customer_care_type,
  is_international	
)
values (
  201,  
  'Key Account', 	
  'Key Account',
  'K',
  false	
);

insert into lcu_customer_business_type (
  customer_business_type_id,
  customer_business_type_code,
  customer_business_type_name,
  customer_care_type,
  is_international	
)
values (
  202,  
  'Length Term Rental', 	
  'Length Term Rental',
  'K',
  false	
);

insert into lcu_customer_business_type (
  customer_business_type_id,
  customer_business_type_code,
  customer_business_type_name,
  customer_care_type,
  is_international	
)
values (
  203,  
  'Prescriber', 	
  'Prescriber',
  'K',
  false	
);

insert into lcu_customer_business_type (
  customer_business_type_id,
  customer_business_type_code,
  customer_business_type_name,
  customer_care_type,
  is_international	
)
values (
  204,  
  'Shorts Term Rental', 	
  'Shorts Term Rental',
  'K',
  false	
);

insert into lcu_customer_business_type (
  customer_business_type_id,
  customer_business_type_code,
  customer_business_type_name,
  customer_care_type,
  is_international	
)
values (
  205,  
  'Partner', 	
  'Partner',
  'K',
  false	
);


insert into lcu_customer_business_type (
  customer_business_type_id,
  customer_business_type_code,
  customer_business_type_name,
  customer_care_type,
  is_international	
)
values (
  301,  
  'Account Local', 	
  'Account Local',
  'D',
  false	
);

insert into lcu_customer_business_type (
  customer_business_type_id,
  customer_business_type_code,
  customer_business_type_name,
  customer_care_type,
  is_international	
)
values (
  302,  
  'Local Long Term Rental', 	
  'Local Long Term Rental',
  'D',
  false	
);

insert into lcu_customer_business_type (
  customer_business_type_id,
  customer_business_type_code,
  customer_business_type_name,
  customer_care_type,
  is_international	
)
values (
  303,  
  'Prescriber Local', 	
  'Prescriber Local',
  'D',
  false	
);

insert into lcu_customer_business_type (
  customer_business_type_id,
  customer_business_type_code,
  customer_business_type_name,
  customer_care_type,
  is_international	
)
values (
  304,  
  'Local Shorts Term Rental', 	
  'Local Shorts Term Rental',
  'D',
  false	
);


commit;


