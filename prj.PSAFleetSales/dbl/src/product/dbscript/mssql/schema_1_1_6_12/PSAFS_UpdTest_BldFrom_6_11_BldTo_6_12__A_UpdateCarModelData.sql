begin transaction
go

insert into lca_car_model_attribute (
  car_model_attribute_id,
  car_model_id,
  attribute_type,
  included,
  value
)
select 
  (select max(cma2.car_model_attribute_id) from lca_car_model_attribute cma2) + ROW_NUMBER() OVER (ORDER BY cm.car_model_id),
  cm.car_model_id,
  'U',
  1,
  case when substring(cma.value, 1, 1) = '1' then 'VP' else 'VU' end
from lca_car_model cm
     join lca_car_model_attribute cma on (cma.car_model_id = cm.car_model_id and cma.attribute_type = 'L')
where cm.car_model_type = 'M' 
and not exists (select 1 from lca_car_model_attribute cma where cma.car_model_id = cm.car_model_id and cma.attribute_type = 'U');


update dsy_table_sequence
set sequence_value = (select max(cma2.car_model_attribute_id) from lca_car_model_attribute cma2) + 1
where sequence_name = 's_lca_car_model_attribute';


commit
go
