/*
  Update report alias for Rahmenabkommen C

  (c) 2019 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lcu_contract_type_report set contract_type_alias=null where contract_type_report_id=14301;

commit
go

