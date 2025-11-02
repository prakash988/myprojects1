/*
  Inserts the payment term approval authorization group data

  (c) 2023 Baader Computer, Marketa Jarkovska

*/

begin transaction;

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,
  user_role_def_id
)
values (
  4,
  'NKAM',
  4
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,
  user_role_def_id
)
values (
  33,
  'NKAM F2ML',
  33
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,	
  user_role_def_id
)
values (
  35,
  'Controller F2ML',
  35
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,	
  user_role_def_id
)
values (
  36,
  'Sales F2ML',
  36
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,
  user_role_def_id
)
values (
  37,
  'Used Car Director',
  37
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,
  user_role_def_id
)
values (
  38,
  'B2B Director',
  38
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,	
  user_role_def_id
)
values (
  39,
  'Brand Director',
  39
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,	
  user_role_def_id
)
values (
  40,
  'Finance Director',
  40
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,	
  user_role_def_id
)
values (
  41,
  'Managing Director',
  41
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,
  user_role_def_id
)
values (
  11,
  'Head of KAM',
  11
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,
  user_role_def_id
)
values (
  17,
  'Head of ZM',
  17
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,
  user_role_def_id
)
values (
  42,
  'International Used Car',
  42
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,
  user_role_def_id
)
values (
  43,
  'International F2ML',
  43
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,
  user_role_def_id
)
values (
  44,
  'Central B2B/RAC Finance',
  44
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,
  user_role_def_id
)
values (
  45,
  'Central B2B Sales',
  45
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,	
  user_role_def_id
)
values (
  46,
  'Central RAC Sales',
  46
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,	
  user_role_def_id
)
values (
  47,
  'LCV Director',
  47
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,
  user_role_def_id
)
values (
  48,
  'Brand Leader',
  48
);

commit;
