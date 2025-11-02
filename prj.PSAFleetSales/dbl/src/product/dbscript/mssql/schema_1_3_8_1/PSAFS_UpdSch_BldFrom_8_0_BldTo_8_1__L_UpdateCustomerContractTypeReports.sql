/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction
go

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
values (
  4106,
  41,
  'C',
  null,
  null,
  0);

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
values (
  4206,
  42,
  'C',
  null,
  null,
  0);

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
values (
  13906,
  139,
  'C',
  null,
  null,
  0);
  
insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
values (
  14106,
  141,
  'C',
  null,
  null,
  0);
  
insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
values (
  23906,
  239,
  'C',
  null,
  null,
  0);
  
insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
values (
  24106,
  241,
  'C',
  null,
  null,
  0);

commit
go

