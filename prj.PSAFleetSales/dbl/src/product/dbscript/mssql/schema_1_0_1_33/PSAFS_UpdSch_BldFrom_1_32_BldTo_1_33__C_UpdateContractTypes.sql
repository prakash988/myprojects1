begin transaction;

insert into lcu_contract_type(
	contract_type_id,
	contract_type_group_id,
	contract_type_code,
	contract_type_name,
	create_date,
	create_user_id,
	change_date,
	change_user_id,
	contract_usage_type,
	for_mandant_customer,
	for_non_mandant_customer,
	active,
	action_code_supported
) values (
	14,
	1,
	14,
	'BK mit Rahmenabkommen TYP2',
	CURRENT_TIMESTAMP,
	null,
	CURRENT_TIMESTAMP,
	null,
	'G',
	1,
	0,
	1,
	0
);

insert into lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	create_user_id,
	change_date,
	change_user_id
) values (
	127,
	14,
	1,
	CURRENT_TIMESTAMP,
	null,
	CURRENT_TIMESTAMP,
	null
);

insert into lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	create_user_id,
	change_date,
	change_user_id
) values (
	128,
	14,
	2,
	CURRENT_TIMESTAMP,
	null,
	CURRENT_TIMESTAMP,
	null
);
insert into lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	create_user_id,
	change_date,
	change_user_id
) values (
	129,
	14,
	3,
	CURRENT_TIMESTAMP,
	null,
	CURRENT_TIMESTAMP,
	null
);
insert into lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	create_user_id,
	change_date,
	change_user_id
) values (
	130,
	14,
	4,
	CURRENT_TIMESTAMP,
	null,
	CURRENT_TIMESTAMP,
	null
);
insert into lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	create_user_id,
	change_date,
	change_user_id
) values (
	131,
	14,
	5,
	CURRENT_TIMESTAMP,
	null,
	CURRENT_TIMESTAMP,
	null
);
insert into lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	create_user_id,
	change_date,
	change_user_id
) values (
	132,
	14,
	6,
	CURRENT_TIMESTAMP,
	null,
	CURRENT_TIMESTAMP,
	null
);
insert into lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	create_user_id,
	change_date,
	change_user_id
) values (
	133,
	14,
	7,
	CURRENT_TIMESTAMP,
	null,
	CURRENT_TIMESTAMP,
	null
);
insert into lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	create_user_id,
	change_date,
	change_user_id
) values (
	134,
	14,
	11,
	CURRENT_TIMESTAMP,
	null,
	CURRENT_TIMESTAMP,
	null
);
insert into lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	create_user_id,
	change_date,
	change_user_id
) values (
	135,
	14,
	12,
	CURRENT_TIMESTAMP,
	null,
	CURRENT_TIMESTAMP,
	null
);

commit;