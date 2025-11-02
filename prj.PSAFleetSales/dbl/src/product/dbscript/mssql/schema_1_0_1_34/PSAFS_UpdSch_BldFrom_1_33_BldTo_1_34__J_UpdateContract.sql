/*
  Updates names of car models.

  (c) 2015 Baader Computer, Jiri Pergl
*/

begin transaction
go

update lcu_contract_condition_car_model_bonus set is_default = 0
where contract_condition_car_model_id in(
	select contract_condition_car_model_id from lcu_contract_condition_car_model
	where contract_condition_id = (
		select contract_condition_id from lcu_contract_condition
		where contract_type_id = (
			select contract_type_id from lcu_contract_type
			where contract_type_name = 'BK mit Lieferabkommen' and valid_since = convert(Datetime, '2015-01-01 00:00:00', 20)
		)
	)
)
commit;

