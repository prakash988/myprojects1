/*
  Deletes the invalid job trigger

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

delete from qrz_cron_triggers
where trigger_name in (
  select trigger_name 
  from qrz_triggers
  where job_name = 'financialApprovalAuthorizationUpdateJob'
);

delete from qrz_triggers
where job_name = 'financialApprovalAuthorizationUpdateJob';

delete from qrz_job_details
where job_name = 'financialApprovalAuthorizationUpdateJob';

commit;

