/*
  Inserts the Profleets external system records

  (c) 2018 Baader Computer, Roman Kunovsky

*/


BEGIN TRANSACTION;

INSERT INTO lsy_external_system(
	external_system_id,
	mandant_id,
	external_system_code,
	external_system_name,
	create_date,
	change_date
)
VALUES (
	8,
	1,
	'PFAP',
	'PROFLEETS (PEUGEOT)',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

INSERT INTO lsy_external_system(
	external_system_id,
	mandant_id,
	external_system_code,
	external_system_name,
	create_date,
	change_date
)
VALUES (
	108,
	2,
	'PFAC',
	'PROFLEETS (CITROEN)',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

COMMIT;