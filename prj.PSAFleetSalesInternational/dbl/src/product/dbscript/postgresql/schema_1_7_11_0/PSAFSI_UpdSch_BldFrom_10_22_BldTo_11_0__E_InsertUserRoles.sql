/*
  Inserts "Payment terms" user role

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,	
  external_user_role_code	
)
values (
  52,
  'N_PT_FINANCE_CONTROLLING_LOCAL',
  'PT - Finance controlling local',
  'FinCtrlLoc'	
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,	
  external_user_role_code	
)
values (
  53,
  'N_PT_FINANCE_CONTROLLING_REG',
  'PT - Finance controlling regional',
  'FinCtrlReg'	
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,	
  external_user_role_code	
)
values (
  54,
  'N_PT_FINANCE_TREASURE_LOCAL',
  'PT - Finance treasure local',
  'FinTreaLoc'	
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,	
  external_user_role_code	
)
values (
  55,
  'N_PT_FINANCE_TREASURE_REG',
  'PT - Finance treasure regional',
  'FinTreaReg'	
);

insert into lsy_user_role_def (
  user_role_def_id,
  user_role_code,
  user_role_name,	
  external_user_role_code	
)
values (
  56,
  'N_PT_FINANCE_CONTROLLING',
  'PT - FinCo',
  'FinCo'	
);

insert into lsy_payment_term_approval_authorization_group (
  payment_term_approval_authorization_group_id,
  authorization_group_name,
  user_role_def_id	
) 
select
  user_role_def_id,
  user_role_name,
  user_role_def_id
from lsy_user_role_def
where user_role_def_id in (52,53,54,55,56);

commit;
