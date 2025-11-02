/*
  Update the system configuration

  (c) 2016 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update dsy_system_configuration
set new_customer_contract_minimal_contract_total_vehicle_count = 0;

commit
go


