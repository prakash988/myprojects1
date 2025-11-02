/*
  Inserts test protocols 

  (c) 2020 Baader Computer, Simon Kohout

*/

begin
transaction;

insert into dpr_protocol_mass_operation (protocol_mass_operation_id,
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
                                         executed_at)
values (4,
        null,
        501,
        'Test protocol update',
        'PU',
        'P',
        1,
        '2024-04-23 10:00:00',
        null,
        1,
        '2024-04-23 10:00:00',
        1,
        '2024-04-23 10:00:00',
        null,
        null);

insert into dpr_protocol_update_mass_modification (protocol_mass_operation_id,
                                                   valid_since,
                                                   original_valid_since,
                                                   internal_comment,
                                                   create_date,
                                                   create_user_id,
                                                   change_date,
                                                   change_user_id)
select pmo.protocol_mass_operation_id,
       case when pbc.valid_since > pmo.create_date then pbc.valid_since else pmo.create_date::date::timestamp + interval '1 day' end,
  case when pbc.valid_since > pmo.create_date then pbc.valid_since else pmo.create_date::date::timestamp + interval '1 day'
end
,
  null,
  pmo.create_date,
  pmo.create_user_id,
  pmo.change_date,
  pmo.change_user_id
from dpr_protocol_mass_operation pmo
INNER JOIN dpr_protocol_base_condition pbc ON pmo.protocol_base_condition_id = pbc.protocol_base_condition_id
where pmo.operation_type = 'PU';

insert into dpr_protocol_mass_modification_car_model(protocol_mass_modification_car_model_id,
                                                     protocol_mass_operation_id,
                                                     car_model_id,
                                                     car_model_update_rule,
                                                     discount_basis_type,
                                                     discount)
select pbcm.car_model_id,
       4,
       cm.car_model_id,
       'C',
       'P',
       5
from dpr_protocol_base_condition_car_model pbcm
         INNER JOIN lca_car_model cm ON pbcm.car_model_id = cm.car_model_id
where pbcm.protocol_base_condition_id = 501;

commit;

