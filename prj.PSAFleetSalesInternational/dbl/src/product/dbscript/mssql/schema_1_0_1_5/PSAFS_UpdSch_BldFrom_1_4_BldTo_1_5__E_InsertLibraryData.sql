/*
  Inserts library data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- Customer interest groups --------------------------------

insert into lcu_customer_interest_group (
  customer_interest_group_id,
  customer_interest_group_code,
  customer_interest_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  1,
  'D1',
  'DÉPECHE',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest_group (
  customer_interest_group_id,
  customer_interest_group_code,
  customer_interest_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  2,
  'M1',
  'MESSEN',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest_group (
  customer_interest_group_id,
  customer_interest_group_code,
  customer_interest_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  3,
  'V1',
  'VERANSTALTUNGEN',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);


insert into lcu_customer_interest_group (
  customer_interest_group_id,
  customer_interest_group_code,
  customer_interest_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  101,
  'D1',
  'DÉPECHE',
  2,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest_group (
  customer_interest_group_id,
  customer_interest_group_code,
  customer_interest_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  102,
  'M1',
  'MESSEN',
  2,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest_group (
  customer_interest_group_id,
  customer_interest_group_code,
  customer_interest_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  103,
  'V1',
  'VERANSTALTUNGEN',
  2,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

-- Customer interests --------------------------------

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_code,
  customer_interest_name,
  customer_interest_group_id,
  create_date,
  change_date
)
values (
  11,
  'PRINT',
  'Print',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_code,
  customer_interest_name,
  customer_interest_group_id,
  create_date,
  change_date
)
values (
  12,
  'NEWSLETTER',
  'Newsletter',
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_code,
  customer_interest_name,
  customer_interest_group_id,
  create_date,
  change_date
)
values (
  21,
  'PKW',
  'PKW-IAA',
  2,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_code,
  customer_interest_name,
  customer_interest_group_id,
  create_date,
  change_date
)
values (
  22,
  'NFZ',
  'NFZ-IAA',
  2,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_code,
  customer_interest_name,
  customer_interest_group_id,
  create_date,
  change_date
)
values (
  31,
  'NATIONAL',
  'national',
  3,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_code,
  customer_interest_name,
  customer_interest_group_id,
  create_date,
  change_date
)
values (
  32,
  'INTERNATIONAL',
  'international',
  3,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);


insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_code,
  customer_interest_name,
  customer_interest_group_id,
  create_date,
  change_date
)
values (
  1011,
  'PRINT',
  'Print',
  101,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_code,
  customer_interest_name,
  customer_interest_group_id,
  create_date,
  change_date
)
values (
  1012,
  'NEWSLETTER',
  'Newsletter',
  101,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_code,
  customer_interest_name,
  customer_interest_group_id,
  create_date,
  change_date
)
values (
  1021,
  'PKW',
  'PKW-IAA',
  102,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_code,
  customer_interest_name,
  customer_interest_group_id,
  create_date,
  change_date
)
values (
  1022,
  'NFZ',
  'NFZ-IAA',
  102,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_code,
  customer_interest_name,
  customer_interest_group_id,
  create_date,
  change_date
)
values (
  1031,
  'NATIONAL',
  'national',
  103,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into lcu_customer_interest (
  customer_interest_id,
  customer_interest_code,
  customer_interest_name,
  customer_interest_group_id,
  create_date,
  change_date
)
values (
  1032,
  'INTERNATIONAL',
  'international',
  103,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);



commit;

