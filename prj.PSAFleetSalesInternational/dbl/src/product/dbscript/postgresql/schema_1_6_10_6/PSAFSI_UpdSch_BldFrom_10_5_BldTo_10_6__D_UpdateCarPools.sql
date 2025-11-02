/*
  Updates car pools

  (c) 2023 Baader Computer, Simon Kohout

*/

begin transaction;

update lca_car_segment set car_utilization_type='P' where position('VP' in car_segment_name) >0 and is_estimated_total=false and car_utilization_type is null;
update lca_car_segment set car_utilization_type='C' where position('VU' in car_segment_name) >0 and is_estimated_total=false and car_utilization_type is null;

insert into lca_car_segment(car_segment_id,car_segment_code,car_segment_name,is_estimated_total,car_utilization_type) values (110,'TOTAL_P','PC',true,'P') ;
insert into lca_car_segment(car_segment_id,car_segment_code,car_segment_name,is_estimated_total,car_utilization_type) values (120,'TOTAL_C','LCV',true,'C') ;


insert into dca_car_segment_configuration(year,car_segment_configuration_id,car_segment_id,sort_order)
	select distinct(year), ((year-2000)*1000)+110,110,80 from dca_car_segment_configuration group by year;
insert into dca_car_segment_configuration(year,car_segment_configuration_id,car_segment_id,sort_order)
	select distinct(year), ((year-2000)*1000)+120,120,90 from dca_car_segment_configuration group by year;
commit;
