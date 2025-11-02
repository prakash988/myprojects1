BEGIN TRANSACTION;

INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_code,
	car_model_name,
	create_date,
	create_user_id,
	change_date,
	change_user_id
)
VALUES(
	1036,
	2,
	NULL,
	'C4 Neu',
	CURRENT_TIMESTAMP,
	NULL,
	CURRENT_TIMESTAMP,
	NULL
);

INSERT INTO lca_car_model(
	car_model_id,
	mandant_id,
	car_model_code,
	car_model_name,
	create_date,
	create_user_id,
	change_date,
	change_user_id
)
VALUES(
	1037,
	2,
	NULL,
	'DS5 Hybrid',
	CURRENT_TIMESTAMP,
	NULL,
	CURRENT_TIMESTAMP,
	NULL
);

UPDATE lca_car_model SET car_model_name = 'C5/C5 Cross Tourer'
WHERE car_model_name = 'C5';

UPDATE lca_car_model SET car_model_name = 'JUMPY KaWa'
WHERE car_model_name = 'Jumpy Kawa';

UPDATE lca_car_model SET car_model_name = 'JUMPER Kombi'
WHERE car_model_name = 'Jumper Kombi';

UPDATE lca_car_model SET car_model_name = 'JUMPER NEU Kombi'
WHERE car_model_name = 'JUMPER NEU Multispace';

COMMIT;