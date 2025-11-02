/*
  Alter database objects

  (c) 2015 Baader Computer, Roman Kunovsky

*/


ALTER TABLE lcu_contract_condition ADD is_car_count_required Bit
go

ALTER TABLE lcu_contract_condition ADD is_default_bonus_shown Bit
go

begin transaction;

update lcu_contract_condition
set is_car_count_required = 0, is_default_bonus_shown = 1;

update cc
set is_car_count_required = 1, is_default_bonus_shown = 0
from lcu_contract_condition cc
     join lcu_contract_type ct on (ct.contract_type_id = cc.contract_type_id)
where ct.contract_type_code in ('BKML', '5', 'SA') and cc.valid_since >= '2015-01-01';    

commit;


ALTER TABLE lcu_contract_condition ALTER COLUMN is_car_count_required Bit NOT NULL
go

ALTER TABLE lcu_contract_condition ALTER COLUMN is_default_bonus_shown Bit NOT NULL
go


