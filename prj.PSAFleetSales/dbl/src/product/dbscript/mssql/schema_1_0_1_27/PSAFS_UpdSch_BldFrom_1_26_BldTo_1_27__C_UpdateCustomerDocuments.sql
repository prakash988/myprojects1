/*
  Updates documents of the customer as internal there, where the customer is assigned near dealer mandant.

  (c) 2014 Baader Computer, Jiri Pergl
*/

begin transaction
go
update cdoc set cdoc.is_internal = 1
	from dcu_customer_document as cdoc 
	join dcu_customer as c on c.customer_id = cdoc.customer_id
	join dsy_dealer as d on d.dealer_id = c.dealer_id 
	where d.is_mandant_dealer = 1;
commit;