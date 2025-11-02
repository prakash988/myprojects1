/*
  Inserts library data

  (c) 2013 Baader Computer, Jan Milota
*/

begin transaction;

-- Customer branch groups --------------------------------

-- PEUGEOT --
insert into lcu_customer_branch_group (
  customer_branch_group_id,
  customer_branch_group_code,
  customer_branch_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  1,
  '1',
  'PEUGEOT TEMPORARY AGGREGATOR GROUP',
  1,
  current_timestamp,
  current_timestamp
);

-- CITROEN --
insert into lcu_customer_branch_group (
  customer_branch_group_id,
  customer_branch_group_code,
  customer_branch_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  101,
  '101',
  'Autovermietung',
  2,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch_group (
  customer_branch_group_id,
  customer_branch_group_code,
  customer_branch_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  102,
  '102',
  'Handwerk',
  2,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch_group (
  customer_branch_group_id,
  customer_branch_group_code,
  customer_branch_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  103,
  '103',
  'Dienstleister',
  2,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch_group (
  customer_branch_group_id,
  customer_branch_group_code,
  customer_branch_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  104,
  '104',
  'Behörden',
  2,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch_group (
  customer_branch_group_id,
  customer_branch_group_code,
  customer_branch_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  105,
  '105',
  'Industrie',
  2,
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch_group (
  customer_branch_group_id,
  customer_branch_group_code,
  customer_branch_group_name,
  mandant_id,
  create_date,
  change_date
)
values (
  106,
  '106',
  'Sonstiges',
  2,
  current_timestamp,
  current_timestamp
);            


-- Customer branchs --------------------------------

-- CITROEN --
insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1,
  1,
  '1',
  'Maschinenbau/Anlagenbau/Maschinen',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  2,
  1,
  '2',
  'Land- und Forstwirtschaft',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  3,
  1,
  '3',
  'Versandhandel',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  4,
  1,
  '4',
  'Gastronomie/Hotelgewerbe/Großküchen/Catering',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  5,
  1,
  '5',
  'Reinigung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  6,
  1,
  '6',
  'Blumen/Gärtnerei/Landschaftsbau',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  7,
  1,
  '7',
  'Hoch-/Tiefbau',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  8,
  1,
  '8',
  'Innenausbau/Innenausstattung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  9,
  1,
  '9',
  'Kurierdienst/ Spedition/Transport/Verkehr',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  10,
  1,
  '10',
  'Fahrschule',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  11,
  1,
  '11',
  'Vermietung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  12,
  1,
  '12',
  'Personenbeförderung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  13,
  1,
  '13',
  'Handwerk',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  14,
  1,
  '14',
  'Ingenieur/Architekt',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  15,
  1,
  '15',
  'Werbeartikel/Marketingagentur',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  16,
  1,
  '16',
  'Entsorgung/Recycling/Umwelttechnik',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  17,
  1,
  '17',
  'Industriebetrieb',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  18,
  1,
  '18',
  'Optik/Feinmechanik/Medizintechnik/Labortechnik',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  19,
  1,
  '19',
  'Rohbauarbeiten/Bau',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  20,
  1,
  '20',
  'Informationsdienste',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  21,
  1,
  '21',
  'Autoindustrie/Zulieferer',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  22,
  1,
  '22',
  'Sport/Freizeit/Kultur/Unterhaltung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  23,
  1,
  '23',
  'Bürobedarf/Büroeinrichtung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  24,
  1,
  '24',
  'CallCenter',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  25,
  1,
  '25',
  'IT/ Software/EDV',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  26,
  1,
  '26',
  'Dienstleistungen',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  27,
  1,
  '27',
  'Druckerei/ Papierwesen',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  28,
  1,
  '28',
  'Pflegedienste',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  29,
  1,
  '29',
  'Handel (Fach-,Einzel-,Groß-)',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  30,
  1,
  '30',
  'Gas- Wasser- Energie',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  31,
  1,
  '31',
  'Elektrotechnik/Elektronik',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  32,
  1,
  '32',
  'Telekommunikation',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  33,
  1,
  '33',
  'Bergbau/Erdenindustrie',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  34,
  1,
  '34',
  'Metallverarbeitendes/erzeugendes Gewerbe',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  35,
  1,
  '35',
  'Verlagswesen',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  36,
  1,
  '36',
  'Banken/Versicherung/Fidi',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  37,
  1,
  '37',
  'Lebensmittelbranche',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  38,
  1,
  '38',
  'Gesundheitswesen/Krankentransport',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  39,
  1,
  '39',
  'Glas-/Keramik/Steine-Industrie',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  40,
  1,
  '40',
  'Fertigung/Produktion/Montage',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  41,
  1,
  '41',
  'Brauerei/Brennerei',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  42,
  1,
  '42',
  'Holzindustrie/Holzverarbeitung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  43,
  1,
  '43',
  'Medien/Presse/Funk/Fernsehen',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  44,
  1,
  '44',
  'Bekleidung/Textil/Leder',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  45,
  1,
  '45',
  'Kinder-/Jugendbetreuung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  46,
  1,
  '46',
  'Lager/Logistik',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  47,
  1,
  '47',
  'Getränke',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  48,
  1,
  '48',
  'Öffentliche Institutionen',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  49,
  1,
  '49',
  'Verbände/Clubs/Organisationen',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  50,
  1,
  '50',
  'Schutzdienste/Detektei/Wach-/Sicherheitsdienste',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  51,
  1,
  '51',
  'Immobilien/Instandhaltung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  52,
  1,
  '52',
  'Touristik/Reisebüro',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  53,
  1,
  '53',
  'Kanalarbeiten',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  54,
  1,
  '54',
  'Schifffahrt/ Werft/Reederei',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  55,
  1,
  '55',
  'Fenster/Rolladen/Türen/Schlosserei',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  56,
  1,
  '56',
  'Consulting',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  57,
  1,
  '57',
  'Vertrieb',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  58,
  1,
  '58',
  'Sonstige',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  59,
  1,
  '59',
  'Wasserversorgung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  60,
  1,
  '60',
  'Heime/Pflegeheime',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  61,
  1,
  '61',
  'Kunststoff',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  62,
  1,
  '62',
  'Filtertechnik/-systeme',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  63,
  1,
  '63',
  'Schulen/Bildung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  64,
  1,
  '64',
  'Forschung/Entwicklung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  65,
  1,
  '65',
  'Beschlag- und Kunstschmieden',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  66,
  1,
  '66',
  'Kosmetik/Körperpflege/Pharma',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  67,
  1,
  '67',
  'Luftfahrt',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  68,
  1,
  '68',
  'Beförderungstechnik',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  69,
  1,
  '69',
  'Arzt',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  70,
  1,
  '70',
  'Möbel/Möbelindustrie',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  71,
  1,
  '71',
  'Tierbedarf',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  72,
  1,
  '72',
  'Fotografie',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  73,
  1,
  '73',
  'Kälte-/Klima-/Lüftungstechnik',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  74,
  1,
  '74',
  'Ämter/Behörden',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  75,
  1,
  '75',
  'Medien-/Veranstaltungsagentur',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  76,
  1,
  '76',
  'Kirche/Religiöse Vereinigungen',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  77,
  1,
  '77',
  'Nutzfahrzeuge',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  78,
  1,
  '78',
  'Mineralöl/Tankstellen',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  79,
  1,
  '79',
  'Spielwaren/Spielautomaten',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  80,
  1,
  '80',
  'Reifenhandel/-hersteller',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  81,
  1,
  '81',
  'Arbeitsschutz',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  82,
  1,
  '82',
  'Frisör',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  83,
  1,
  '83',
  'Feuerwehr/Feuerschutz',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  84,
  1,
  '84',
  'Bestattungsinstitute',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  85,
  1,
  '85',
  '',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  86,
  1,
  '86',
  'Abschleppdienste',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  87,
  1,
  '87',
  'Alarm- und Schließsysteme',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  88,
  1,
  '88',
  'Fuhrparkverwaltung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  89,
  1,
  '89',
  'Musik/Musikindustrie',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  90,
  1,
  '90',
  'Schmuck/Uhren',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  91,
  1,
  '91',
  'Motorrad/Zweiräder',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  92,
  1,
  '92',
  'Solaranlagen',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  93,
  1,
  '93',
  'Verpackungsindustrie',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  94,
  1,
  '94',
  'Schutzdienste/Detektei/Wach-/Sicherheitsdien',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  95,
  1,
  '95',
  'Optik/Feinmechanik/Medizintechnik/Labortechn',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  96,
  1,
  '96',
  'Banken/Versicherung/Fid',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  97,
  1,
  '97',
  'Bauhandwerk',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  98,
  1,
  '98',
  'Cateringbetriebe',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  99,
  1,
  '99',
  'Einzelhandel',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  100,
  1,
  '100',
  'Großhandel, Vertrieb, Ex-, Import',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  101,
  1,
  '101',
  'Maler',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  102,
  1,
  '102',
  'Dachdeckereien',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  103,
  1,
  '103',
  'Metzgereien und Schlachtereien',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  104,
  1,
  '104',
  'Werbeagenturen',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  105,
  1,
  '105',
  'Maurer',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  106,
  1,
  '106',
  'Kipperfahrzeug',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  107,
  1,
  '107',
  'Kühltransport',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  108,
  1,
  '108',
  'Transport',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  109,
  1,
  '109',
  'Werkstatt',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  110,
  1,
  '110',
  'Cooledition / Kühltransporter',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  111,
  1,
  '111',
  'Kippefahrzeug',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  112,
  1,
  '112',
  'Kühlfahrzeug',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  113,
  1,
  '113',
  'Datenverarbeitung und Datenbanken',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  114,
  1,
  '114',
  'Steuerberater, Steuerberatungsgesellschaften',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  115,
  1,
  '115',
  'Unternehmensberater und -gesellschaften',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  116,
  1,
  '116',
  'Wirtschaftsprüfung, Steuerberatung und Buchführung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  117,
  1,
  '117',
  'Erwachsenenbildung und sonstiger Unterricht',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  118,
  1,
  '118',
  'Unternehmens- und Public-Relations-Beratung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  119,
  1,
  '119',
  'GFK Hygieneausbau',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  120,
  1,
  '120',
  'montagewagen, allrad',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  121,
  1,
  '121',
  'Erdgas',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  122,
  1,
  '122',
  'Kühlung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  123,
  1,
  '123',
  'Transport, Personenbeförderung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  124,
  1,
  '124',
  'Transport|Werkstatt',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  125,
  1,
  '125',
  'Personenbeförderung|Transport',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  126,
  1,
  '126',
  'sonstige|Transport',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  127,
  1,
  '127',
  'Kipperfahrzeug|sonstige|Transport',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  128,
  1,
  '128',
  'GFK Hygieneausbau|Transport',
  current_timestamp,
  current_timestamp
);

-- CITROEN --
insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1001,
  101,
  '1001',
  'Autovermietung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1002,
  101,
  '1002',
  'lokale Autovermietung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1003,
  101,
  '1003',
  'nationale/internationale Autovermietung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1004,
  101,
  '1004',
  'Sonstiges',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1005,
  102,
  '1005',
  'Handwerk',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1006,
  102,
  '1006',
  'Bäcker und Konditor',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1007,
  102,
  '1007',
  'Baugewerbe',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1008,
  102,
  '1008',
  'Bekleidung und Leder u. Textilhandw, Reinigung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1009,
  102,
  '1009',
  'Dachdecker',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1010,
  102,
  '1010',
  'Druck -und Papiergewerbe',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1011,
  102,
  '1011',
  'Einzelhandels- u. Fillialunternehmen',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1012,
  102,
  '1012',
  'Eisen- u. Metallhandwerk',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1013,
  102,
  '1013',
  'Elektriker',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1014,
  102,
  '1014',
  'Floristen',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1015,
  102,
  '1015',
  'Holzverarbeitung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1016,
  102,
  '1016',
  'Gebäude- u. Reinigungsunternehmen',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1017,
  102,
  '1017',
  'Installateure',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1018,
  102,
  '1018',
  'Kundendienst, Services, Technischer Notfallservice',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1019,
  102,
  '1019',
  'Maler u. Lackierer',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1020,
  102,
  '1020',
  'Metzger, Fleischer',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1021,
  102,
  '1021',
  'Moebelhandwerk',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1022,
  102,
  '1022',
  'Nahrungs- u. Genussmittel, Getränke',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1023,
  102,
  '1023',
  'Garten/Landschaftsbau, Baumschulen',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1024,
  102,
  '1024',
  'Glas, Keramik, Steine u. Erde',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1025,
  102,
  '1025',
  'Raumausstatter',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1026,
  102,
  '1026',
  'Schlossereien',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1027,
  102,
  '1027',
  'Schornsteinfeger',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1028,
  102,
  '1028',
  'Sonstiges',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1029,
  103,
  '1029',
  'Dienstleister',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1030,
  103,
  '1030',
  'Fahrschule',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1031,
  103,
  '1031',
  'Grosshandel u. Vertrieb',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1032,
  103,
  '1032',
  'Horte, Heime und Tagesstätten',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1033,
  103,
  '1033',
  'Packer u. Kurierdienst',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1034,
  103,
  '1034',
  'Party-, Catering- und Frischdienste',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1035,
  103,
  '1035',
  'Sozialdienste, Altenpflege etc.',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1036,
  103,
  '1036',
  'Transport- u. Fuhrunternehmen',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1037,
  103,
  '1037',
  'Verlagwesen',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1038,
  103,
  '1038',
  'Sonstiges',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1039,
  104,
  '1039',
  'Behörden',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1040,
  104,
  '1040',
  'Kommunale Einrichtungen',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1041,
  104,
  '1041',
  'Sonstiges',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1042,
  105,
  '1042',
  'Industrie',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1043,
  105,
  '1043',
  'Versorger',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1044,
  105,
  '1044',
  'Produktion & Verarbeitung',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1045,
  105,
  '1045',
  'Sonstiges',
  current_timestamp,
  current_timestamp
);

insert into lcu_customer_branch (
  customer_branch_id,
  customer_branch_group_id,
  customer_branch_code,
  customer_branch_name,
  create_date,
  change_date
)
values (
  1046,
  106,
  '1046',
  'Sonstiges',
  current_timestamp,
  current_timestamp
);


commit;



