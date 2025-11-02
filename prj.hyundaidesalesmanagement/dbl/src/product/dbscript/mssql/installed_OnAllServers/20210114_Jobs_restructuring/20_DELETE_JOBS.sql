begin tran

delete from QRTZ_TRIGGERS where JOB_NAME in ('lwPlanerAktuellesErgebnisBerechnungJob', 'vfwPlanerAktuellesErgebnisBerechnungJob', 'sourceDataImportJob');

delete from QRTZ_JOB_DETAILS where JOB_NAME in ('lwPlanerAktuellesErgebnisBerechnungJob', 'vfwPlanerAktuellesErgebnisBerechnungJob', 'sourceDataImportJob');

delete from QRTZ_CRON_TRIGGERS where TRIGGER_NAME like 'lwPlanerAktuellesErgebnisBerechnungJob%' or TRIGGER_NAME like 'vfwPlanerAktuellesErgebnisBerechnungJob%' or TRIGGER_NAME like 'sourceDataImportJobTrigger%';

-- commit