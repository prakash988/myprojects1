/*
  Update of the car model number sequence

  (c) 2018 Baader Computer, Roman Kunovsky

*/


begin transaction
go


insert into dca_car_model_number_sequence (
  car_model_number_sequence_id,
  mandant_id,
  year,
  car_model_type,
  next_car_model_number,
  next_car_model_set_number
) 
select 
   coalesce((select max(cmns.car_model_number_sequence_id) from dca_car_model_number_sequence cmns where cmns.car_model_number_sequence_id >= 1000000), 1000000) + (ROW_NUMBER() OVER(ORDER BY cm.mandant_id, cm.year ASC)),
   cm.mandant_id, 
   cm.year, 
   'B', 
   convert(Int, max(substring(car_model_code, 9, 5))) + 1, 
   1
from lca_car_model cm
where car_model_type = 'B'
group by mandant_id, year;



update dsy_table_sequence
set sequence_value = coalesce((select max(cmns.car_model_number_sequence_id) from dca_car_model_number_sequence cmns where cmns.car_model_number_sequence_id >= 1000000), 1000000) + 1
where sequence_name = 's_dca_car_model_number_sequence';


commit
go


