/*
  Update of the customer branch data

  (c) 2019 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lcu_customer_branch
set active = 0
where customer_branch_id = 85;

commit
go