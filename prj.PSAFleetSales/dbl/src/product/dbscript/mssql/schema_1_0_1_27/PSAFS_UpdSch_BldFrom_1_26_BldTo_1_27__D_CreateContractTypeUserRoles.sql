
/*
  Creates user roles restriction for the specific contract type and actives it.
  (c) 2014 Baader Computer, Jiri Pergl
*/

begin transaction
go

DECLARE @contractTypeId int;

select @contractTypeId = contract_type_id
from lcu_contract_type
where contract_type_name = 'Behörde';

insert into lcu_contract_type_user_role (contract_type_user_role_id, contract_type_id, user_role_def_id)
values (
	109,
	@contractTypeId,
	1
);

insert into lcu_contract_type_user_role (contract_type_user_role_id, contract_type_id, user_role_def_id)
values (
	110,
	@contractTypeId,
	2
);

insert into lcu_contract_type_user_role (contract_type_user_role_id, contract_type_id, user_role_def_id)
values (
	111,
	@contractTypeId,
	3
);

insert into lcu_contract_type_user_role (contract_type_user_role_id, contract_type_id, user_role_def_id)
values (
	112,
	@contractTypeId,
	4
);

insert into lcu_contract_type_user_role (contract_type_user_role_id, contract_type_id, user_role_def_id)
values (
	113,
	@contractTypeId,
	5
);

insert into lcu_contract_type_user_role (contract_type_user_role_id, contract_type_id, user_role_def_id)
values (
	114,
	@contractTypeId,
	6
);

insert into lcu_contract_type_user_role (contract_type_user_role_id, contract_type_id, user_role_def_id)
values (
	115,
	@contractTypeId,
	7
);

insert into lcu_contract_type_user_role (contract_type_user_role_id, contract_type_id, user_role_def_id)
values (
	116,
	@contractTypeId,
	11
);

insert into lcu_contract_type_user_role (contract_type_user_role_id, contract_type_id, user_role_def_id)
values (
	117,
	@contractTypeId,
	12
);

update lcu_contract_type set active = 1
where contract_type_id = @contractTypeId;

commit;
