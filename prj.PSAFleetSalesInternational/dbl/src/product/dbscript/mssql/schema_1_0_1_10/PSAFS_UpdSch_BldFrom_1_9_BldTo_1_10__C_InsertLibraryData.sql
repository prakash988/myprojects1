/*
   Inserts library data
  
   (c) 2013 Baader Computer, Roman Kunovsky

*/


begin transaction

--- Financing type ---

insert into lsy_financing_type (
  financing_type_id,
  financing_type_code,
  financing_type_name,
  is_financing_provider_necessary
)
values (
  1,
  'L',
  'Leasing',
  1
);

insert into lsy_financing_type (
  financing_type_id,
  financing_type_code,
  financing_type_name,
  is_financing_provider_necessary
)
values (
  2,
  'F',
  'Finanzierung',
  1
);

insert into lsy_financing_type (
  financing_type_id,
  financing_type_code,
  financing_type_name,
  is_financing_provider_necessary
)
values (
  3,
  'K',
  'Barkauf',
  0
);


--- Vehicle segment ---

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  1,
  1,
  'B1',
  'B1',
  '107',
  1,
  0,
  1
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  2,
  1,
  'B2',
  'B2',
  '206/207/208',
  1,
  0,
  2
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  3,
  1,
  'M1',
  'M1',
  '308/3008/5008/RCZ',
  1,
  0,
  3
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  4,
  1,
  'M2',
  'M2',
  '508',
  1,
  0,
  4
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  5,
  1,
  'H607',
  'H',
  '607',
  1,
  0,
  5
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  6,
  1,
  'H807',
  'H',
  '807',
  1,
  0,
  6
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  7,
  1,
  'F',
  'F',
  'Bipper/Partner',
  1,
  0,
  7
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  8,
  1,
  'K',
  'K',
  'NFZ bis 3,5T',
  1,
  0,
  8
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  99,
  1,
  'TOTAL',
  'Gesamtzahl (geschätzt)',
  null,
  1,
  1,
  99
);


insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  101,
  2,
  'B',
  'B',
  'C1,C3,DS3,C3 Picasso,C-Zero',
  1,
  0,
  1
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  102,
  2,
  'M1',
  'M1',
  'C4,C4 Picasso,DS4',
  1,
  0,
  2
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  103,
  2,
  'M2',
  'M2',
  'C5,DS5,C8',
  1,
  0,
  3
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  104,
  2,
  'H1',
  'H1',
  'C6',
  1,
  0,
  4
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  105,
  2,
  'VU1',
  'VU1',
  'Berlingo,Nemo',
  1,
  0,
  5
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  106,
  2,
  'GEL',
  'GEL',
  'C4 Aircross,C-Crosser',
  1,
  0,
  6
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  107,
  2,
  'K1',
  'K1',
  'Jumpy',
  1,
  0,
  7
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  108,
  2,
  'K234',
  'K2+K3+K4',
  'Jumper',
  1,
  0,
  8
);

insert into lca_vehicle_segment (
  vehicle_segment_id,
  mandant_id,
  vehicle_segment_code,
  vehicle_segment_name,
  vehicle_segment_description,
  active,
  is_estimated_total,
  sort_order
)
values (
  199,
  2,
  'TOTAL',
  'Gesamtzahl (geschätzt)',
  null,
  1,
  1,
  99
);


commit
go