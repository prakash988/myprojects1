/*
  Update of the protocol mass operation data

  (c) 2024 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dpr_protocol_mass_modification_car_model
set discount_basis_type = 'C', discount = null
where protocol_mass_modification_car_model_id = 10501;

insert into dpr_protocol_mass_modification_car_model_discount_ref (
  protocol_mass_modification_car_model_discount_ref_id,
  protocol_mass_modification_car_model_id,
  car_model_id,
  protocol_base_condition_car_model_id,
  is_selected,
  protocol_base_condition_sort_order,
  sort_order,
  discount	
)
values (
  105011,
  10501,
  null,
  5012,
  true,
  1,
  1,
  5.50	
);

insert into dpr_protocol_mass_modification_car_model_discount_ref (
  protocol_mass_modification_car_model_discount_ref_id,
  protocol_mass_modification_car_model_id,
  car_model_id,
  protocol_base_condition_car_model_id,
  is_selected,
  protocol_base_condition_sort_order,
  sort_order,
  discount	
)
values (
  105012,
  10501,
  null,
  5013,
  false,
  2,
  null,
  null	
);

insert into dpr_protocol_mass_modification_car_model_discount_ref (
  protocol_mass_modification_car_model_discount_ref_id,
  protocol_mass_modification_car_model_id,
  car_model_id,
  protocol_base_condition_car_model_id,
  is_selected,
  protocol_base_condition_sort_order,
  sort_order,
  discount	
)
values (
  105013,
  10501,
  null,
  5014,
  false,
  3,
  null,
  null	
);

rollback;


select *
from dpr_protocol_base_condition_car_model
where protocol_base_condition_id = 501


