/*
  Inserts contract type report data

  (c) 2018 Baader Computer, Roman Kunovsky
*/ 

begin transaction;


insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
)
select 
  (contract_type_id * 100) + 1,
  contract_type_id,
  'G',
  'Lieferabkommen',
  null,
  0
from lcu_contract_type
where contract_type_code in ('BKML', '41', '5');

insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
)
select 
  (contract_type_id * 100) + 1,
  contract_type_id,
  'G',
  'Rahmenabkommen',
  null,
  1
from lcu_contract_type
where contract_type_code in ('6', '16', '21', '22', '31', '32', '33', '34', '35', '8', '14', '19', '20', '26', '27', '28', '29', '30', '42', '24', 'BEHIN', 'ABH', 'ABH2');


insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
)
select 
  (contract_type_id * 100) + 1,
  contract_type_id,
  'G',
  null,
  null,
  1
from lcu_contract_type
where contract_type_code in ('109', '110', '111', '112', '113', '106', '117', '118', '119', '120', 'xxx');


insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
)
select 
  (contract_type_id * 100) + 2,
  contract_type_id,
  '1',
  null,
  null,
  0
from lcu_contract_type
where contract_type_code in ('BKML', '8', '14', '19', '20', '26', '27', '28', '29', '30', '42', '38', '39', '40', '41', '24', '6', '16', '21', '22', '31', '32', '33', '34', '35', '9', '15', 'ABH', 'ABH2');


insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
)
select 
  (contract_type_id * 100) + 3,
  contract_type_id,
  'A',
  null,
  null,
  0
from lcu_contract_type
where contract_type_code in ('43');


insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
)
select 
  (contract_type_id * 100) + 4,
  contract_type_id,
  'B',
  null,
  null,
  0
from lcu_contract_type
where contract_type_code in ('BKML', '8', '14', '19', '20', '26', '27', '28', '29', '30', '42', '38', '39', '40', '41', '24', '6', '16', '21', '22', '31', '32', '33', '34', '35', '5', 'BEHIN', 'ABH', 'ABH2',
                             '109', '110', '111', '112', '113', '121', '122', '123', '125', '126', '127', '128', '106', '117', '118', '119', '120', 'xxx');


insert into lcu_contract_type_report (
  contract_type_report_id,
  contract_type_id,
  report_type,
  contract_type_alias,
  discount_value_alias,
  is_internal
)
select 
  (contract_type_id * 100) + 5,
  contract_type_id,
  'F',
  null,
  null,
  0
from lcu_contract_type
where contract_type_code in ('38', '39', '40', '41',
                             '121', '122', '123', '125', '126', '127', '128');

commit; 