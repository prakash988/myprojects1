
--Die Konditionen sind vorerst gültig vom 03.03.-31.03.2015.

begin transaction
update dcu_contract_car_model_bonus
set bonus_comment = 'Die Konditionen sind vorerst gültig vom 03.03.-31.03.2015.'
where contract_condition_car_model_id in (
		select contract_condition_car_model_id
		from lcu_contract_condition_car_model
		where car_model_id = (
			select car_model_id
			from lca_car_model
			where car_model_name = '108 Active / Allure inkl. TOP!'
		)
		)
	and contract_period_id in (
		select contract_period_id 
		from dcu_contract_period cp
		
		join dcu_contract c
		on cp.contract_id = c.contract_id
		
		join dcu_contract_history ch
		on c.contract_id = ch.contract_id and ch.contract_state = 'A'
		
		join lcu_contract_condition cc
		on cc.contract_condition_id = cp.contract_condition_id and cc.contract_type_id in(
			select contract_type_id
			from lcu_contract_type
			where contract_type_name in ('BK mit Rahmenabkommen', 'Verband')
		)
		
		where cp.valid_since = CONVERT(Datetime, '2015-03-03 00:00:00', 20)
	);

	
rollback;
