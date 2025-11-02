/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lcu_customer_business_type_conversion (
  customer_business_type_conversion_id,
  source_customer_business_type_id,
  source_customer_care_type,	
  target_customer_business_type_id,
  target_customer_care_type	
)
values (
  101,
  301,
  'D',
  201,
  'K'	
);

insert into lcu_customer_business_type_conversion (
  customer_business_type_conversion_id,
  source_customer_business_type_id,
  source_customer_care_type,	
  target_customer_business_type_id,
  target_customer_care_type	
)
values (
  102,
  302,
  'D',
  202,
  'K'	
);

insert into lcu_customer_business_type_conversion (
  customer_business_type_conversion_id,
  source_customer_business_type_id,
  source_customer_care_type,	
  target_customer_business_type_id,
  target_customer_care_type	
)
values (
  103,
  303,
  'D',
  203,
  'K'	
);

insert into lcu_customer_business_type_conversion (
  customer_business_type_conversion_id,
  source_customer_business_type_id,
  source_customer_care_type,	
  target_customer_business_type_id,
  target_customer_care_type	
)
values (
  104,
  304,
  'D',
  204,
  'K'	
);

insert into lcu_customer_business_type_conversion (
  customer_business_type_conversion_id,
  source_customer_business_type_id,
  source_customer_care_type,	
  target_customer_business_type_id,
  target_customer_care_type	
)
values (
  105,
  305,
  'D',
  201,
  'K'	
);

insert into lcu_customer_business_type_conversion (
  customer_business_type_conversion_id,
  source_customer_business_type_id,
  source_customer_care_type,	
  target_customer_business_type_id,
  target_customer_care_type	
)
values (
  106,
  306,
  'D',
  201,
  'K'	
);

insert into lcu_customer_business_type_conversion (
  customer_business_type_conversion_id,
  source_customer_business_type_id,
  source_customer_care_type,	
  target_customer_business_type_id,
  target_customer_care_type	
)
values (
  201,
  201,
  'K',
  301,
  'D'	
);

insert into lcu_customer_business_type_conversion (
  customer_business_type_conversion_id,
  source_customer_business_type_id,
  source_customer_care_type,	
  target_customer_business_type_id,
  target_customer_care_type	
)
values (
  202,
  202,
  'K',
  302,
  'D'	
);

insert into lcu_customer_business_type_conversion (
  customer_business_type_conversion_id,
  source_customer_business_type_id,
  source_customer_care_type,	
  target_customer_business_type_id,
  target_customer_care_type	
)
values (
  203,
  203,
  'K',
  303,
  'D'	
);

insert into lcu_customer_business_type_conversion (
  customer_business_type_conversion_id,
  source_customer_business_type_id,
  source_customer_care_type,	
  target_customer_business_type_id,
  target_customer_care_type	
)
values (
  204,
  204,
  'K',
  304,
  'D'	
);

insert into lcu_customer_business_type_conversion (
  customer_business_type_conversion_id,
  source_customer_business_type_id,
  source_customer_care_type,	
  target_customer_business_type_id,
  target_customer_care_type	
)
values (
  205,
  205,
  'K',
  304,
  'D'	
);

commit;


