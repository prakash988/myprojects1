
begin transaction
go

insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name)
values (
  11,
  1,
  null,
  '5008'
); 

insert into lcu_contract_condition_car_model (
  contract_condition_car_model_id,
  contract_condition_id,
  car_model_id,
  active,
  action_code,
  sort_order
)
values (
  281,
  7,
  11,
  1,
  null,
  71
);


commit
go