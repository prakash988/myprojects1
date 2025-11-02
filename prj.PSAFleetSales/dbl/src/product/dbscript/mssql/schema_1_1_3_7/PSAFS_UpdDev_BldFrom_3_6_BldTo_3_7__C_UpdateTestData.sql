
begin transaction
go

update dcu_customer_vehicle_segment
set total_vehicle_count = 17, mandant_vehicle_count = 10
where customer_vehicle_segment_id = 101;

commit
go