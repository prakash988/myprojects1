begin transaction
go

update dsy_system_configuration
set usage_of_expired_customer_contract_in_days = 2000;

commit
go