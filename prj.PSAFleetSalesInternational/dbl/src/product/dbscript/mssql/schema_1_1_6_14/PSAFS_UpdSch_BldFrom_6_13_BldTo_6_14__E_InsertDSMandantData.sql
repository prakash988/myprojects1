/*
  Inserts "DS" mandant data

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

insert into dco_contact_category (
  contact_category_id,
  contact_category_code,
  contact_category_name,
  mandant_id,
  is_dealer_category,
  is_customer_category,
  create_date,
  change_date
)
values (
  201,
  'A1',
  'Akquise',
  3,
  0,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dco_contact_category (
  contact_category_id,
  contact_category_code,
  contact_category_name,
  mandant_id,
  is_dealer_category,
  is_customer_category,
  create_date,
  change_date
)
values (
  202,
  'B1',
  'Beratung',
  3,
  0,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dco_contact_category (
  contact_category_id,
  contact_category_code,
  contact_category_name,
  mandant_id,
  is_dealer_category,
  is_customer_category,
  create_date,
  change_date
)
values (
  203,
  'B2',
  'Betreuung',
  3,
  1,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dco_contact_category (
  contact_category_id,
  contact_category_code,
  contact_category_name,
  mandant_id,
  is_dealer_category,
  is_customer_category,
  create_date,
  change_date
)
values (
  204,
  'F1',
  'Fahrzeugübergabe',
  3,
  0,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dco_contact_category (
  contact_category_id,
  contact_category_code,
  contact_category_name,
  mandant_id,
  is_dealer_category,
  is_customer_category,
  create_date,
  change_date
)
values (
  205,
  'K1',
  'Kaufvertrag',
  3,
  0,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dco_contact_category (
  contact_category_id,
  contact_category_code,
  contact_category_name,
  mandant_id,
  is_dealer_category,
  is_customer_category,
  create_date,
  change_date
)
values (
  206,
  'N1',
  'Nachfassen',
  3,
  0,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dco_contact_category (
  contact_category_id,
  contact_category_code,
  contact_category_name,
  mandant_id,
  is_dealer_category,
  is_customer_category,
  create_date,
  change_date
)
values (
  207,
  'P1',
  'Probefahrt',
  3,
  0,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dco_contact_category (
  contact_category_id,
  contact_category_code,
  contact_category_name,
  mandant_id,
  is_dealer_category,
  is_customer_category,
  create_date,
  change_date
)
values (
  208,
  'S1',
  'Service',
  3,
  0,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dco_contact_category (
  contact_category_id,
  contact_category_code,
  contact_category_name,
  mandant_id,
  is_dealer_category,
  is_customer_category,
  create_date,
  change_date
)
values (
  209,
  'T1',
  'Terminvereinbarung',
  3,
  0,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dco_contact_category (
  contact_category_id,
  contact_category_code,
  contact_category_name,
  mandant_id,
  is_dealer_category,
  is_customer_category,
  create_date,
  change_date
)
values (
  210,
  'W1',
  'Wiedervorlage',
  3,
  0,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dco_contact_category (
  contact_category_id,
  contact_category_code,
  contact_category_name,
  mandant_id,
  is_dealer_category,
  is_customer_category,
  create_date,
  change_date
)
values (
  211,
  'C1',
  'Coaching',
  3,
  1,
  0,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);

insert into dco_contact_category (
  contact_category_id,
  contact_category_code,
  contact_category_name,
  mandant_id,
  is_dealer_category,
  is_customer_category,
  create_date,
  change_date
)
values (
  212,
  'K2',
  'Kundenbesuch',
  3,
  1,
  0,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);


insert into dco_contact_category (
  contact_category_id,
  contact_category_code,
  contact_category_name,
  mandant_id,
  is_customer_category,
  is_dealer_category,
  create_date,
  change_date
)
values (
  213,
  'V1',
  'Veranstaltung',
  3,
  1,
  0,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
)
go

insert into dco_contact_category (
  contact_category_id,
  contact_category_code,
  contact_category_name,
  mandant_id,
  is_dealer_category,
  is_customer_category,
  create_date,
  change_date
)
values (
  291,
  'S',
  'Sonstiges',
  3,
  1,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);  

commit
go
