/*
  Alter database objects

  (c) 2024 Baader Computer, Roman Kunovsky

*/

DROP VIEW v_protocol_mass_operation_for_grid;

CREATE VIEW v_protocol_mass_operation_for_grid AS
  select
    pmo.protocol_mass_operation_id as protocol_mass_operation_id,
    mk.market_id as market_id,
    mk.market_name as market_name,
    pbc.protocol_base_condition_id as protocol_base_condition_id,
    pbc.protocol_base_condition_name as protocol_base_condition_name,  
    pmo.operation_name as operation_name,
    pmo.operation_type as operation_type, 
    pmo.operation_state as operation_state, 
    resolveDisplayName(osu.first_name, osu.last_name) as operation_state_changed_by_user_name,
    pmo.operation_state_changed_at as operation_state_changed_at,
    pmo.document_id as document_id,                                             
    case pmo.operation_type
      when 'PC' then (select count(*) from dpr_protocol_operation_descriptor pcd where pcd.protocol_mass_operation_id = pmo.protocol_mass_operation_id)
      else (select count(*) from dpr_protocol_modification_descriptor pmd where pmd.protocol_mass_operation_id = pmo.protocol_mass_operation_id)
    end as protocol_count,
    case pmo.operation_type
      when 'PC' then (select count(*) from dpr_protocol_operation_descriptor pcd where pcd.protocol_mass_operation_id = pmo.protocol_mass_operation_id and pcd.data_consistency_state = 'E')
      else (select count(*) from dpr_protocol_modification_descriptor pmd where pmd.protocol_mass_operation_id = pmo.protocol_mass_operation_id and pmd.data_consistency_state = 'E')
    end as protocol_with_errors_count,
    case pmo.operation_type
      when 'PC' then (select count(*) from dpr_protocol_operation_descriptor pcd where pcd.protocol_mass_operation_id = pmo.protocol_mass_operation_id and pcd.data_consistency_state = 'W')
      else (select count(*) from dpr_protocol_modification_descriptor pmd where pmd.protocol_mass_operation_id = pmo.protocol_mass_operation_id and pmd.data_consistency_state = 'W')
    end as protocol_with_warnings_count,
    case pmo.operation_type
      when 'PC' then 0
      else (select count(*) from dpr_protocol_modification_descriptor pmd where pmd.protocol_mass_operation_id = pmo.protocol_mass_operation_id and pmd.execution_state = 'E')
    end as protocol_with_execution_error_count,
    resolveDisplayName(cru.first_name, cru.last_name) as created_by_user_name,
    pmo.created_at as created_at,
    resolveDisplayName(chu.first_name, chu.last_name) as changed_by_user_name,
    pmo.changed_at as changed_at,
    resolveDisplayName(che.first_name, che.last_name) as executed_by_user_name,
    pmo.executed_at as executed_at
    
  from dpr_protocol_mass_operation pmo
       left outer join dpr_protocol_base_condition pbc on (pbc.protocol_base_condition_id = pmo.protocol_base_condition_id)
       left outer join dpr_protocol_type pt on (pt.protocol_type_id = pbc.protocol_type_id)
       left outer join lsy_market_mandant mm on (mm.market_mandant_id = pt.market_mandant_id)
       join lsy_market mk on (mk.market_id = coalesce(pmo.market_id, mm.market_id)) 
       join dsy_user osu on (osu.user_id = pmo.operation_state_changed_by)
       join dsy_user cru on (cru.user_id = pmo.created_by)
       join dsy_user chu on (chu.user_id = pmo.changed_by)
       left outer join dsy_user che on (che.user_id = pmo.executed_by)
;
