/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/

DROP INDEX uidx_dcu_customer_selection_member_1 ON dcu_customer_selection_member
go

CREATE UNIQUE INDEX uidx_dcu_customer_selection_member_1 ON dcu_customer_selection_member (customer_selection_id, customer_id, customer_person_id, is_preferred_customer_person_interest)
go

