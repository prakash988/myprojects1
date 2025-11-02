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
	15,
	1,
	15,
	'EU-Vertrag TYP2',
	CURRENT_TIMESTAMP,
	null,
	CURRENT_TIMESTAMP,
	null,
	'G',
	1,
	1,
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
	136,
	15,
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
	137,
	15,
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
	138,
	15,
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
	139,
	15,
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
	140,
	15,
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
	141,
	15,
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
	142,
	15,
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
	143,
	15,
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
	144,
	15,
	12,
	CURRENT_TIMESTAMP,
	null,
	CURRENT_TIMESTAMP,
	null
);

commit;