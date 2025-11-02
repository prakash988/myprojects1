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
	4,
	1,
	'ARCAP',
	'ARCAD (PEUGEOT)',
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
	104,
	2,
	'ARCAC',
	'ARCAD (CITROEN)',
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
	5,
	1,
	'SSOAP',
	'PSAFS SSO (PEUGEOT)',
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
	105,
	2,
	'SSOAC',
	'PSAFS SSO (CITROEN)',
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
	6,
	1,
	'DIAAP',
	'DIALOG (PEUGEOT)',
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
	106,
	2,
	'DIAAC',
	'DIALOG (CITROEN)',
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
	7,
	1,
	'ESSAP',
	'ESSOR (PEUGEOT)',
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
	107,
	2,
	'ESSAC',
	'ESSOR (CITROEN)',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

COMMIT;