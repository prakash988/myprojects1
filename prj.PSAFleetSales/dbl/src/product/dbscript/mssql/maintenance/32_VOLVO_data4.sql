begin transaction
go

DELETE lcu_customer_interest WHERE customer_interest_group_id=201;
DELETE lcu_customer_interest_group WHERE customer_interest_group_id=201;

commit
go