/*
  Inserts library data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- Jobs --------------------------------

insert into lsy_job (
  job_id,
  job_code,
  job_name,
  is_dealer_job
)
values (
  1,
  'MARKETING_MANAGER',
  'Vertriebsleiter',
  1
);

insert into lsy_job (
  job_id,
  job_code,
  job_name,
  is_dealer_job
)
values (
  2,
  'SALES_MANAGER',
  'Verkaufsleiter',
  1
);

insert into lsy_job (
  job_id,
  job_code,
  job_name,
  is_dealer_job
)
values (
  3,
  'MANAGING_CLERK',
  'Disponent',
  1
);

insert into lsy_job (
  job_id,
  job_code,
  job_name,
  is_dealer_job
)
values (
  4,
  'MANAGING_DIRECTOR',
  'Geschäftsführer',
  1
);

insert into lsy_job (
  job_id,
  job_code,
  job_name,
  is_dealer_job
)
values (
  5,
  'SALESMAN',
  'Verkäufer',
  1
);

insert into lsy_job (
  job_id,
  job_code,
  job_name,
  is_dealer_job
)
values (
  6,
  'OTHER',
  'Sonstiges',
  1
);


commit;

