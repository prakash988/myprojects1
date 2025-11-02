begin transaction;

update lcu_contract_type
set action_code_supported = 1
where contract_type_name = 'Kundengruppe "M"';

update lcu_contract_type
set action_bonus_supported = 1
where contract_type_name in ('Kundengruppe "M"', 'Small fleet');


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
	action_code_supported,
	action_bonus_supported
) values (
	105,
	101,
	105,
	'Kundengruppe "H"',
	CURRENT_TIMESTAMP,
	null,
	CURRENT_TIMESTAMP,
	null,
	'G',
	1,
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
	1037,
	105,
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
	1038,
	105,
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
	1039,
	105,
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
	1040,
	105,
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
	1041,
	105,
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
	1042,
	105,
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
	1043,
	105,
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
	1044,
	105,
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
	1045,
	105,
	12,
	CURRENT_TIMESTAMP,
	null,
	CURRENT_TIMESTAMP,
	null
);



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
	action_code_supported,
	action_bonus_supported
) values (
	106,
	101,
	106,
	'Kundengruppe "A"',
	CURRENT_TIMESTAMP,
	null,
	CURRENT_TIMESTAMP,
	null,
	'G',
	1,
	1,
	1,
	1,
	1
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
	1046,
	106,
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
	1047,
	106,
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
	1048,
	106,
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
	1049,
	106,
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
	1050,
	106,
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
	1051,
	106,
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
	1052,
	106,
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
	1053,
	106,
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
	1054,
	106,
	12,
	CURRENT_TIMESTAMP,
	null,
	CURRENT_TIMESTAMP,
	null
);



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
	action_code_supported,
	action_bonus_supported
) values (
	107,
	101,
	107,
	'Kundengruppe "X"',
	CURRENT_TIMESTAMP,
	null,
	CURRENT_TIMESTAMP,
	null,
	'G',
	1,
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
	1055,
	107,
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
	1056,
	107,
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
	1057,
	107,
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
	1058,
	107,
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
	1059,
	107,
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
	1060,
	107,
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
	1061,
	107,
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
	1062,
	107,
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
	1063,
	107,
	12,
	CURRENT_TIMESTAMP,
	null,
	CURRENT_TIMESTAMP,
	null
);



commit;