/*
  Deletes the Quarz Job settings

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

delete from qrz_paused_trigger_grps;

delete from qrz_blob_triggers;
delete from qrz_cron_triggers;
delete from qrz_fired_triggers;
delete from qrz_simple_triggers;
delete from qrz_simprop_triggers;
delete from qrz_triggers;

delete from qrz_calendars;

delete from qrz_locks;

delete from qrz_scheduler_state;

delete from qrz_job_details;

commit;



