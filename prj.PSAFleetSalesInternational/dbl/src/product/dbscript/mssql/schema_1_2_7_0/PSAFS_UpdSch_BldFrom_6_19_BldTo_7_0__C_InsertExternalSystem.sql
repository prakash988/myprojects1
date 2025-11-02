/*
  Inserts new external system records for PSA Bank

  (c) 2019 Baader Computer, Roman Kunovsky

*/

begin transaction
go


INSERT INTO lsy_external_system(
	external_system_id,
	mandant_id,
	external_system_code,
	external_system_name,
	create_date,
	change_date
)
VALUES (
	10,
	1,
	'PBAP',
	'PSA BANK (PEUGEOT)',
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
	110,
	2,
	'PBAC',
	'PSA BANK (CITROEN)',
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
	210,
	3,
	'PBAD',
	'PSA BANK (DS)',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

commit
go


