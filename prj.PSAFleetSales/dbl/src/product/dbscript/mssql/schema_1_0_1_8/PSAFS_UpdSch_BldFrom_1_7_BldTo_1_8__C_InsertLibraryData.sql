/*
  Inserts library data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- Customer classification --------------------------------

insert into lcu_customer_classification (
  customer_classification_id,
  customer_classification_code,
  customer_classification_name,
  mandant_id,
  customer_care_type
)
values (
  1,
  'A',
  'A',
  1,
  'K'
);

insert into lcu_customer_classification (
  customer_classification_id,
  customer_classification_code,
  customer_classification_name,
  mandant_id,
  customer_care_type
)
values (
  2,
  'B',
  'B',
  1,
  'K'
);

insert into lcu_customer_classification (
  customer_classification_id,
  customer_classification_code,
  customer_classification_name,
  mandant_id,
  customer_care_type
)
values (
  3,
  'C',
  'C',
  1,
  'K'
);

insert into lcu_customer_classification (
  customer_classification_id,
  customer_classification_code,
  customer_classification_name,
  mandant_id,
  customer_care_type
)
values (
  4,
  'D',
  'D',
  1,
  'K'
);


commit;

