/*
  Inserts the payment terms default data

  (c) 2023 Baader Computer, Roman Kunovsky

*/


begin transaction;

insert into lsy_payment_term_lead_time_type (
  payment_term_lead_time_type_id,
  payment_term_lead_time_type_code,
  payment_term_lead_time_type_name,
  active,
  is_default,
  created_by,
  created_at,	
  changed_by,
  changed_at
)
values (
  1,
  'CSH',
  'Cash payment',
  true,
  true,
  500,
  '2023-03-21 00:00:00.000',	
  500,
  '2023-03-21 00:00:00.000'	
);

commit;