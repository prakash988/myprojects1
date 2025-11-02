/*
  Update the protocol mass modification tables

  (c) 2024 Baader Computer, Marketa Jarkovska

*/

begin transaction;

insert into dpr_protocol_update_mass_modification (
  protocol_mass_operation_id,
  valid_since,
  internal_comment,
  create_date,
  create_user_id,
  change_date,
  change_user_id)
select
  pmo.protocol_mass_operation_id,
  case when pbc.valid_since > pmo.create_date then pbc.valid_since else pmo.create_date::date::timestamp + interval '1 day' end,
  null,
  pmo.create_date,
  pmo.create_user_id,
  pmo.change_date,
  pmo.change_user_id
from dpr_protocol_mass_operation pmo
INNER JOIN dpr_protocol_base_condition pbc ON pmo.protocol_base_condition_id = pbc.protocol_base_condition_id
where pmo.operation_type = 'PU';

insert into dpr_protocol_add_leaser_mass_modification (
  protocol_mass_operation_id,
  valid_since,
  valid_until,
  create_date,
  create_user_id,
  change_date,
  change_user_id)
select
  pmo.protocol_mass_operation_id,
  null,
  null,
  pmo.create_date,
  pmo.create_user_id,
  pmo.change_date,
  pmo.change_user_id
from dpr_protocol_mass_operation pmo
where pmo.operation_type = 'AL';

insert into dpr_protocol_validity_update_mass_modification (
  protocol_mass_operation_id,
  valid_until,
  create_date,
  create_user_id,
  change_date,
  change_user_id)
select
  pmo.protocol_mass_operation_id,
  null,
  pmo.create_date,
  pmo.create_user_id,
  pmo.change_date,
  pmo.change_user_id
from dpr_protocol_mass_operation pmo
where pmo.operation_type = 'TP';

commit;