/*
  Inserts new external system records for AO

  (c) 2018 Baader Computer, Roman Kunovsky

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
	9,
	1,
	'AOAP',
	'AO (PEUGEOT)',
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
	109,
	2,
	'AOAC',
	'AO (CITROEN)',
	CURRENT_TIMESTAMP,
	CURRENT_TIMESTAMP
);

commit
go


