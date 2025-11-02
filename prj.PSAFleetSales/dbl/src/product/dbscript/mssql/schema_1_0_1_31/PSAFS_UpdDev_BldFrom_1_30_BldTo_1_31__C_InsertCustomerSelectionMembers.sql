
begin transaction
go

insert into dcu_customer_selection_member (
  customer_selection_member_id,
  customer_selection_id,
  customer_id,
  customer_person_id,
  is_preferred_customer_person_address,
  is_preferred_customer_person_interest
)
values (
  11,
  1,
  1,
  11,
  1,
  0
);

insert into dcu_customer_selection_member (
  customer_selection_member_id,
  customer_selection_id,
  customer_id,
  customer_person_id,
  is_preferred_customer_person_address,
  is_preferred_customer_person_interest
)
values (
  12,
  1,
  1,
  12,
  1,
  1
);

insert into dcu_customer_selection_member (
  customer_selection_member_id,
  customer_selection_id,
  customer_id,
  customer_person_id,
  is_preferred_customer_person_address,
  is_preferred_customer_person_interest
)
values (
  13,
  1,
  2,
  null,
  0,
  0
);


insert into dcu_customer_selection_member (
  customer_selection_member_id,
  customer_selection_id,
  customer_id,
  customer_person_id,
  is_preferred_customer_person_address,
  is_preferred_customer_person_interest
)
values (
  10011,
  1001,
  1001,
  null,
  0,
  0
);



commit
go