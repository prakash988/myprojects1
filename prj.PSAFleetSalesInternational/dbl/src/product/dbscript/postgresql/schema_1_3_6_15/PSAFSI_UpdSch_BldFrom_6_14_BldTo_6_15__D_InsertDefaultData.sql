/*
  Inserts the default data

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lfa_financial_approval_deal_type (
  financial_approval_deal_type_id,
  deal_type_code,
  deal_type_name 	
)
values (
  1,
  'NATIONAL_DEALS',
  'National Deals'
);

insert into lfa_financial_approval_deal_type (
  financial_approval_deal_type_id,
  deal_type_code,
  deal_type_name 	
)
values (
  2,
  'INTERNATIONAL_KAM_DEALS',
  'International Key Account deals'
);

insert into lfa_financial_approval_deal_type (
  financial_approval_deal_type_id,
  deal_type_code,
  deal_type_name 	
)
values (
  3,
  'LEASER_DEALS',
  'LTR Deals'
);

insert into lfa_financial_approval_deal_type (
  financial_approval_deal_type_id,
  deal_type_code,
  deal_type_name 	
)
values (
  4,
  'F2M_DEALS',
  'Free2MoveLeasing (F2ML) deals'
);

insert into lfa_financial_approval_deal_type (
  financial_approval_deal_type_id,
  deal_type_code,
  deal_type_name 	
)
values (
  5,
  'SUPPLY_PLAN_DEALS',
  'Supply plan'
);

insert into lfa_financial_approval_deal_type (
  financial_approval_deal_type_id,
  deal_type_code,
  deal_type_name 	
)
values (
  6,
  'BIG_CAMPER',
  'Big camper manufacturer'	
);

insert into lfa_financial_approval_deal_type (
  financial_approval_deal_type_id,
  deal_type_code,
  deal_type_name 	
)
values (
  7,
  'SMALL_CAMPER',
  'Small camper manufacturer'
);



insert into lfa_financial_approval_customer_category (
  financial_approval_customer_category_id,
  customer_category_code,
  customer_category_name	
)
values (
  1,
  'NATIONAL',
  'National'	
);

insert into lfa_financial_approval_customer_category (
  financial_approval_customer_category_id,
  customer_category_code,
  customer_category_name	
)
values (
  2,
  'LTR',
  'Long Term Rental (LTR)'	
);

insert into lfa_financial_approval_customer_category (
  financial_approval_customer_category_id,
  customer_category_code,
  customer_category_name	
)
values (
  3,
  'STR',
  'Short Term Rental (STR)'	
);

insert into lfa_financial_approval_customer_category (
  financial_approval_customer_category_id,
  customer_category_code,
  customer_category_name	
)
values (
  4,
  'IKA',
  'International Key Account (IKA)'	
);

insert into lfa_financial_approval_customer_category (
  financial_approval_customer_category_id,
  customer_category_code,
  customer_category_name	
)
values (
  5,
  'CAMPER',
  'Campers'	
);

insert into lfa_financial_approval_customer_category_relation (
  financial_approval_customer_category_relation_id,
  financial_approval_customer_category_id,
  customer_business_type_id	
)
values (
  11,
  1,
  301	
);

insert into lfa_financial_approval_customer_category_relation (
  financial_approval_customer_category_relation_id,
  financial_approval_customer_category_id,
  customer_business_type_id	
)
values (
  12,
  1,
  303	
);

insert into lfa_financial_approval_customer_category_relation (
  financial_approval_customer_category_relation_id,
  financial_approval_customer_category_id,
  customer_business_type_id	
)
values (
  13,
  1,
  305	
);

insert into lfa_financial_approval_customer_category_relation (
  financial_approval_customer_category_relation_id,
  financial_approval_customer_category_id,
  customer_business_type_id	
)
values (
  14,
  1,
  306	
);

insert into lfa_financial_approval_customer_category_relation (
  financial_approval_customer_category_relation_id,
  financial_approval_customer_category_id,
  customer_business_type_id	
)
values (
  15,
  1,
  201	
);

insert into lfa_financial_approval_customer_category_relation (
  financial_approval_customer_category_relation_id,
  financial_approval_customer_category_id,
  customer_business_type_id	
)
values (
  16,
  1,
  203	
);

insert into lfa_financial_approval_customer_category_relation (
  financial_approval_customer_category_relation_id,
  financial_approval_customer_category_id,
  customer_business_type_id	
)
values (
  17,
  1,
  205	
);

insert into lfa_financial_approval_customer_category_relation (
  financial_approval_customer_category_relation_id,
  financial_approval_customer_category_id,
  customer_business_type_id	
)
values (
  21,
  2,
  202	
);

insert into lfa_financial_approval_customer_category_relation (
  financial_approval_customer_category_relation_id,
  financial_approval_customer_category_id,
  customer_business_type_id	
)
values (
  22,
  2,
  302	
);

insert into lfa_financial_approval_customer_category_relation (
  financial_approval_customer_category_relation_id,
  financial_approval_customer_category_id,
  customer_business_type_id	
)
values (
  31,
  3,
  204	
);

insert into lfa_financial_approval_customer_category_relation (
  financial_approval_customer_category_relation_id,
  financial_approval_customer_category_id,
  customer_business_type_id	
)
values (
  32,
  3,
  304	
);


insert into lfa_financial_approval_car_segment (
  financial_approval_car_segment_id,
  car_segment_code,
  car_segment_name,
  is_default_passenger_car_segment,
  is_default_commercial_car_segment	
)
values (
  10,
  'VP_A',	
  'Passenger Car A',
  false,
  false	
);

insert into lfa_financial_approval_car_segment (
  financial_approval_car_segment_id,
  car_segment_code,
  car_segment_name,
  is_default_passenger_car_segment,
  is_default_commercial_car_segment	
)
values (
  11,
  'VP_B',	
  'Passenger Car B',
  false,
  false	
);

insert into lfa_financial_approval_car_segment (
  financial_approval_car_segment_id,
  car_segment_code,
  car_segment_name,
  is_default_passenger_car_segment,
  is_default_commercial_car_segment	
)
values (
  12,
  'VP_B_SUV',	
  'Passenger Car B-SUV',
  false,
  false	
);

insert into lfa_financial_approval_car_segment (
  financial_approval_car_segment_id,
  car_segment_code,
  car_segment_name,
  is_default_passenger_car_segment,
  is_default_commercial_car_segment	
)
values (
  13,
  'VP_C',	
  'Passenger Car C',
  false,
  false	
);

insert into lfa_financial_approval_car_segment (
  financial_approval_car_segment_id,
  car_segment_code,
  car_segment_name,
  is_default_passenger_car_segment,
  is_default_commercial_car_segment	
)
values (
  14,
  'VP_C_SUV',	
  'Passenger Car C-SUV',
  false,
  false	
);

insert into lfa_financial_approval_car_segment (
  financial_approval_car_segment_id,
  car_segment_code,
  car_segment_name,
  is_default_passenger_car_segment,
  is_default_commercial_car_segment	
)
values (
  15,
  'VP_D',	
  'Passenger Car D',
  false,
  false	
);

insert into lfa_financial_approval_car_segment (
  financial_approval_car_segment_id,
  car_segment_code,
  car_segment_name,
  is_default_passenger_car_segment,
  is_default_commercial_car_segment	
)
values (
  16,
  'VP_O',	
  'Passenger Car Others',
  true,
  false	
);


insert into lfa_financial_approval_car_segment (
  financial_approval_car_segment_id,
  car_segment_code,
  car_segment_name,
  is_default_passenger_car_segment,
  is_default_commercial_car_segment	
)
values (
  21,
  'VU_C1_F1',	
  'LCV C1/F1',
  false,
  false	
);

insert into lfa_financial_approval_car_segment (
  financial_approval_car_segment_id,
  car_segment_code,
  car_segment_name,
  is_default_passenger_car_segment,
  is_default_commercial_car_segment	
)
values (
  22,
  'VU_K1',	
  'LCV K1',
  false,
  false	
);

insert into lfa_financial_approval_car_segment (
  financial_approval_car_segment_id,
  car_segment_code,
  car_segment_name,
  is_default_passenger_car_segment,
  is_default_commercial_car_segment	
)
values (
  23,
  'VU_K2_K4',	
  'LCV K2/K4',
  false,
  false	
);

insert into lfa_financial_approval_car_segment (
  financial_approval_car_segment_id,
  car_segment_code,
  car_segment_name,
  is_default_passenger_car_segment,
  is_default_commercial_car_segment	
)
values (
  24,
  'VU_O',	
  'LCV Others',
  false,
  true	
);



insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,
  external_user_role_code	
)
values (
  35,
  'N_F2M_CONTROLLER',
  'Controller F2M',
  'F2MC'	
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,
  external_user_role_code	
)
values (
  36,
  'N_F2M_SALES',
  'Sales F2M',
  'F2MS'	
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,
  external_user_role_code	
)
values (
  37,
  'N_USED_CAR_DIRECTOR',
  'Used Car Director',
  'UsedCarDirector'	
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,
  external_user_role_code	
)
values (
  38,
  'N_B2B_DIRECTOR',
  'B2B Director',
  'B2BDirector'	
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,
  external_user_role_code	
)
values (
  39,
  'N_BRAND_DIRECTOR',
  'Brand Director',
  'BrandDirector'	
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,
  external_user_role_code	
)
values (
  40,
  'N_FINANCE_DIRECTOR',
  'Finance Director',
  'FinanceDirector'	
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,
  external_user_role_code	
)
values (
  41,
  'N_MANAGING_DIRECTOR',
  'Managing Director',
  'ManagingDirector'	
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,
  external_user_role_code	
)
values (
  42,
  'I_USED_CAR_DIRECTOR',
  'International Used Car Director',
  'IUsedCarDirector'	
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,
  external_user_role_code	
)
values (
  43,
  'I_F2ML',
  'International F2M-Leaser',
  'IF2ML'	
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,
  external_user_role_code	
)
values (
  44,
  'I_B2B_RAC_FINANCE',
  'Central B2B/RAC Finance',
  'IB2BRACFinance'	
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,
  external_user_role_code	
)
values (
  45,
  'I_B2B_SALES',
  'Central B2B Sales',
  'IB2BSales'	
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,
  external_user_role_code	
)
values (
  46,
  'I_RAC_SALES',
  'Central RAC Sales',
  'IRACSales'	
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,
  external_user_role_code	
)
values (
  47,
  'I_LCV_DIRECTOR',
  'LCV Director',
  'ILCVDirector'	
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,
  external_user_role_code	
)
values (
  48,
  'I_BRAND_LEADER',
  'Brand Leader',
  'IBrandLeader'	
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,
  external_user_role_code	
)
values (
  49,
  'N_FA_POA',
  'National FA POA',
  'NFAPOA'	
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,
  external_user_role_code	
)
values (
  50,
  'SUPERVISOR_FA',
  'Supervisor Financial Approval',
  'FABusinessAdmin'	
);



insert into lfa_financial_approval_authorization_group (
  financial_approval_authorization_group_id,
  authorization_group_name,
  authorization_level,	
  user_role_def_id
)
values (
  1,
  'NKAM',
  'N',	
  4
);

insert into lfa_financial_approval_authorization_group (
  financial_approval_authorization_group_id,
  authorization_group_name,
  authorization_level,	
  user_role_def_id
)
values (
  2,
  'NKAM F2ML',
  'N',	
  33
);

insert into lfa_financial_approval_authorization_group (
  financial_approval_authorization_group_id,
  authorization_group_name,
  authorization_level,	
  user_role_def_id
)
values (
  3,
  'Controller F2ML',
  'N',	
  35
);

insert into lfa_financial_approval_authorization_group (
  financial_approval_authorization_group_id,
  authorization_group_name,
  authorization_level,	
  user_role_def_id
)
values (
  4,
  'Sales F2ML',
  'N',	
  36
);

insert into lfa_financial_approval_authorization_group (
  financial_approval_authorization_group_id,
  authorization_group_name,
  authorization_level,	
  user_role_def_id
)
values (
  5,
  'Used Car Director',
  'N',	
  37
);

insert into lfa_financial_approval_authorization_group (
  financial_approval_authorization_group_id,
  authorization_group_name,
  authorization_level,	
  user_role_def_id
)
values (
  6,
  'B2B Director',
  'N',	
  38
);

insert into lfa_financial_approval_authorization_group (
  financial_approval_authorization_group_id,
  authorization_group_name,
  authorization_level,	
  user_role_def_id
)
values (
  7,
  'Brand Director',
  'N',	
  39
);

insert into lfa_financial_approval_authorization_group (
  financial_approval_authorization_group_id,
  authorization_group_name,
  authorization_level,	
  user_role_def_id
)
values (
  8,
  'Finance Director',
  'N',	
  40
);

insert into lfa_financial_approval_authorization_group (
  financial_approval_authorization_group_id,
  authorization_group_name,
  authorization_level,	
  user_role_def_id
)
values (
  9,
  'Managing Director',
  'N',	
  41
);

insert into lfa_financial_approval_authorization_group (
  financial_approval_authorization_group_id,
  authorization_group_name,
  authorization_level,	
  user_role_def_id
)
values (
  21,
  'International Used Car',
  'I',	
  42
);

insert into lfa_financial_approval_authorization_group (
  financial_approval_authorization_group_id,
  authorization_group_name,
  authorization_level,	
  user_role_def_id
)
values (
  22,
  'International F2ML',
  'I',	
  43
);

insert into lfa_financial_approval_authorization_group (
  financial_approval_authorization_group_id,
  authorization_group_name,
  authorization_level,	
  user_role_def_id
)
values (
  23,
  'Central B2B/RAC Finance',
  'I',	
  44
);

insert into lfa_financial_approval_authorization_group (
  financial_approval_authorization_group_id,
  authorization_group_name,
  authorization_level,	
  user_role_def_id
)
values (
  24,
  'Central B2B Sales',
  'I',	
  45
);

insert into lfa_financial_approval_authorization_group (
  financial_approval_authorization_group_id,
  authorization_group_name,
  authorization_level,	
  user_role_def_id
)
values (
  25,
  'Central RAC Sales',
  'I',	
  46
);

insert into lfa_financial_approval_authorization_group (
  financial_approval_authorization_group_id,
  authorization_group_name,
  authorization_level,	
  user_role_def_id
)
values (
  26,
  'LCV Director',
  'I',	
  47
);

insert into lfa_financial_approval_authorization_group (
  financial_approval_authorization_group_id,
  authorization_group_name,
  authorization_level,	
  user_role_def_id
)
values (
  27,
  'Brand Leader',
  'I',	
  48
);

commit;




