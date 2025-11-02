/*
  Updates customer contract conditions

  (c) 2015 Baader Computer, Roman Kunovsky

*/

begin transaction;


/* Deletion of the default values for the "BK mit Lieferabkommen" */

update cccmb
set cccmb.is_default = 0
from lcu_contract_condition_car_model_bonus cccmb
     join lcu_contract_condition_car_model ccmb on (ccmb.contract_condition_car_model_id = cccmb.contract_condition_car_model_id) 
     join lcu_contract_condition cc on (cc.contract_condition_id = ccmb.contract_condition_id)
     join lcu_contract_type ct on (ct.contract_type_id = cc.contract_type_id)
where cccmb.is_default = 1 and ct.contract_type_name = 'BK mit Lieferabkommen' and cc.valid_since = '2015-04-01 00:00:00.000';


update ccmb2
set ccmb2.discount = null, ccmb2.bonus = null
from dcu_contract_car_model_bonus ccmb2 
     join lcu_contract_condition_car_model ccmb on (ccmb.contract_condition_car_model_id = ccmb2.contract_condition_car_model_id) 
     join lcu_contract_condition cc on (cc.contract_condition_id = ccmb.contract_condition_id)
     join lcu_contract_type ct on (ct.contract_type_id = cc.contract_type_id)
where ct.contract_type_name = 'BK mit Lieferabkommen' and cc.valid_since = '2015-04-01 00:00:00.000' and
      ccmb2.car_count is null and ccmb2.car_model_comment is null and ccmb2.bonus_comment is null;



/* "Sonderprämie ASS" can't be created by dealer users */ 


DECLARE @contractTypeId int;
DECLARE @contractTypeUserRoleCount int;

select @contractTypeId = contract_type_id
from lcu_contract_type
where contract_type_name = 'Sonderprämie ASS';

select @contractTypeUserRoleCount = count(*)
from lcu_contract_type_user_role
where contract_type_id = @contractTypeId;


if (@contractTypeUserRoleCount = 0) begin

	insert into lcu_contract_type_user_role (contract_type_user_role_id, contract_type_id, user_role_def_id)
	values (
		118,
		@contractTypeId,
		1
	);

	insert into lcu_contract_type_user_role (contract_type_user_role_id, contract_type_id, user_role_def_id)
	values (
		119,
		@contractTypeId,
		2
	);

	insert into lcu_contract_type_user_role (contract_type_user_role_id, contract_type_id, user_role_def_id)
	values (
		120,
		@contractTypeId,
		3
	);

	insert into lcu_contract_type_user_role (contract_type_user_role_id, contract_type_id, user_role_def_id)
	values (
		121,
		@contractTypeId,
		4
	);

	insert into lcu_contract_type_user_role (contract_type_user_role_id, contract_type_id, user_role_def_id)
	values (
		122,
		@contractTypeId,
		5
	);

	insert into lcu_contract_type_user_role (contract_type_user_role_id, contract_type_id, user_role_def_id)
	values (
		123,
		@contractTypeId,
		6
	);

	insert into lcu_contract_type_user_role (contract_type_user_role_id, contract_type_id, user_role_def_id)
	values (
		124,
		@contractTypeId,
		7
	);

	insert into lcu_contract_type_user_role (contract_type_user_role_id, contract_type_id, user_role_def_id)
	values (
		125,
		@contractTypeId,
		11
	);

	insert into lcu_contract_type_user_role (contract_type_user_role_id, contract_type_id, user_role_def_id)
	values (
		126,
		@contractTypeId,
		12
	);

end;


commit;
