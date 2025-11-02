/*
  Updates the contract conditions (CITROEN "K")

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

delete from ctr
from lcu_contract_type_report ctr
where ctr.contract_type_id = 137 and ctr.report_type = 'F';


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
  10,
  1,
  'LKW',
  'LKW größer 3,5 t',  
  null,
  1,
  0,   
  10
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
  109,
  2,
  'LKW',
  'LKW größer 3,5 t',  
  null,
  1,
  0,   
  9
);



commit;
go

