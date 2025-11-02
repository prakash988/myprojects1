/*
  Inserts library data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- Contact categories --------------------------------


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
  1,
  'A1',
  'Akquise',
  1,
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
  2,
  'B1',
  'Beratung',
  1,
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
  3,
  'B2',
  'Betreuung',
  1,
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
  4,
  'F1',
  'Fahrzeugübergabe',
  1,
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
  5,
  'K1',
  'Kaufvertrag',
  1,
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
  6,
  'N1',
  'Nachfassen',
  1,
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
  7,
  'P1',
  'Probefahrt',
  1,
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
  8,
  'S1',
  'Service',
  1,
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
  9,
  'T1',
  'Terminvereinbarung',
  1,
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
  10,
  'W1',
  'Wiedervorlage',
  1,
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
  11,
  'C1',
  'Coaching',
  1,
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
  12,
  'K2',
  'Kundenbesuch',
  1,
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
  91,
  'S',
  'Sonstiges',
  1,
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
  101,
  'A1',
  'Akquise',
  2,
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
  102,
  'B1',
  'Beratung',
  2,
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
  103,
  'B2',
  'Betreuung',
  2,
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
  104,
  'F1',
  'Fahrzeugübergabe',
  2,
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
  105,
  'K1',
  'Kaufvertrag',
  2,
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
  106,
  'N1',
  'Nachfassen',
  2,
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
  107,
  'P1',
  'Probefahrt',
  2,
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
  108,
  'S1',
  'Service',
  2,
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
  109,
  'T1',
  'Terminvereinbarung',
  2,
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
  110,
  'W1',
  'Wiedervorlage',
  2,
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
  111,
  'C1',
  'Coaching',
  2,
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
  112,
  'K2',
  'Kundenbesuch',
  2,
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
  191,
  'S',
  'Sonstiges',
  2,
  1,
  1,
  CURRENT_TIMESTAMP,
  CURRENT_TIMESTAMP
);



commit;

