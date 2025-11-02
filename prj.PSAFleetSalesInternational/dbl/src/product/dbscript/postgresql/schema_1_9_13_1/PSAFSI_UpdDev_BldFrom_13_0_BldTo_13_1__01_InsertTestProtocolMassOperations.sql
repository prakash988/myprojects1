/*
  Test data for the protocol mass operations

  (c) 2024 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into dpr_protocol_mass_operation (
  protocol_mass_operation_id,
  market_id,
  protocol_base_condition_id,
  operation_name,
  operation_type,
  operation_state,
  operation_state_changed_by,
  operation_state_changed_at,
  document_id,
  created_by,
  created_at,
  changed_by,
  changed_at,
  executed_by,
  executed_at
)
values (
  2,
  2,
  null,	
  'Test protocol prolongation',
  'TP',
  'P',
  1,
  '2024-04-23 10:00:00',
  null,	
  1,
  '2024-04-23 10:00:00',
  1,
  '2024-04-23 10:00:00',
  null,
  null	
);

insert into dpr_protocol_modification_descriptor (
  protocol_modification_descriptor_id,
  protocol_mass_operation_id,
  protocol_id,
  added_by,
  added_at,
  data_consistency_state,
  protocol_change_date
)	
values (
  21,
  2, 	
  106,
  1,
  '2024-04-23 11:00:00',	
  'U',
  null	
);

insert into dpr_protocol_modification_descriptor (
  protocol_modification_descriptor_id,
  protocol_mass_operation_id,
  protocol_id,
  added_by,
  added_at,
  data_consistency_state,
  protocol_change_date
)	
values (
  22,
  2, 	
  405,
  1,
  '2024-04-23 11:00:00',	
  'O',
  (select p.change_date from dpr_protocol p where p.protocol_id = 405)	
);

insert into dpr_protocol_mass_operation_market_mandant (
  protocol_mass_operation_market_mandant_id,
  protocol_mass_operation_id,
  market_mandant_id
)
values (
  21,
  2,
  201	
);



insert into dpr_protocol_mass_operation (
  protocol_mass_operation_id,
  market_id,
  protocol_base_condition_id,
  operation_name,
  operation_type,
  operation_state,
  operation_state_changed_by,
  operation_state_changed_at,
  document_id,
  created_by,
  created_at,
  changed_by,
  changed_at,
  executed_by,
  executed_at
)
values (
  3,
  2,
  null,	
  'Test protocol - add leasers',
  'AL',
  'P',
  1,
  '2024-04-22 10:00:00',
  null,	
  1,
  '2024-04-22 10:00:00',
  1,
  '2024-04-22 10:00:00',
  null,
  null	
);

insert into dpr_protocol_modification_descriptor (
  protocol_modification_descriptor_id,
  protocol_mass_operation_id,
  protocol_id,
  added_by,
  added_at,
  data_consistency_state,
  protocol_change_date
)	
values (
  31,
  3, 	
  402,
  1,
  '2024-04-22 11:00:00',	
  'O',
  (select p.change_date from dpr_protocol p where p.protocol_id = 402)	
);

insert into dpr_protocol_modification_descriptor (
  protocol_modification_descriptor_id,
  protocol_mass_operation_id,
  protocol_id,
  added_by,
  added_at,
  data_consistency_state,
  protocol_change_date
)	
values (
  32,
  3, 	
  403,
  1,
  '2024-04-22 11:00:00',	
  'O',
  (select p.change_date from dpr_protocol p where p.protocol_id = 403)	
);

insert into dpr_protocol_modification_descriptor (
  protocol_modification_descriptor_id,
  protocol_mass_operation_id,
  protocol_id,
  added_by,
  added_at,
  data_consistency_state,
  protocol_change_date
)	
values (
  33,
  3, 	
  404,
  1,
  '2024-04-22 11:00:00',	
  'O',
  (select p.change_date from dpr_protocol p where p.protocol_id = 404)	
);

insert into dpr_protocol_mass_operation_market_mandant (
  protocol_mass_operation_market_mandant_id,
  protocol_mass_operation_id,
  market_mandant_id
)
values (
  31,
  3,
  201	
);

commit;
