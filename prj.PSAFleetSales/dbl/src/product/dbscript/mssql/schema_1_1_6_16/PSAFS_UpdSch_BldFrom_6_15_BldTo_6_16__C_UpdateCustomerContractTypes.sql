/*
  Inserts new customer contract type report configuration

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go


update lcu_contract_type_report
set report_type = 'A'
where contract_type_id = 47 and report_type = '1';


insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
values (
  13801,
  138,
  'A',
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
  13901,
  139,
  'A',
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
  14001,
  140,
  'A',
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
  23801,
  238,
  'A',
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
  23901,
  239,
  'A',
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
  24001,
  240,
  'A',
  null,
  null,
  0);


commit
go


