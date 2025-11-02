/*
  Update car models

  (c) 2016 Baader Computer, Roman Kunovsky

*/


begin transaction
go

update cccm
set cccm.car_model_id = (select car_model_id from lca_car_model where car_model_name = 'Boxer Kombi')
from lcu_contract_condition_car_model cccm
     join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
where cm.car_model_name = 'Boxer PKW';


delete from lca_car_model
where car_model_name = 'Boxer PKW';


update lcu_contract_type
set contract_type_name = 'BK mit Rahmenabkommen TYP1'
where contract_type_name = 'BK mit Rahmenabkommen' and contract_type_group_id = 1;


commit
go










