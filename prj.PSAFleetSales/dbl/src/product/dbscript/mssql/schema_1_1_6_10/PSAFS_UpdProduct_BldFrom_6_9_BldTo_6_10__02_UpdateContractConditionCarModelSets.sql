begin transaction
go


select *
from dsy_table_sequence
where sequence_name = 's_lcu_contract_condition_car_model';


insert into lcu_contract_condition_car_model (
  contract_condition_car_model_id,
  contract_condition_id,
  car_model_id,
  contract_period_id,
  active,
  action_code,
  sort_order
)
select
  (select max(cccm2.contract_condition_car_model_id) from lcu_contract_condition_car_model cccm2) + (ROW_NUMBER() OVER(ORDER BY cc.contract_condition_id, cmsi.sort_order ASC)),
  cc.contract_condition_id,
  cmsi.car_model_id,
  null,
  1,
  null,
  (select max(cccm2.sort_order) from lcu_contract_condition_car_model cccm2 where cccm2.contract_condition_id = cc.contract_condition_id) +  5 + 5*((ROW_NUMBER() OVER(PARTITION BY cc.contract_condition_id ORDER BY cmsi.sort_order ASC)) - 1)
from lca_car_model_set_item cmsi
     join lcu_contract_condition cc on (cc.car_model_set_id = cmsi.car_model_set_id)
where not exists (select 1 from lcu_contract_condition_car_model cccm where cccm.car_model_id = cmsi.car_model_id and cccm.contract_condition_id = cc.contract_condition_id)
order by cc.contract_condition_id, cmsi.sort_order;


update dsy_table_sequence
set sequence_value = (select max(cccm2.contract_condition_car_model_id) from lcu_contract_condition_car_model cccm2) + 1
where sequence_name = 's_lcu_contract_condition_car_model';

select *
from dsy_table_sequence
where sequence_name = 's_lcu_contract_condition_car_model';

commit
go
