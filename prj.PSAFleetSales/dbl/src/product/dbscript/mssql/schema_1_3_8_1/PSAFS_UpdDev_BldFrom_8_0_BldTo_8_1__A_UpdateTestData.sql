
begin transaction;

  update dcu_customer_vehicle_segment set vehicle_segment_id=1 where customer_vehicle_segment_id=101;
  update dcu_customer_vehicle_segment set vehicle_segment_id=2 where customer_vehicle_segment_id=201;
  update dcu_customer_vehicle_segment set vehicle_segment_id=3 where customer_vehicle_segment_id=301;

commit;

