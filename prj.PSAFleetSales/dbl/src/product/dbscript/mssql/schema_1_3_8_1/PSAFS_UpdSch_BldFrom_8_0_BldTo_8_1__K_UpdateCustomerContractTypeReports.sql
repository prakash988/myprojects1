/*
  Alter database objects

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction
go


ALTER TABLE lcu_contract_type_report DROP CONSTRAINT customer_contract_report_type_check;

ALTER TABLE lcu_contract_type_report ADD CONSTRAINT customer_contract_report_type_check CHECK (report_type in ('G', '1', 'A', 'B', 'F', 'C'));

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
) 
values (
  306,
  3,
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
  506,
  5,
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
  4506,
  45,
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
  4606,
  46,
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
  4706,
  47,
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
  4806,
  48,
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
  5006,
  50,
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
  5206,
  52,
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
  5406,
  54,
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
  5506,
  55,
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
  5606,
  56,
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
  5706,
  57,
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
  10606,
  106,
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
  11406,
  114,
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
  11706,
  117,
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
  11806,
  118,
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
  11906,
  119,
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
  12006,
  120,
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
  13006,
  130,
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
  13106,
  131,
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
  13206,
  132,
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
  13306,
  133,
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
  13406,
  134,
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
  13506,
  135,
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
  13606,
  136,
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
  14006,
  140,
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
  14206,
  142,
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
  14306,
  143,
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
  14406,
  144,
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
  14506,
  145,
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
  14706,
  147,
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
  14806,
  148,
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
  20606,
  206,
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
  21406,
  214,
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
  21706,
  217,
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
  21806,
  218,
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
  21906,
  219,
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
  22006,
  220,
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
  23006,
  230,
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
  23106,
  231,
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
  23206,
  232,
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
  23306,
  233,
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
  23406,
  234,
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
  23506,
  235,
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
  23606,
  236,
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
  24006,
  240,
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
  24206,
  242,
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
  24306,
  243,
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
  24406,
  244,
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
  24506,
  245,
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
  24706,
  247,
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
  24806,
  248,
  'C',
  null,
  null,
  0);


commit
go

