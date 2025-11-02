/**
 * Inserts the job user
 
 * (c) 2020 Baader Computer, Simon Kohout
 */
 
delete QRZ_BLOB_TRIGGERS;
delete QRZ_CRON_TRIGGERS;
delete qrz_fired_triggers;
delete qrz_locks;
delete qrz_simple_triggers;
delete qrz_simprop_triggers;
delete qrz_paused_trigger_grps;
delete qrz_triggers;
delete qrz_job_details;
delete qrz_scheduler_state;
delete qrz_calendars;
 
 insert into DSY_USER (
   USER_ID,
   PORTAL_USER_ID,
   LOGIN_NAME,
   FIRST_NAME,
   LAST_NAME
 )
 values (
   500,
   -1,
   'JOB',
   'System',
   'Job'
 );
 
 insert into DSY_USER_ROLE (
   USER_ROLE_ID,
   USER_ID,
   USER_ROLE_DEF_ID
 )
 values (
   5001,
   500,
   1
 );
 
commit;

