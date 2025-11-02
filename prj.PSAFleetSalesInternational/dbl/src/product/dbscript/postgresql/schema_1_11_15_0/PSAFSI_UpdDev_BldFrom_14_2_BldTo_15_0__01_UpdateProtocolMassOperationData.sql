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
  reference_car_model_id,
  reference_type,	
  sort_order,	
  is_selected,
  priority,	
  discount	
)
values (
  105011,
  10501,
  10502,
  'N',
  1,	
  true,
  1,
  5.50	
);

insert into dpr_protocol_mass_modification_car_model_discount_ref (
  protocol_mass_modification_car_model_discount_ref_id,
  protocol_mass_modification_car_model_id,
  reference_car_model_id,
  reference_type,	
  sort_order,	
  is_selected,
  priority,	
  discount	
)
values (
  105012,
  10501,
  10503,
  'N',
  2,	
  false,
  null,
  null	
);

insert into dpr_protocol_mass_modification_car_model_discount_ref (
  protocol_mass_modification_car_model_discount_ref_id,
  protocol_mass_modification_car_model_id,
  reference_car_model_id,
  reference_type,	
  sort_order,	
  is_selected,
  priority,	
  discount	
)
values (
  105013,
  10501,
  10504,
  'N',
  3,	
  false,
  null,
  null	
);


commit;


