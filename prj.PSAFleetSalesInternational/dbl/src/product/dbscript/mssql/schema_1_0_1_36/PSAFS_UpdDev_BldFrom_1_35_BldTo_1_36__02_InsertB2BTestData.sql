BEGIN TRANSACTION;

UPDATE lcu_contract_condition_car_model_bonus
SET is_default = 1
FROM lcu_contract_condition_car_model_bonus cmb
	JOIN (
		SELECT contract_condition_car_model_id, MAX(discount_from) as m
		FROM lcu_contract_condition_car_model_bonus
		GROUP BY contract_condition_car_model_id) cmb1 
	ON cmb.contract_condition_car_model_id = cmb1.contract_condition_car_model_id
		AND cmb.discount_from = cmb1.m;


INSERT INTO dsy_news(
	news_id,
    mandant_id,
    title,
    description,
    active,
    valid_since,
    valid_until,
    create_date,
    create_user_id,
    change_date,
    change_user_id
)
VALUES (
	1001,
	2,
	'NEWS #1',
	'DESCRIPTION!',
	1,
	'2014-04-01 00:00:00.000',
	'2016-12-31 23:59:59.999',
	CURRENT_TIMESTAMP,
	NULL,
	CURRENT_TIMESTAMP,
	NULL
);

INSERT INTO dsy_news(
	news_id,
    mandant_id,
    title,
    description,
    active,
    valid_since,
    valid_until,
    create_date,
    create_user_id,
    change_date,
    change_user_id
)
VALUES (
	1002,
	2,
	'NEWS #2',
	'DESCRIPTION!',
	0,
	'2014-04-01 00:00:00.000',
	'2016-12-31 23:59:59.999',
	CURRENT_TIMESTAMP,
	NULL,
	CURRENT_TIMESTAMP,
	NULL
);

INSERT INTO dco_contact(
	contact_id,
    dealer_id,
    customer_id,
    contact_state,
    contact_type,
    contact_start_date,
    contact_end_date,
    contact_created_by,
    contact_created_at,
    create_date,
    create_user_id,
    change_date,
    change_user_id,
    contact_category_id,
    is_confidential,
    responsible_user_id
)
VALUES (
	1001,
	NULL,
	1001,
	'C',
	'R',
	'2013-08-31 10:30:00.000',
	'2013-08-31 12:30:00.000',
	2,
	'2013-09-01 09:30:00.000',
	CURRENT_TIMESTAMP,
	NULL,
	CURRENT_TIMESTAMP,
	NULL,
	105,
	0,
	2
);

INSERT INTO dco_contact(
	contact_id,
    dealer_id,
    customer_id,
    contact_state,
    contact_type,
    contact_start_date,
    contact_end_date,
    contact_created_by,
    contact_created_at,
    create_date,
    create_user_id,
    change_date,
    change_user_id,
    contact_category_id,
    is_confidential,
    responsible_user_id
)
VALUES (
	1002,
	1,
	NULL,
	'C',
	'R',
	'2013-09-10 12:30:00.000',
	'2013-09-10 14:00:00.000',
	2,
	'2013-09-01 09:30:00.000',
	CURRENT_TIMESTAMP,
	NULL,
	CURRENT_TIMESTAMP,
	NULL,
	191,
	0,
	2
);

COMMIT;