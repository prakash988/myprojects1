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
  106,
  1,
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
  10106,
  101,
  'C',
  null,
  null,
  0);


commit
go

