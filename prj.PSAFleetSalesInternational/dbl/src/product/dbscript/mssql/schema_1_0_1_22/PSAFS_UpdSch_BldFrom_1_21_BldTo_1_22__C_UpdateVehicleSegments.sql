/*
  Update vehicle segments

  (c) 2014 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lca_vehicle_segment
set vehicle_segment_description = 'iOn/107/108'
where mandant_id = 1 and vehicle_segment_code = 'B1';

update lca_vehicle_segment
set vehicle_segment_description = '207 CC/208/2008'
where mandant_id = 1 and vehicle_segment_code = 'B2';

update lca_vehicle_segment
set sort_order = 9
where mandant_id = 1 and vehicle_segment_code = 'K';

update lca_vehicle_segment
set sort_order = 8
where mandant_id = 1 and vehicle_segment_code = 'F';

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
  9,
  1,
  'TT',
  'TT',
  '4008',
  1,
  0,
  7
);


commit;

