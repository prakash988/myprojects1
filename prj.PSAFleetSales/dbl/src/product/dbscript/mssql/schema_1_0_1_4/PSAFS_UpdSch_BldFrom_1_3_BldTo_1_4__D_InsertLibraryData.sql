/*
  Inserts library data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- Task categories --------------------------------

insert into lta_task_category (
  task_category_id,
  task_category_name,
  mandant_id
)
values (
  1,
  'CI-Überprüfung innen',
  1
);

insert into lta_task_category (
  task_category_id,
  task_category_name,
  mandant_id
)
values (
  2,
  'CI-Überprüfung außen',
  1
);

insert into lta_task_category (
  task_category_id,
  task_category_name,
  mandant_id
)
values (
  3,
  'Fahrzeugpräsentation',
  1
);

insert into lta_task_category (
  task_category_id,
  task_category_name,
  mandant_id
)
values (
  4,
  'Marketingplan',
  1
);

insert into lta_task_category (
  task_category_id,
  task_category_name,
  mandant_id
)
values (
  5,
  'Verkäuferqualifizierung',
  1
);

insert into lta_task_category (
  task_category_id,
  task_category_name,
  mandant_id
)
values (
  6,
  'Lagerbestand',
  1
);

insert into lta_task_category (
  task_category_id,
  task_category_name,
  mandant_id
)
values (
  7,
  'VFW-Bestand',
  1
);

insert into lta_task_category (
  task_category_id,
  task_category_name,
  mandant_id
)
values (
  8,
  'Retail-Performance',
  1
);


insert into lta_task_category (
  task_category_id,
  task_category_name,
  mandant_id
)
values (
  101,
  'CI-Überprüfung innen',
  2
);

insert into lta_task_category (
  task_category_id,
  task_category_name,
  mandant_id
)
values (
  102,
  'CI-Überprüfung außen',
  2
);

insert into lta_task_category (
  task_category_id,
  task_category_name,
  mandant_id
)
values (
  103,
  'Fahrzeugpräsentation',
  2
);

insert into lta_task_category (
  task_category_id,
  task_category_name,
  mandant_id
)
values (
  104,
  'Marketingplan',
  2
);

insert into lta_task_category (
  task_category_id,
  task_category_name,
  mandant_id
)
values (
  105,
  'Verkäuferqualifizierung',
  2
);

insert into lta_task_category (
  task_category_id,
  task_category_name,
  mandant_id
)
values (
  106,
  'Lagerbestand',
  2
);

insert into lta_task_category (
  task_category_id,
  task_category_name,
  mandant_id
)
values (
  107,
  'VFW-Bestand',
  2
);

insert into lta_task_category (
  task_category_id,
  task_category_name,
  mandant_id
)
values (
  108,
  'Retail-Performance',
  2
);



commit;

