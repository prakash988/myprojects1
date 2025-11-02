/*
  Updates a car model and contract condition.

  (c) 2015 Baader Computer, Jiri Pergl
*/

begin transaction
go

update lca_car_model 
	set car_model_name = 'Partner NFZ (auﬂer Partner Electric)'
	where car_model_name = 'Partner NFZ Electric';

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1050, 1, 'Partner NFZ Electric');

update lcu_contract_condition_car_model 
set car_model_id = 1050
where contract_condition_id in(
			select lcc.contract_condition_id 
			from lcu_contract_condition lcc
			where lcc.valid_since = CONVERT(Datetime, '2015-01-01 00:00:00', 20) and lcc.contract_type_id in(
					select lct.contract_type_id 
					from lcu_contract_type lct
					where lct.contract_type_name in ('BK mit Rahmenabkommen TYP2', 'EU-Vertrag TYP2', 'Verband TYP2')
				)
			)
	and car_model_id = (
						select lcm.car_model_id 
						from lca_car_model lcm
						where lcm.car_model_name = 'Partner NFZ (auﬂer Partner Electric)'
						);

commit;

