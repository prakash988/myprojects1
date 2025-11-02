/*
  Updates test data

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into dca_car_segment_configuration (
    car_segment_configuration_id,
    year,
    car_segment_id,
    sort_order
)
select
        car_segment_configuration_id + 1000,
        2024,
        car_segment_id,
        sort_order
from dca_car_segment_configuration
where year = 2023;

update dpr_protocol_base_condition set valid_until='2024-12-31 23:59:59.999' where valid_since='2020-01-01 00:00:00' and valid_until='2023-12-31 23:59:59.999';
update dpr_promo_code set valid_until='2024-12-31 23:59:59.999' where valid_since='2020-01-01 00:00:00' and valid_until='2023-12-31 23:59:59.999';

commit;



