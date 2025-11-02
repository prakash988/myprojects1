/*
  Insert a new contract type.

  (c) 2015 Baader Computer, Jiri Pergl
*/


begin transaction
go
insert into lcu_contract_type
(contract_type_id, contract_type_group_id, contract_type_code, contract_type_name, contract_usage_type, for_mandant_customer, for_non_mandant_customer, active, action_code_supported, action_bonus_supported)
values
(108, 101, '108', 'Kundengruppe "AV"', 6, 1, 1, 1, 1 ,0);

commit;