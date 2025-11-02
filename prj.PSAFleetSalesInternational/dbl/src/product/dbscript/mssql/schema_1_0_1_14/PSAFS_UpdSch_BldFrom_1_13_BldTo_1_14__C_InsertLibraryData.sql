BEGIN TRANSACTION;

----- TYPE GROUPS -----
INSERT INTO lcu_contract_type_group (
	contract_type_group_id,
	mandant_id,
	contract_type_group_code,
	contract_type_group_name,
	visible,
	create_date,
	change_date
)
VALUES (
	1,
	1,
	'1',
	'PEUGEOT contract type group',
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

INSERT INTO lcu_contract_type_group (
	contract_type_group_id,
	mandant_id,
	contract_type_group_code,
	contract_type_group_name,
	visible,
	create_date,
	change_date
)
VALUES (
	101,
	2,
	'101',
	'CITROEN contract type group',
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);


----- CONTRACT TYPE -----
-- Peugeot --
INSERT INTO lcu_contract_type (
	contract_type_id,
	contract_type_group_id,
	contract_type_code,
	contract_type_name,
	contract_usage_type,
	create_date,
	change_date
)
VALUES (
	1,
	1,
	'1',
	'Farschulen',
	'G',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

INSERT INTO lcu_contract_type (
	contract_type_id,
	contract_type_group_id,
	contract_type_code,
	contract_type_name,
	contract_usage_type,
	create_date,
	change_date
)
VALUES (
	2,
	1,
	'2',
	'Taxiunternehmen',
	'G',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

INSERT INTO lcu_contract_type (
	contract_type_id,
	contract_type_group_id,
	contract_type_code,
	contract_type_name,
	contract_usage_type,
	create_date,
	change_date
)
VALUES (
	3,
	1,
	'3',
	'Leasinggesellschaften',
	'G',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

INSERT INTO lcu_contract_type (
	contract_type_id,
	contract_type_group_id,
	contract_type_code,
	contract_type_name,
	contract_usage_type,
	create_date,
	change_date
)
VALUES (
	4,
	1,
	'4',
	'Autovermieter - überregional',
	'6',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

INSERT INTO lcu_contract_type (
	contract_type_id,
	contract_type_group_id,
	contract_type_code,
	contract_type_name,
	contract_usage_type,
	create_date,
	change_date
)
VALUES (
	5,
	1,
	'5',
	'Autovermeiter - regional',
	'6',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);


INSERT INTO lcu_contract_type (
	contract_type_id,
	contract_type_group_id,
	contract_type_code,
	contract_type_name,
	contract_usage_type,
	create_date,
	change_date
)
VALUES (
	6,
	1,
	'6',
	'Verband',
	'G',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

INSERT INTO lcu_contract_type (
	contract_type_id,
	contract_type_group_id,
	contract_type_code,
	contract_type_name,
	contract_usage_type,
	create_date,
	change_date
)
VALUES (
	7,
	1,
	'7',
	'BK mit Lieferabkommen',
	'G',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

INSERT INTO lcu_contract_type (
	contract_type_id,
	contract_type_group_id,
	contract_type_code,
	contract_type_name,
	contract_usage_type,
	create_date,
	change_date
)
VALUES (
	8,
	1,
	'8',
	'BK mit Rahmenabkommen',
	'G',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

INSERT INTO lcu_contract_type (
	contract_type_id,
	contract_type_group_id,
	contract_type_code,
	contract_type_name,
	contract_usage_type,
	create_date,
	change_date
)
VALUES (
	9,
	1,
	'9',
	'EU-Vertrag',
	'G',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

INSERT INTO lcu_contract_type (
	contract_type_id,
	contract_type_group_id,
	contract_type_code,
	contract_type_name,
	contract_usage_type,
	create_date,
	change_date
)
VALUES (
	10,
	1,
	'10',
	'Sonderprämie',
	'G',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

INSERT INTO lcu_contract_type (
	contract_type_id,
	contract_type_group_id,
	contract_type_code,
	contract_type_name,
	contract_usage_type,
	create_date,
	change_date
)
VALUES (
	11,
	1,
	'11',
	'Direktgeschäft',
	'9',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

INSERT INTO lcu_contract_type (
	contract_type_id,
	contract_type_group_id,
	contract_type_code,
	contract_type_name,
	contract_usage_type,
	create_date,
	change_date
)
VALUES (
	12,
	1,
	'12',
	'Fahrschulleasing',
	'G',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

INSERT INTO lcu_contract_type (
	contract_type_id,
	contract_type_group_id,
	contract_type_code,
	contract_type_name,
	contract_usage_type,
	create_date,
	change_date
)
VALUES (
	13,
	1,
	'13',
	'Behörde',
	'G',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

-- Citroen --
INSERT INTO lcu_contract_type (
	contract_type_id,
	contract_type_group_id,
	contract_type_code,
	contract_type_name,
	contract_usage_type,
	create_date,
	change_date
)
VALUES (
	101,
	101,
	'101',
	'M',
	'K',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

INSERT INTO lcu_contract_type (
	contract_type_id,
	contract_type_group_id,
	contract_type_code,
	contract_type_name,
	contract_usage_type,
	create_date,
	change_date
)
VALUES (
	102,
	101,
	'102',
	'L',
	'G',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

INSERT INTO lcu_contract_type (
	contract_type_id,
	contract_type_group_id,
	contract_type_code,
	contract_type_name,
	contract_usage_type,
	create_date,
	change_date
)
VALUES (
	103,
	101,
	'103',
	'XL',
	'G',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

INSERT INTO lcu_contract_type (
	contract_type_id,
	contract_type_group_id,
	contract_type_code,
	contract_type_name,
	contract_usage_type,
	create_date,
	change_date
)
VALUES (
	104,
	101,
	'104',
	'TL',
	'G',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);


----- CONTRACT TYPE USER ROLE -----
-- Peugeot --

INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1,
	1,
	1,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	2,
	1,
	2,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	3,
	1,
	3,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	4,
	1,
	4,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	5,
	1,
	5,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	6,
	1,
	6,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	7,
	1,
	7,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	8,
	1,
	11,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	9,
	1,
	12,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	10,
	2,
	1,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	11,
	2,
	2,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	12,
	2,
	3,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	13,
	2,
	4,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	14,
	2,
	5,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	15,
	2,
	6,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	16,
	2,
	7,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	17,
	2,
	11,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	18,
	2,
	12,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	19,
	3,
	1,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	20,
	3,
	2,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	21,
	3,
	3,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	22,
	3,
	4,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	23,
	3,
	5,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	24,
	3,
	6,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	25,
	3,
	7,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	26,
	3,
	11,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	27,
	3,
	12,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	28,
	4,
	1,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	29,
	4,
	2,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	30,
	4,
	3,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	31,
	4,
	4,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	32,
	4,
	5,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	33,
	4,
	6,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	34,
	4,
	7,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	35,
	4,
	11,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	36,
	4,
	12,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

-- Type 5 <- allowed for all user types

INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	46,
	6,
	1,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	47,
	6,
	2,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	48,
	6,
	3,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	49,
	6,
	4,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	50,
	6,
	5,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	51,
	6,
	6,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

-- Type 7 <- allowed for all user types

INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	64,
	8,
	1,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	65,
	8,
	2,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	66,
	8,
	3,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	67,
	8,
	4,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	68,
	8,
	5,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	69,
	8,
	6,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	70,
	8,
	7,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	71,
	8,
	11,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	72,
	8,
	12,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	73,
	9,
	1,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	74,
	9,
	2,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	75,
	9,
	3,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	76,
	9,
	4,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	77,
	9,
	5,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	78,
	9,
	6,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	79,
	9,
	7,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	80,
	9,
	11,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	81,
	9,
	12,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	82,
	10,
	1,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	83,
	10,
	2,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	84,
	10,
	3,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	85,
	10,
	4,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	86,
	10,
	5,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	87,
	10,
	6,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	88,
	10,
	7,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	89,
	10,
	11,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	90,
	10,
	12,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	91,
	11,
	1,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	92,
	11,
	2,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	93,
	11,
	3,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	94,
	11,
	4,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	95,
	11,
	5,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	96,
	11,
	6,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	97,
	11,
	7,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	98,
	11,
	11,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	99,
	11,
	12,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	100,
	12,
	1,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	101,
	12,
	2,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	102,
	12,
	3,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	103,
	12,
	4,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	104,
	12,
	5,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	105,
	12,
	6,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	106,
	12,
	7,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	107,
	12,
	11,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	108,
	12,
	12,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

-- Type 13 <- not defined in specification

-- Citroen --
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1001,
	101,
	1,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1002,
	101,
	2,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1003,
	101,
	3,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1004,
	101,
	4,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1005,
	101,
	5,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1006,
	101,
	6,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1007,
	101,
	7,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1008,
	101,
	11,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1009,
	101,
	12,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1010,
	102,
	1,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1011,
	102,
	2,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1012,
	102,
	3,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1013,
	102,
	4,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1014,
	102,
	5,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1015,
	102,
	6,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1016,
	102,
	7,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1017,
	102,
	11,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1018,
	102,
	12,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1019,
	103,
	1,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1020,
	103,
	2,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1021,
	103,
	3,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1022,
	103,
	4,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1023,
	103,
	5,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1024,
	103,
	6,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1025,
	103,
	7,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1026,
	103,
	11,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1027,
	103,
	12,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1028,
	104,
	1,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1029,
	104,
	2,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1030,
	104,
	3,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1031,
	104,
	4,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1032,
	104,
	5,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1033,
	104,
	6,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1034,
	104,
	7,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1035,
	104,
	11,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_type_user_role(
	contract_type_user_role_id,
	contract_type_id,
	user_role_def_id,
	create_date,
	change_date
)
VALUES (
	1036,
	104,
	12,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);


----- CAR MODEL -----
-- Peugeot --
INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_name,
	create_date,
	change_date
)
VALUES (
	1,
	1,
	'iOn',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_name,
	create_date,
	change_date
)
VALUES (
	2,
	1,
	'107 Serienmodelle',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_name,
	create_date,
	change_date
)
VALUES (
	3,
	1,
	'206+ Serienmodelle',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_name,
	create_date,
	change_date
)
VALUES (
	4,
	1,
	'207 CC Serienmodelle',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_name,
	create_date,
	change_date
)
VALUES (
	5,
	1,
	'208 Serienmodelle',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_name,
	create_date,
	change_date
)
VALUES (
	6,
	1,
	'308 CC Serienmodelle',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_name,
	create_date,
	change_date
)
VALUES (
	7,
	1,
	'RCZ',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_name,
	create_date,
	change_date
)
VALUES (
	8,
	1,
	'3008 Serienmodelle',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_name,
	create_date,
	change_date
)
VALUES (
	9,
	1,
	'3008 Hybrid',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_name,
	create_date,
	change_date
)
VALUES (
	10,
	1,
	'4008 Serienmodelle',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

-- Citroen --
INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_name,
	create_date,
	change_date
)
VALUES (
	101,
	2,
	'C-ZERO',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_name,
	create_date,
	change_date
)
VALUES (
	102,
	2,
	'C1',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_name,
	create_date,
	change_date
)
VALUES (
	103,
	2,
	'Nemo PKW Benziner',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_name,
	create_date,
	change_date
)
VALUES (
	104,
	2,
	'C3 MJ 2012 Benziner',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_name,
	create_date,
	change_date
)
VALUES (
	105,
	2,
	'C3 Picasso Benziner',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_name,
	create_date,
	change_date
)
VALUES (
	106,
	2,
	'DS3',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_name,
	create_date,
	change_date
)
VALUES (
	107,
	2,
	'C4 Benziner',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_name,
	create_date,
	change_date
)
VALUES (
	108,
	2,
	'DS4',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_name,
	create_date,
	change_date
)
VALUES (
	109,
	2,
	'C4 Aircross',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_name,
	create_date,
	change_date
)
VALUES (
	110,
	2,
	'Berlingo PKW Benziner',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

COMMIT;