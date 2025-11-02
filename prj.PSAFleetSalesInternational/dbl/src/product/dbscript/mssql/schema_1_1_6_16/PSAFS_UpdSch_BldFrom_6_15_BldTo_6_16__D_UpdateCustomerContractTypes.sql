/*
  Updates the customer contract type report configuration

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update ctr
set ctr.contract_type_alias = 'Rahmenvertrag'
from lcu_contract_type_report ctr
where ctr.contract_type_id in (45, 46, 47, 138, 139, 140, 238, 239, 240) and ctr.report_type = 'A' ;   


commit
go

