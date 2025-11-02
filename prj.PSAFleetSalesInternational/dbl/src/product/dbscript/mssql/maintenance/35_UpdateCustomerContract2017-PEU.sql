
begin transaction
go

update dcu_contract_period
set valid_until = '2017-01-31 23:59:59.999'
where contract_period_id in (select cp.contract_period_id
  from v_contract_for_grid cg
       join dcu_contract_period cp on (cg.contract_id = cp.contract_id)
  where cg.mandant_id = 1 and cg.contract_type_name in ('BK mit Rahmenabkommen TYP1', 'BK mit Rahmenabkommen TYP2', 'BK mit Rahmenabkommen TYP3',
    'Verband TYP1', 'Verband TYP2', 'Verband TYP3', 'Verband So.Zu.', 'Aufbauhersteller TYP2', 'Sonderprämie ASS', 'Sonderprämie ASS FleetPool') and
    cg.contract_state = 'A' and cg.valid_until = '2016-12-31 23:59:59.999' and cp.valid_until = '2016-12-31 23:59:59.999'
  );

update dcu_contract
set valid_until = '2017-01-31 23:59:59.999'
where contract_id in (select cg.contract_id
  from v_contract_for_grid cg
  where cg.mandant_id = 1 and cg.contract_type_name in ('BK mit Rahmenabkommen TYP1', 'BK mit Rahmenabkommen TYP2', 'BK mit Rahmenabkommen TYP3',
    'Verband TYP1', 'Verband TYP2', 'Verband TYP3', 'Verband So.Zu.', 'Aufbauhersteller TYP2', 'Sonderprämie ASS', 'Sonderprämie ASS FleetPool') and
    cg.contract_state = 'A' and cg.valid_until = '2016-12-31 23:59:59.999'
  );



commit
go