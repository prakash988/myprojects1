BEGIN TRANSACTION;

UPDATE lsy_job
SET job_name = 'Vertriebsleiter/in'
WHERE job_id = 1;

UPDATE lsy_job
SET job_name = 'Verkaufsleiter/in'
WHERE job_id = 2;

UPDATE lsy_job
SET job_name = 'Disponent/in'
WHERE job_id = 3;

UPDATE lsy_job
SET job_name = 'Geschäftsführer/in'
WHERE job_id = 4;

UPDATE lsy_job
SET job_name = 'Verkäufer/in'
WHERE job_id = 5;

COMMIT;