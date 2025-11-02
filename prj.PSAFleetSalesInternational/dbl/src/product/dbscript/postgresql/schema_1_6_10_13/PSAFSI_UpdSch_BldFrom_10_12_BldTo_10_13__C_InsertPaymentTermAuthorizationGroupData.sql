/*
  Inserts the payment term approval authorization group data

  (c) 2023 Baader Computer, Simon Kohout

*/

begin transaction;

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,
  user_role_def_id
)
values (
  1,
  'Supervisor',
  1
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,
  user_role_def_id
)
values (
  3,
  'Back Office',
  3
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,
  user_role_def_id
)
values (
  5,
  'ZM',
  5
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,
  user_role_def_id
)
values (
  18,
  'National POA',
  18
);

commit;
