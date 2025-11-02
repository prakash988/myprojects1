
begin transaction
go

insert into dcu_customer_selection (
  customer_selection_id,
  mandant_id,
  customer_selection_name,
  create_user_id,
  change_user_id
)
values (
  1,
  1,
  'Test selection',
  1,
  1
);

insert into dcu_customer_selection (
  customer_selection_id,
  mandant_id,
  customer_selection_name,
  create_user_id,
  change_user_id
)
values (
  1001,
  2,
  'Test selection',
  1,
  1
);


commit
go