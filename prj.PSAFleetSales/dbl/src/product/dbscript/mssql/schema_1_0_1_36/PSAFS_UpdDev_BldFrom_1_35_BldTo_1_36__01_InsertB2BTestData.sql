BEGIN TRANSACTION;

INSERT INTO dsy_user_role (
	user_role_id,
	user_id,
	user_role_def_id,
	mandant_id,
	create_date,
	create_user_id,
	change_date,
	change_user_id
)
VALUES (
	111,
	11,
	5,
	1,
	CURRENT_TIMESTAMP,
	NULL,
	CURRENT_TIMESTAMP,
	NULL
);

INSERT INTO dsy_user_sales_area (
	user_sales_area_id,
	user_id,
	sales_area_id,
	mandant_id,
	create_date,
	create_user_id,
	change_date,
	change_user_id,
	responsibility_type
)
VALUES (
	104,
	11,
	103,
	1,
	CURRENT_TIMESTAMP,
	NULL,
	CURRENT_TIMESTAMP,
	NULL,
	'B'
);

COMMIT;