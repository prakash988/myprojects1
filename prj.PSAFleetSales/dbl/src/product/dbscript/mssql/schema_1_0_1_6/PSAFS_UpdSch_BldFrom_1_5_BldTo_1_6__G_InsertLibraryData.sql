/*
  Inserts library data

  (c) 2013 Baader Computer, Roman Kunovsky
*/

begin transaction;

-- Customer origin groups --------------------------------

insert into lcu_customer_origin_group (
  customer_origin_group_id,
  customer_origin_group_code,
  customer_origin_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  1,
  '1',
  'Zentral importiert',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin_group (
  customer_origin_group_id,
  customer_origin_group_code,
  customer_origin_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  2,
  '2',
  'Zentral erfasst',
  1,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin_group (
  customer_origin_group_id,
  customer_origin_group_code,
  customer_origin_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  3,
  '3',
  'Lokal erfasst',
  1,
  current_timestamp,
  current_timestamp
);


insert into lcu_customer_origin_group (
  customer_origin_group_id,
  customer_origin_group_code,
  customer_origin_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  101,
  '1',
  'Zentral importiert',
  2,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin_group (
  customer_origin_group_id,
  customer_origin_group_code,
  customer_origin_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  102,
  '2',
  'Zentral erfasst',
  2,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin_group (
  customer_origin_group_id,
  customer_origin_group_code,
  customer_origin_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  103,
  '3',
  'Lokal erfasst',
  2,
  current_timestamp,
  current_timestamp
);


-- Customer origins --------------------------------

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  101,
  1,
  '39',
  'Lieferantenaktion 2013',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  10101,
  101,
  '39',
  'Lieferantenaktion 2013',
  current_timestamp,
  current_timestamp
);


insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  201,
  2,
  '33',
  'Abteilung BKO',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  202,
  2,
  '36',
  'CC-Nachfassaktion',
  current_timestamp,
  current_timestamp
);


insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  10201,
  102,
  '33',
  'Abteilung BKO',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  10202,
  102,
  '36',
  'CC-Nachfassaktion',
  current_timestamp,
  current_timestamp
);


insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  301,
  3,
  '2',
  'Bestehende Kunden',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  302,
  3,
  '3',
  'Kontakaufnahme durch Kunde',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  303,
  3,
  '4',
  'Kaltakquise per Außendienstbesuch',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  304,
  3,
  '5',
  'Kaltakquise per Telefon',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  305,
  3,
  '6',
  'Kaltakquise per Direct Mail',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  306,
  3,
  '7',
  'Messekontakt/Veranstaltung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  307,
  3,
  '8',
  'Persönlicher Kontakt',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  308,
  3,
  '9',
  'Kontaktvermittlung durch Mitarbeiter',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  309,
  3,
  '10',
  'Vermittlung durch Kunden',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  310,
  3,
  '11',
  'Sonstiges',
  current_timestamp,
  current_timestamp
);





insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  10301,
  103,
  '2',
  'Bestehende Kunden',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  10302,
  103,
  '3',
  'Kontakaufnahme durch Kunde',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  10303,
  103,
  '4',
  'Kaltakquise per Außendienstbesuch',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  10304,
  103,
  '5',
  'Kaltakquise per Telefon',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  10305,
  103,
  '6',
  'Kaltakquise per Direct Mail',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  10306,
  103,
  '7',
  'Messekontakt/Veranstaltung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  10307,
  103,
  '8',
  'Persönlicher Kontakt',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  10308,
  103,
  '9',
  'Kontaktvermittlung durch Mitarbeiter',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  10309,
  103,
  '10',
  'Vermittlung durch Kunden',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_origin (
  customer_origin_id,
  customer_origin_group_id,
  customer_origin_code,
  customer_origin_name,
  create_date,
  change_date
)
values (
  10310,
  103,
  '11',
  'Sonstiges',
  current_timestamp,
  current_timestamp
);


commit;

