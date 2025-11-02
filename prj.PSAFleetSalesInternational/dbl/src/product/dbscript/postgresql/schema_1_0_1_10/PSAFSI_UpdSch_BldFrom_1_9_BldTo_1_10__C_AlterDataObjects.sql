/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

*/

ALTER TABLE qrz_fired_triggers ALTER COLUMN is_nonconcurrent TYPE Boolean USING is_nonconcurrent::boolean;
ALTER TABLE qrz_fired_triggers ALTER COLUMN requests_recovery TYPE Boolean USING requests_recovery::boolean;

ALTER TABLE qrz_simprop_triggers ALTER COLUMN bool_prop_1 TYPE Boolean USING bool_prop_1::boolean;
ALTER TABLE qrz_simprop_triggers ALTER COLUMN bool_prop_2 TYPE Boolean USING bool_prop_2::boolean;

ALTER TABLE qrz_job_details ALTER COLUMN is_durable TYPE Boolean USING is_durable::boolean;
ALTER TABLE qrz_job_details ALTER COLUMN is_nonconcurrent TYPE Boolean USING is_nonconcurrent::boolean;
ALTER TABLE qrz_job_details ALTER COLUMN is_update_data TYPE Boolean USING is_update_data::boolean;
ALTER TABLE qrz_job_details ALTER COLUMN requests_recovery TYPE Boolean USING requests_recovery::boolean;


