/*
  Updates the job configuration

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

delete from qrz_cron_triggers using qrz_triggers
where qrz_cron_triggers.trigger_name = qrz_triggers.trigger_name and qrz_triggers.job_name = 'profleetsExportJob';

delete from qrz_triggers
where job_name = 'profleetsExportJob';

delete from qrz_job_details
where job_name = 'profleetsExportJob';

commit;