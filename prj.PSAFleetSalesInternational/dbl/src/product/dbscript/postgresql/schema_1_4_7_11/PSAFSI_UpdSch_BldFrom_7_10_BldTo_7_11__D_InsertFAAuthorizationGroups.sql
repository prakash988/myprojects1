/*
  Inserts financial approval authorization groups

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lfa_financial_approval_authorization_group (
  financial_approval_authorization_group_id,
  authorization_group_name,
  user_role_def_id,	
  authorization_level	
)
values (
  10,
  'Head of KAM',
  11,
  'N'
);

insert into lfa_financial_approval_authorization_group (
  financial_approval_authorization_group_id,
  authorization_group_name,
  user_role_def_id,	
  authorization_level	
)
values (
  11,
  'Head of ZM',
  17,
  'N'
);

commit;

