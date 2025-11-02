/*
  Updates the test data

  (c) 2014 Baader Computer, Roman Kunovsky
*/ 

begin transaction

update dcu_customer
set email = 'accenture@peugeot.de', customer_origin_id = 309, customer_branch_id = 1,
  private_vehicle_lifetime = 1,
  annual_private_vehicle_mileage = 15000,
  commercial_vehicle_lifetime = 0,
  annual_commercial_vehicle_mileage = 0,
  vehicle_annual_demand = 5,
  vehicle_annual_demand_for_mandant = 2
where customer_id = 1
go

update dcu_customer
set email = 'dvbservice@peugeot.de', customer_origin_id = 308, customer_branch_id = 2,
  private_vehicle_lifetime = 2,
  annual_private_vehicle_mileage = 20000,
  commercial_vehicle_lifetime = 2,
  annual_commercial_vehicle_mileage = 17000,
  vehicle_annual_demand = 15,
  vehicle_annual_demand_for_mandant = 12
where customer_id = 2
go

update dcu_customer
set email = 'accenture@citroen.de', customer_origin_id = 10309, customer_branch_id = 1001,
  private_vehicle_lifetime = 0,
  annual_private_vehicle_mileage = 0,
  commercial_vehicle_lifetime = 3,
  annual_commercial_vehicle_mileage = 10000,
  vehicle_annual_demand = 4,
  vehicle_annual_demand_for_mandant = 2
where customer_id = 1001
go

insert dcu_customer_vehicle_segment (
  customer_vehicle_segment_id,
  customer_id,
  vehicle_segment_id,
  mandant_vehicle_count,
  total_vehicle_count,
  create_date,
  change_date
)
values (
  101,
  1,
  99,
  5,
  7,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert dcu_customer_vehicle_segment (
  customer_vehicle_segment_id,
  customer_id,
  vehicle_segment_id,
  mandant_vehicle_count,
  total_vehicle_count,
  create_date,
  change_date
)
values (
  201,
  2,
  99,
  10,
  17,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert dcu_customer_vehicle_segment (
  customer_vehicle_segment_id,
  customer_id,
  vehicle_segment_id,
  mandant_vehicle_count,
  total_vehicle_count,
  create_date,
  change_date
)
values (
  100101,
  1001,
  99,
  12,
  12,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go


update dcu_customer_person 
set street = 'Campus Kronberg', 
  street_number = '1', 
  city = 'Kronberg',
  zip = '61476'
where customer_person_id in (11, 12)
go


insert dcu_customer_person (
  customer_person_id,
  customer_id,
  salutation_id,
  title,
  job_name,
  first_name,
  last_name,
  street,
  street_number,
  city,
  zip,
  business_phone,
  private_phone,
  mobile,
  email,
  fax,
  birthday,
  active,
  is_main,
  is_driver,
  comment,
  last_consent_to_personal_data_processing_id,
  create_date,
  change_date
)
values (
  21,
  2,
  1,
  null,
  null,
  'Peter',
  'Novak',
  'Claire-Waldoff-Straﬂe',
  '7',
  'Berlin',
  '10117',
  '030 - 31 904 335' ,
  null,
  null,
  'peter.novak@dvbservice.peugeot.de',
  null,
  null,
  1,
  1,
  0,
  null,
  null,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert dcu_customer_person (
  customer_person_id,
  customer_id,
  salutation_id,
  title,
  job_name,
  first_name,
  last_name,
  street,
  street_number,
  city,
  zip,
  business_phone,
  private_phone,
  mobile,
  email,
  fax,
  birthday,
  active,
  is_main,
  is_driver,
  comment,
  last_consent_to_personal_data_processing_id,
  create_date,
  change_date
)
values (
  10011,
  1001,
  1,
  null,
  null,
  'Zigmund',
  'Hermann',
  'Campus Kronberg',
  '1',
  'Kronberg',
  '61476',
  '06196/5761' ,
  null,
  null,
  'zigmunt.hermann@accenture.peugeot.de',
  null,
  null,
  1,
  1,
  0,
  null,
  null,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go


commit;