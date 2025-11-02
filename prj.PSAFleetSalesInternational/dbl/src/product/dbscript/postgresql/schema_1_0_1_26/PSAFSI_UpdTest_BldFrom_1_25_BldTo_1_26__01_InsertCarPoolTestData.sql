/*
  Insert car pool test data

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into dcu_customer_car_pool_profile (
  customer_car_pool_profile_id,
  customer_id,
  year,
  passenger_car_lifetime,
  annual_passenger_car_mileage,
  commercial_car_lifetime,
  annual_commercial_car_mileage,
  total_annual_demand,
  peugeot_annual_demand,
  citroen_annual_demand,
  ds_annual_demand,
  opel_annual_demand,
  financing_type_id,
  financing_provider_id,
  changed_by,
  changed_at	
)
select
  customer_id * 10 + 1,
  customer_id,
  2020, 
  private_vehicle_lifetime,
  annual_private_vehicle_mileage,
  commercial_vehicle_lifetime,
  annual_commercial_vehicle_mileage,
  vehicle_annual_demand,
  null,
  null,
  null,
  null,
  financing_type_id,
  financing_provider_id,
  coalesce(customer_profile_changed_by, 1),
  coalesce(customer_profile_changed_at, '2020-12-21 11:30:30.000')	

from dcu_customer
where customer_id < 1000000;


insert into dcu_customer_car_pool (
  customer_car_pool_id,
  customer_car_pool_profile_id,
  is_total,
  is_other_car_brands,
  car_segment_id,
  car_count
)
select 
  customer_car_pool_profile_id * 10 + 1,
  customer_car_pool_profile_id,
  true,
  false,
  100,
  10
from dcu_customer_car_pool_profile;

commit;


