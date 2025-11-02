/*
  Updates the market data

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lca_vehicle_segment (
	vehicle_segment_id,
	market_id,
	vehicle_segment_code,
	vehicle_segment_name,
	vehicle_segment_description,
	active,
	is_estimated_total,
	sort_order
)
select
	300 + vehicle_segment_id,
	3,
	vehicle_segment_code,
	vehicle_segment_name,
	vehicle_segment_description,
	active,
	is_estimated_total,
	sort_order
from lca_vehicle_segment
where market_id = 2;

commit;


