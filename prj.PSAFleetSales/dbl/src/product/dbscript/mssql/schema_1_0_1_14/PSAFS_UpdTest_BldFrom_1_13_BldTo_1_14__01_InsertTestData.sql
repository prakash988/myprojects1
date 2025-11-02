BEGIN TRANSACTION;

----- CONTRACT CONDITION -----
-- Peugeot --
INSERT INTO lcu_contract_condition(
	contract_condition_id,
	contract_type_id,
	valid_since,
	valid_until,
	create_date,
	change_date
)
VALUES (
	1,
	1,
	'2014-01-01',
	'2014-12-31',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition(
	contract_condition_id,
	contract_type_id,
	valid_since,
	valid_until,
	create_date,
	change_date
)
VALUES (
	2,
	2,
	'2014-01-01',
	'2014-12-31',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition(
	contract_condition_id,
	contract_type_id,
	valid_since,
	valid_until,
	create_date,
	change_date
)
VALUES (
	3,
	3,
	'2014-01-01',
	'2014-12-31',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition(
	contract_condition_id,
	contract_type_id,
	valid_since,
	valid_until,
	create_date,
	change_date
)
VALUES (
	4,
	4,
	'2014-01-01',
	'2014-12-31',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition(
	contract_condition_id,
	contract_type_id,
	valid_since,
	valid_until,
	create_date,
	change_date
)
VALUES (
	5,
	5,
	'2014-01-01',
	'2014-12-31',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition(
	contract_condition_id,
	contract_type_id,
	valid_since,
	valid_until,
	create_date,
	change_date
)
VALUES (
	6,
	6,
	'2014-01-01',
	'2014-12-31',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition(
	contract_condition_id,
	contract_type_id,
	valid_since,
	valid_until,
	create_date,
	change_date
)
VALUES (
	7,
	7,
	'2014-01-01',
	'2014-12-31',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition(
	contract_condition_id,
	contract_type_id,
	valid_since,
	valid_until,
	create_date,
	change_date
)
VALUES (
	8,
	8,
	'2014-01-01',
	'2014-12-31',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition(
	contract_condition_id,
	contract_type_id,
	valid_since,
	valid_until,
	create_date,
	change_date
)
VALUES (
	9,
	9,
	'2014-01-01',
	'2014-12-31',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition(
	contract_condition_id,
	contract_type_id,
	valid_since,
	valid_until,
	create_date,
	change_date
)
VALUES (
	10,
	10,
	'2014-01-01',
	'2014-12-31',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition(
	contract_condition_id,
	contract_type_id,
	valid_since,
	valid_until,
	create_date,
	change_date
)
VALUES (
	11,
	11,
	'2014-01-01',
	'2014-12-31',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition(
	contract_condition_id,
	contract_type_id,
	valid_since,
	valid_until,
	create_date,
	change_date
)
VALUES (
	12,
	12,
	'2014-01-01',
	'2014-12-31',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition(
	contract_condition_id,
	contract_type_id,
	valid_since,
	valid_until,
	create_date,
	change_date
)
VALUES (
	13,
	13,
	'2014-01-01',
	'2014-12-31',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

-- Citroen --
INSERT INTO lcu_contract_condition(
	contract_condition_id,
	contract_type_id,
	valid_since,
	valid_until,
	create_date,
	change_date
)
VALUES (
	1001,
	101,
	'2014-01-01',
	'2014-12-31',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition(
	contract_condition_id,
	contract_type_id,
	valid_since,
	valid_until,
	create_date,
	change_date
)
VALUES (
	1002,
	102,
	'2014-01-01',
	'2014-12-31',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition(
	contract_condition_id,
	contract_type_id,
	valid_since,
	valid_until,
	create_date,
	change_date
)
VALUES (
	1003,
	103,
	'2014-01-01',
	'2014-12-31',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition(
	contract_condition_id,
	contract_type_id,
	valid_since,
	valid_until,
	create_date,
	change_date
)
VALUES (
	1004,
	104,
	'2014-01-01',
	'2014-12-31',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);


----- CONTRACT CONDITION CAR MODEL -----
-- Peugeot --
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1,
	1,
	1,
	1,
	NULL,
	1,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	2,
	1,
	2,
	1,
	NULL,
	2,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	3,
	1,
	3,
	1,
	NULL,
	3,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	4,
	1,
	4,
	1,
	NULL,
	4,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	5,
	1,
	5,
	1,
	NULL,
	5,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	6,
	1,
	6,
	1,
	NULL,
	6,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	7,
	1,
	7,
	1,
	NULL,
	7,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	8,
	1,
	8,
	1,
	NULL,
	8,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	9,
	1,
	9,
	1,
	NULL,
	9,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	10,
	1,
	10,
	1,
	NULL,
	10,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	11,
	2,
	1,
	1,
	NULL,
	11,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	12,
	2,
	2,
	1,
	NULL,
	12,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	13,
	2,
	3,
	1,
	NULL,
	13,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	14,
	2,
	4,
	1,
	NULL,
	14,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	15,
	2,
	5,
	1,
	NULL,
	15,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	16,
	2,
	6,
	1,
	NULL,
	16,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	17,
	2,
	7,
	1,
	NULL,
	17,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	18,
	2,
	8,
	1,
	NULL,
	18,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	19,
	2,
	9,
	1,
	NULL,
	19,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	20,
	2,
	10,
	1,
	NULL,
	20,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	21,
	3,
	1,
	1,
	NULL,
	21,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	22,
	3,
	2,
	1,
	NULL,
	22,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	23,
	3,
	3,
	1,
	NULL,
	23,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	24,
	3,
	4,
	1,
	NULL,
	24,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	25,
	3,
	5,
	1,
	NULL,
	25,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	26,
	3,
	6,
	1,
	NULL,
	26,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	27,
	3,
	7,
	1,
	NULL,
	27,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	28,
	3,
	8,
	1,
	NULL,
	28,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	29,
	3,
	9,
	1,
	NULL,
	29,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	30,
	3,
	10,
	1,
	NULL,
	30,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	31,
	4,
	1,
	1,
	NULL,
	31,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	32,
	4,
	2,
	1,
	NULL,
	32,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	33,
	4,
	3,
	1,
	NULL,
	33,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	34,
	4,
	4,
	1,
	NULL,
	34,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	35,
	4,
	5,
	1,
	NULL,
	35,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	36,
	4,
	6,
	1,
	NULL,
	36,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	37,
	4,
	7,
	1,
	NULL,
	37,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	38,
	4,
	8,
	1,
	NULL,
	38,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	39,
	4,
	9,
	1,
	NULL,
	39,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	40,
	4,
	10,
	1,
	NULL,
	40,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	41,
	5,
	1,
	1,
	NULL,
	41,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	42,
	5,
	2,
	1,
	NULL,
	42,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	43,
	5,
	3,
	1,
	NULL,
	43,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	44,
	5,
	4,
	1,
	NULL,
	44,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	45,
	5,
	5,
	1,
	NULL,
	45,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	46,
	5,
	6,
	1,
	NULL,
	46,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	47,
	5,
	7,
	1,
	NULL,
	47,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	48,
	5,
	8,
	1,
	NULL,
	48,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	49,
	5,
	9,
	1,
	NULL,
	49,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	50,
	5,
	10,
	1,
	NULL,
	50,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	51,
	6,
	1,
	1,
	NULL,
	51,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	52,
	6,
	2,
	1,
	NULL,
	52,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	53,
	6,
	3,
	1,
	NULL,
	53,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	54,
	6,
	4,
	1,
	NULL,
	54,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	55,
	6,
	5,
	1,
	NULL,
	55,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	56,
	6,
	6,
	1,
	NULL,
	56,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	57,
	6,
	7,
	1,
	NULL,
	57,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	58,
	6,
	8,
	1,
	NULL,
	58,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	59,
	6,
	9,
	1,
	NULL,
	59,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	60,
	6,
	10,
	1,
	NULL,
	60,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	61,
	7,
	1,
	1,
	NULL,
	61,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	62,
	7,
	2,
	1,
	NULL,
	62,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	63,
	7,
	3,
	1,
	NULL,
	63,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	64,
	7,
	4,
	1,
	NULL,
	64,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	65,
	7,
	5,
	1,
	NULL,
	65,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	66,
	7,
	6,
	1,
	NULL,
	66,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	67,
	7,
	7,
	1,
	NULL,
	67,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	68,
	7,
	8,
	1,
	NULL,
	68,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	69,
	7,
	9,
	1,
	NULL,
	69,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	70,
	7,
	10,
	1,
	NULL,
	70,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	71,
	8,
	1,
	1,
	NULL,
	71,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	72,
	8,
	2,
	1,
	NULL,
	72,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	73,
	8,
	3,
	1,
	NULL,
	73,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	74,
	8,
	4,
	1,
	NULL,
	74,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	75,
	8,
	5,
	1,
	NULL,
	75,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	76,
	8,
	6,
	1,
	NULL,
	76,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	77,
	8,
	7,
	1,
	NULL,
	77,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	78,
	8,
	8,
	1,
	NULL,
	78,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	79,
	8,
	9,
	1,
	NULL,
	79,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	80,
	8,
	10,
	1,
	NULL,
	80,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	81,
	9,
	1,
	1,
	NULL,
	81,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	82,
	9,
	2,
	1,
	NULL,
	82,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	83,
	9,
	3,
	1,
	NULL,
	83,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	84,
	9,
	4,
	1,
	NULL,
	84,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	85,
	9,
	5,
	1,
	NULL,
	85,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	86,
	9,
	6,
	1,
	NULL,
	86,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	87,
	9,
	7,
	1,
	NULL,
	87,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	88,
	9,
	8,
	1,
	NULL,
	88,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	89,
	9,
	9,
	1,
	NULL,
	89,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	90,
	9,
	10,
	1,
	NULL,
	90,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	91,
	10,
	1,
	1,
	NULL,
	91,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	92,
	10,
	2,
	1,
	NULL,
	92,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	93,
	10,
	3,
	1,
	NULL,
	93,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	94,
	10,
	4,
	1,
	NULL,
	94,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	95,
	10,
	5,
	1,
	NULL,
	95,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	96,
	10,
	6,
	1,
	NULL,
	96,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	97,
	10,
	7,
	1,
	NULL,
	97,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	98,
	10,
	8,
	1,
	NULL,
	98,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	99,
	10,
	9,
	1,
	NULL,
	99,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	100,
	10,
	10,
	1,
	NULL,
	100,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	101,
	11,
	1,
	1,
	NULL,
	101,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	102,
	11,
	2,
	1,
	NULL,
	102,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	103,
	11,
	3,
	1,
	NULL,
	103,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	104,
	11,
	4,
	1,
	NULL,
	104,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	105,
	11,
	5,
	1,
	NULL,
	105,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	106,
	11,
	6,
	1,
	NULL,
	106,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	107,
	11,
	7,
	1,
	NULL,
	107,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	108,
	11,
	8,
	1,
	NULL,
	108,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	109,
	11,
	9,
	1,
	NULL,
	109,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	110,
	11,
	10,
	1,
	NULL,
	110,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	111,
	12,
	1,
	1,
	NULL,
	111,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	112,
	12,
	2,
	1,
	NULL,
	112,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	113,
	12,
	3,
	1,
	NULL,
	113,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	114,
	12,
	4,
	1,
	NULL,
	114,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	115,
	12,
	5,
	1,
	NULL,
	115,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	116,
	12,
	6,
	1,
	NULL,
	116,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	117,
	12,
	7,
	1,
	NULL,
	117,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	118,
	12,
	8,
	1,
	NULL,
	118,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	119,
	12,
	9,
	1,
	NULL,
	119,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	120,
	12,
	10,
	1,
	NULL,
	120,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	121,
	13,
	1,
	1,
	NULL,
	121,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	122,
	13,
	2,
	1,
	NULL,
	122,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	123,
	13,
	3,
	1,
	NULL,
	123,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	124,
	13,
	4,
	1,
	NULL,
	124,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	125,
	13,
	5,
	1,
	NULL,
	125,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	126,
	13,
	6,
	1,
	NULL,
	126,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	127,
	13,
	7,
	1,
	NULL,
	127,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	128,
	13,
	8,
	1,
	NULL,
	128,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	129,
	13,
	9,
	1,
	NULL,
	129,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	130,
	13,
	10,
	1,
	NULL,
	130,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

-- Citroen --
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1001,
	1001,
	101,
	1,
	'FKR0102013',
	1,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1002,
	1001,
	102,
	1,
	'FKR0102013',
	2,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1003,
	1001,
	103,
	1,
	'FKR0102013',
	3,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1004,
	1001,
	104,
	1,
	'FKR0102013',
	4,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1005,
	1001,
	105,
	1,
	'FKR0102013',
	5,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1006,
	1001,
	106,
	1,
	'FKR0102013',
	6,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1007,
	1001,
	107,
	1,
	'FKR0102013',
	7,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1008,
	1001,
	108,
	1,
	'FKR0102013',
	8,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1009,
	1001,
	109,
	1,
	'FKR0102013',
	9,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1010,
	1001,
	110,
	1,
	'FKR0102013',
	10,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1011,
	1002,
	101,
	1,
	'FKR0102013',
	11,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1012,
	1002,
	102,
	1,
	'FKR0102013',
	12,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1013,
	1002,
	103,
	1,
	'FKR0102013',
	13,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1014,
	1002,
	104,
	1,
	'FKR0102013',
	14,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1015,
	1002,
	105,
	1,
	'FKR0102013',
	15,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1016,
	1002,
	106,
	1,
	'FKR0102013',
	16,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1017,
	1002,
	107,
	1,
	'FKR0102013',
	17,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1018,
	1002,
	108,
	1,
	'FKR0102013',
	18,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1019,
	1002,
	109,
	1,
	'FKR0102013',
	19,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1020,
	1002,
	110,
	1,
	'FKR0102013',
	20,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1021,
	1003,
	101,
	1,
	'FKR0102013',
	21,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1022,
	1003,
	102,
	1,
	'FKR0102013',
	22,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1023,
	1003,
	103,
	1,
	'FKR0102013',
	23,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1024,
	1003,
	104,
	1,
	'FKR0102013',
	24,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1025,
	1003,
	105,
	1,
	'FKR0102013',
	25,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1026,
	1003,
	106,
	1,
	'FKR0102013',
	26,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1027,
	1003,
	107,
	1,
	'FKR0102013',
	27,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1028,
	1003,
	108,
	1,
	'FKR0102013',
	28,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1029,
	1003,
	109,
	1,
	'FKR0102013',
	29,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1030,
	1003,
	110,
	1,
	'FKR0102013',
	30,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1031,
	1004,
	101,
	1,
	'FKR0102013',
	31,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1032,
	1004,
	102,
	1,
	'FKR0102013',
	32,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1033,
	1004,
	103,
	1,
	'FKR0102013',
	33,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1034,
	1004,
	104,
	1,
	'FKR0102013',
	34,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1035,
	1004,
	105,
	1,
	'FKR0102013',
	35,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1036,
	1004,
	106,
	1,
	'FKR0102013',
	36,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1037,
	1004,
	107,
	1,
	'FKR0102013',
	37,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1038,
	1004,
	108,
	1,
	'FKR0102013',
	38,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1039,
	1004,
	109,
	1,
	'FKR0102013',
	39,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model(
	contract_condition_car_model_id,
	contract_condition_id,
	car_model_id,
	active,
	action_code,
	sort_order,
	create_date,
	change_date
)
VALUES (
	1040,
	1004,
	110,
	1,
	'FKR0102013',
	40,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);


----- CONTRACT CONDITION CAR MODEL BONUS -----
-- Peugeot --
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	1,
	1,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	2,
	1,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	3,
	1,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	4,
	1,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	5,
	1,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	6,
	2,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	7,
	2,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	8,
	2,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	9,
	2,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10,
	2,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	11,
	3,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	12,
	3,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	13,
	3,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	14,
	3,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	15,
	3,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	16,
	4,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	17,
	4,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	18,
	4,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	19,
	4,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	20,
	4,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	21,
	5,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	22,
	5,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	23,
	5,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	24,
	5,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	25,
	5,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	26,
	6,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	27,
	6,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	28,
	6,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	29,
	6,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	30,
	6,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	31,
	7,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	32,
	7,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	33,
	7,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	34,
	7,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	35,
	7,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	36,
	8,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	37,
	8,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	38,
	8,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	39,
	8,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	40,
	8,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	41,
	9,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	42,
	9,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	43,
	9,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	44,
	9,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	45,
	9,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	46,
	10,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	47,
	10,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	48,
	10,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	49,
	10,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	50,
	10,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	51,
	11,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	52,
	11,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	53,
	11,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	54,
	11,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	55,
	11,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	56,
	12,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	57,
	12,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	58,
	12,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	59,
	12,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	60,
	12,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	61,
	13,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	62,
	13,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	63,
	13,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	64,
	13,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	65,
	13,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	66,
	14,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	67,
	14,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	68,
	14,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	69,
	14,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	70,
	14,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	71,
	15,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	72,
	15,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	73,
	15,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	74,
	15,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	75,
	15,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	76,
	16,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	77,
	16,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	78,
	16,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	79,
	16,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	80,
	16,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	81,
	17,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	82,
	17,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	83,
	17,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	84,
	17,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	85,
	17,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	86,
	18,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	87,
	18,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	88,
	18,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	89,
	18,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	90,
	18,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	91,
	19,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	92,
	19,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	93,
	19,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	94,
	19,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	95,
	19,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	96,
	20,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	97,
	20,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	98,
	20,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	99,
	20,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100,
	20,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	101,
	21,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	102,
	21,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	103,
	21,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	104,
	21,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	105,
	21,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	106,
	22,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	107,
	22,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	108,
	22,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	109,
	22,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	110,
	22,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	111,
	23,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	112,
	23,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	113,
	23,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	114,
	23,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	115,
	23,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	116,
	24,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	117,
	24,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	118,
	24,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	119,
	24,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	120,
	24,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	121,
	25,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	122,
	25,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	123,
	25,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	124,
	25,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	125,
	25,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	126,
	26,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	127,
	26,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	128,
	26,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	129,
	26,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	130,
	26,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	131,
	27,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	132,
	27,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	133,
	27,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	134,
	27,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	135,
	27,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	136,
	28,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	137,
	28,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	138,
	28,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	139,
	28,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	140,
	28,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	141,
	29,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	142,
	29,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	143,
	29,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	144,
	29,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	145,
	29,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	146,
	30,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	147,
	30,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	148,
	30,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	149,
	30,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	150,
	30,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	151,
	31,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	152,
	31,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	153,
	31,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	154,
	31,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	155,
	31,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	156,
	32,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	157,
	32,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	158,
	32,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	159,
	32,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	160,
	32,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	161,
	33,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	162,
	33,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	163,
	33,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	164,
	33,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	165,
	33,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	166,
	34,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	167,
	34,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	168,
	34,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	169,
	34,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	170,
	34,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	171,
	35,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	172,
	35,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	173,
	35,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	174,
	35,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	175,
	35,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	176,
	36,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	177,
	36,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	178,
	36,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	179,
	36,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	180,
	36,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	181,
	37,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	182,
	37,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	183,
	37,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	184,
	37,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	185,
	37,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	186,
	38,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	187,
	38,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	188,
	38,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	189,
	38,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	190,
	38,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	191,
	39,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	192,
	39,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	193,
	39,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	194,
	39,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	195,
	39,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	196,
	40,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	197,
	40,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	198,
	40,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	199,
	40,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	200,
	40,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	201,
	41,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	202,
	41,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	203,
	41,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	204,
	41,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	205,
	41,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	206,
	42,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	207,
	42,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	208,
	42,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	209,
	42,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	210,
	42,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	211,
	43,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	212,
	43,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	213,
	43,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	214,
	43,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	215,
	43,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	216,
	44,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	217,
	44,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	218,
	44,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	219,
	44,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	220,
	44,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	221,
	45,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	222,
	45,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	223,
	45,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	224,
	45,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	225,
	45,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	226,
	46,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	227,
	46,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	228,
	46,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	229,
	46,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	230,
	46,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	231,
	47,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	232,
	47,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	233,
	47,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	234,
	47,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	235,
	47,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	236,
	48,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	237,
	48,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	238,
	48,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	239,
	48,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	240,
	48,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	241,
	49,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	242,
	49,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	243,
	49,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	244,
	49,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	245,
	49,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	246,
	50,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	247,
	50,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	248,
	50,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	249,
	50,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	250,
	50,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	251,
	51,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	252,
	51,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	253,
	51,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	254,
	51,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	255,
	51,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	256,
	52,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	257,
	52,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	258,
	52,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	259,
	52,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	260,
	52,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	261,
	53,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	262,
	53,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	263,
	53,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	264,
	53,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	265,
	53,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	266,
	54,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	267,
	54,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	268,
	54,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	269,
	54,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	270,
	54,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	271,
	55,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	272,
	55,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	273,
	55,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	274,
	55,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	275,
	55,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	276,
	56,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	277,
	56,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	278,
	56,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	279,
	56,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	280,
	56,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	281,
	57,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	282,
	57,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	283,
	57,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	284,
	57,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	285,
	57,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	286,
	58,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	287,
	58,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	288,
	58,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	289,
	58,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	290,
	58,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	291,
	59,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	292,
	59,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	293,
	59,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	294,
	59,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	295,
	59,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	296,
	60,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	297,
	60,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	298,
	60,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	299,
	60,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	300,
	60,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	301,
	61,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	302,
	61,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	303,
	61,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	304,
	61,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	305,
	61,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	306,
	62,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	307,
	62,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	308,
	62,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	309,
	62,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	310,
	62,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	311,
	63,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	312,
	63,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	313,
	63,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	314,
	63,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	315,
	63,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	316,
	64,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	317,
	64,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	318,
	64,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	319,
	64,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	320,
	64,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	321,
	65,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	322,
	65,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	323,
	65,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	324,
	65,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	325,
	65,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	326,
	66,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	327,
	66,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	328,
	66,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	329,
	66,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	330,
	66,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	331,
	67,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	332,
	67,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	333,
	67,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	334,
	67,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	335,
	67,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	336,
	68,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	337,
	68,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	338,
	68,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	339,
	68,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	340,
	68,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	341,
	69,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	342,
	69,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	343,
	69,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	344,
	69,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	345,
	69,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	346,
	70,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	347,
	70,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	348,
	70,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	349,
	70,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	350,
	70,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	351,
	71,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	352,
	71,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	353,
	71,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	354,
	71,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	355,
	71,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	356,
	72,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	357,
	72,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	358,
	72,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	359,
	72,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	360,
	72,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	361,
	73,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	362,
	73,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	363,
	73,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	364,
	73,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	365,
	73,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	366,
	74,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	367,
	74,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	368,
	74,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	369,
	74,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	370,
	74,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	371,
	75,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	372,
	75,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	373,
	75,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	374,
	75,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	375,
	75,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	376,
	76,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	377,
	76,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	378,
	76,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	379,
	76,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	380,
	76,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	381,
	77,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	382,
	77,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	383,
	77,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	384,
	77,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	385,
	77,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	386,
	78,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	387,
	78,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	388,
	78,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	389,
	78,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	390,
	78,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	391,
	79,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	392,
	79,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	393,
	79,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	394,
	79,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	395,
	79,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	396,
	80,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	397,
	80,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	398,
	80,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	399,
	80,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	400,
	80,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	401,
	81,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	402,
	81,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	403,
	81,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	404,
	81,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	405,
	81,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	406,
	82,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	407,
	82,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	408,
	82,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	409,
	82,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	410,
	82,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	411,
	83,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	412,
	83,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	413,
	83,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	414,
	83,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	415,
	83,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	416,
	84,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	417,
	84,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	418,
	84,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	419,
	84,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	420,
	84,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	421,
	85,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	422,
	85,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	423,
	85,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	424,
	85,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	425,
	85,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	426,
	86,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	427,
	86,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	428,
	86,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	429,
	86,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	430,
	86,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	431,
	87,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	432,
	87,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	433,
	87,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	434,
	87,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	435,
	87,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	436,
	88,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	437,
	88,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	438,
	88,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	439,
	88,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	440,
	88,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	441,
	89,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	442,
	89,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	443,
	89,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	444,
	89,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	445,
	89,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	446,
	90,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	447,
	90,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	448,
	90,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	449,
	90,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	450,
	90,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	451,
	91,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	452,
	91,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	453,
	91,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	454,
	91,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	455,
	91,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	456,
	92,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	457,
	92,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	458,
	92,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	459,
	92,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	460,
	92,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	461,
	93,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	462,
	93,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	463,
	93,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	464,
	93,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	465,
	93,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	466,
	94,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	467,
	94,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	468,
	94,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	469,
	94,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	470,
	94,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	471,
	95,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	472,
	95,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	473,
	95,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	474,
	95,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	475,
	95,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	476,
	96,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	477,
	96,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	478,
	96,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	479,
	96,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	480,
	96,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	481,
	97,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	482,
	97,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	483,
	97,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	484,
	97,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	485,
	97,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	486,
	98,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	487,
	98,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	488,
	98,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	489,
	98,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	490,
	98,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	491,
	99,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	492,
	99,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	493,
	99,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	494,
	99,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	495,
	99,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	496,
	100,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	497,
	100,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	498,
	100,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	499,
	100,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	500,
	100,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	501,
	101,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	502,
	101,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	503,
	101,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	504,
	101,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	505,
	101,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	506,
	102,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	507,
	102,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	508,
	102,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	509,
	102,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	510,
	102,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	511,
	103,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	512,
	103,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	513,
	103,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	514,
	103,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	515,
	103,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	516,
	104,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	517,
	104,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	518,
	104,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	519,
	104,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	520,
	104,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	521,
	105,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	522,
	105,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	523,
	105,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	524,
	105,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	525,
	105,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	526,
	106,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	527,
	106,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	528,
	106,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	529,
	106,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	530,
	106,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	531,
	107,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	532,
	107,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	533,
	107,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	534,
	107,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	535,
	107,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	536,
	108,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	537,
	108,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	538,
	108,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	539,
	108,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	540,
	108,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	541,
	109,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	542,
	109,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	543,
	109,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	544,
	109,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	545,
	109,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	546,
	110,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	547,
	110,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	548,
	110,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	549,
	110,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	550,
	110,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	551,
	111,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	552,
	111,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	553,
	111,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	554,
	111,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	555,
	111,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	556,
	112,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	557,
	112,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	558,
	112,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	559,
	112,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	560,
	112,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	561,
	113,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	562,
	113,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	563,
	113,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	564,
	113,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	565,
	113,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	566,
	114,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	567,
	114,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	568,
	114,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	569,
	114,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	570,
	114,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	571,
	115,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	572,
	115,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	573,
	115,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	574,
	115,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	575,
	115,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	576,
	116,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	577,
	116,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	578,
	116,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	579,
	116,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	580,
	116,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	581,
	117,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	582,
	117,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	583,
	117,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	584,
	117,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	585,
	117,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	586,
	118,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	587,
	118,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	588,
	118,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	589,
	118,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	590,
	118,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	591,
	119,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	592,
	119,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	593,
	119,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	594,
	119,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	595,
	119,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	596,
	120,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	597,
	120,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	598,
	120,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	599,
	120,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	600,
	120,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	601,
	121,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	602,
	121,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	603,
	121,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	604,
	121,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	605,
	121,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	606,
	122,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	607,
	122,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	608,
	122,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	609,
	122,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	610,
	122,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	611,
	123,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	612,
	123,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	613,
	123,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	614,
	123,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	615,
	123,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	616,
	124,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	617,
	124,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	618,
	124,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	619,
	124,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	620,
	124,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	621,
	125,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	622,
	125,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	623,
	125,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	624,
	125,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	625,
	125,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	626,
	126,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	627,
	126,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	628,
	126,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	629,
	126,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	630,
	126,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	631,
	127,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	632,
	127,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	633,
	127,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	634,
	127,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	635,
	127,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	636,
	128,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	637,
	128,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	638,
	128,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	639,
	128,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	640,
	128,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	641,
	129,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	642,
	129,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	643,
	129,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	644,
	129,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	645,
	129,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	646,
	130,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	647,
	130,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	648,
	130,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	649,
	130,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	650,
	130,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

-- Citroen --
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10001,
	1001,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10002,
	1001,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10003,
	1001,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10004,
	1001,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10005,
	1001,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10006,
	1002,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10007,
	1002,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10008,
	1002,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10009,
	1002,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10010,
	1002,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10011,
	1003,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10012,
	1003,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10013,
	1003,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10014,
	1003,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10015,
	1003,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10016,
	1004,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10017,
	1004,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10018,
	1004,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10019,
	1004,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10020,
	1004,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10021,
	1005,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10022,
	1005,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10023,
	1005,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10024,
	1005,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10025,
	1005,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10026,
	1006,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10027,
	1006,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10028,
	1006,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10029,
	1006,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10030,
	1006,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10031,
	1007,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10032,
	1007,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10033,
	1007,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10034,
	1007,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10035,
	1007,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10036,
	1008,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10037,
	1008,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10038,
	1008,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10039,
	1008,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10040,
	1008,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10041,
	1009,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10042,
	1009,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10043,
	1009,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10044,
	1009,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10045,
	1009,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10046,
	1010,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10047,
	1010,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10048,
	1010,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10049,
	1010,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10050,
	1010,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10051,
	1011,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10052,
	1011,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10053,
	1011,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10054,
	1011,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10055,
	1011,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10056,
	1012,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10057,
	1012,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10058,
	1012,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10059,
	1012,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10060,
	1012,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10061,
	1013,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10062,
	1013,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10063,
	1013,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10064,
	1013,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10065,
	1013,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10066,
	1014,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10067,
	1014,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10068,
	1014,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10069,
	1014,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10070,
	1014,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10071,
	1015,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10072,
	1015,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10073,
	1015,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10074,
	1015,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10075,
	1015,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10076,
	1016,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10077,
	1016,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10078,
	1016,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10079,
	1016,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10080,
	1016,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10081,
	1017,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10082,
	1017,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10083,
	1017,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10084,
	1017,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10085,
	1017,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10086,
	1018,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10087,
	1018,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10088,
	1018,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10089,
	1018,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10090,
	1018,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10091,
	1019,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10092,
	1019,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10093,
	1019,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10094,
	1019,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10095,
	1019,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10096,
	1020,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10097,
	1020,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10098,
	1020,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10099,
	1020,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10100,
	1020,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10101,
	1021,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10102,
	1021,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10103,
	1021,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10104,
	1021,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	10105,
	1021,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100106,
	1022,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100107,
	1022,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100108,
	1022,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100109,
	1022,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100110,
	1022,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100111,
	1023,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100112,
	1023,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100113,
	1023,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100114,
	1023,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100115,
	1023,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100116,
	1024,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100117,
	1024,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100118,
	1024,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100119,
	1024,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100120,
	1024,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100121,
	1025,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100122,
	1025,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100123,
	1025,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100124,
	1025,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100125,
	1025,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100126,
	1026,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100127,
	1026,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100128,
	1026,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100129,
	1026,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100130,
	1026,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100131,
	1027,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100132,
	1027,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100133,
	1027,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100134,
	1027,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100135,
	1027,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100136,
	1028,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100137,
	1028,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100138,
	1028,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100139,
	1028,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100140,
	1028,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100141,
	1029,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100142,
	1029,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100143,
	1029,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100144,
	1029,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100145,
	1029,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100146,
	1030,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100147,
	1030,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100148,
	1030,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100149,
	1030,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100150,
	1030,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100151,
	1031,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100152,
	1031,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100153,
	1031,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100154,
	1031,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100155,
	1031,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100156,
	1032,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100157,
	1032,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100158,
	1032,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100159,
	1032,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100160,
	1032,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100161,
	1033,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100162,
	1033,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100163,
	1033,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100164,
	1033,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100165,
	1033,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100166,
	1034,
	35.0,
	35.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100167,
	1034,
	36.0,
	36.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100168,
	1034,
	37.0,
	37.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100169,
	1034,
	38.0,
	38.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100170,
	1034,
	39.0,
	39.99,
	12.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100171,
	1035,
	40.0,
	40.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100172,
	1035,
	41.0,
	41.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100173,
	1035,
	42.0,
	42.99,
	13.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100174,
	1035,
	43.0,
	43.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100175,
	1035,
	44.0,
	44.99,
	13.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100176,
	1036,
	10.0,
	10.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100177,
	1036,
	11.0,
	11.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100178,
	1036,
	12.0,
	12.99,
	8.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100179,
	1036,
	13.0,
	13.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100180,
	1036,
	14.0,
	14.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100181,
	1037,
	15.0,
	15.99,
	8.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100182,
	1037,
	16.0,
	16.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100183,
	1037,
	17.0,
	17.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100184,
	1037,
	18.0,
	18.99,
	9.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100185,
	1037,
	19.0,
	19.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100186,
	1038,
	20.0,
	20.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100187,
	1038,
	21.0,
	21.99,
	9.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100188,
	1038,
	22.0,
	22.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100189,
	1038,
	23.0,
	23.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100190,
	1038,
	24.0,
	24.99,
	10.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100191,
	1039,
	25.0,
	25.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100192,
	1039,
	26.0,
	26.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100193,
	1039,
	27.0,
	27.99,
	10.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100194,
	1039,
	28.0,
	28.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100195,
	1039,
	29.0,
	29.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100196,
	1040,
	30.0,
	30.99,
	11.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100197,
	1040,
	31.0,
	31.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100198,
	1040,
	32.0,
	32.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100199,
	1040,
	33.0,
	33.99,
	11.5,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);
INSERT INTO lcu_contract_condition_car_model_bonus(
	contract_condition_car_model_bonus_id,
	contract_condition_car_model_id,
	discount_from,
	discount_to,
	bonus,
	is_default,
	create_date,
	change_date
)
VALUES (
	100200,
	1040,
	34.0,
	34.99,
	12.0,
	0,
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

COMMIT;