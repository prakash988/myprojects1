/*
  Update car models

  (c) 2016 Baader Computer, Roman Kunovsky

*/


begin transaction
go

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1189,
  1,
  null,
  '308 SW ALLURE'
);


update cccm
set cccm.car_model_id = (select car_model_id from lca_car_model where car_model_name = '308 SW ALLURE')
from lcu_contract_condition_car_model cccm
     join lca_car_model cm on (cm.car_model_id = cccm.car_model_id)
where cm.car_model_name = '308 SW ALLURE 120 BlueHDi' and
      cccm.contract_condition_id in ((select max(contract_condition_id) from lcu_contract_condition where contract_type_id = 17), (select max(contract_condition_id) from lcu_contract_condition where contract_type_id = 1000025));

commit
go










