/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE lfa_financial_approval_authorization_group ALTER COLUMN user_role_def_id DROP NOT NULL;

ALTER TABLE lfa_financial_approval_authorization_group ADD authorization_group_type Character(1) 
        CONSTRAINT financial_approval_authorization_group_type CHECK (authorization_group_type in ('R', 'C'));

begin transaction;

update lfa_financial_approval_authorization_group
set authorization_group_type = 'R';

insert into lfa_financial_approval_authorization_group (
  financial_approval_authorization_group_id,
  authorization_group_name,
  authorization_group_type,
  authorization_level,
 user_role_def_id
)
values (
  50,
  'FAW creator',
  'C',
  'N',
   null	
);

commit;

ALTER TABLE lfa_financial_approval_authorization_group ALTER COLUMN authorization_group_type SET NOT NULL;

ALTER TABLE lfa_financial_approval_authorization_group  ADD CONSTRAINT check_lfa_financial_approval_authorization_group_1 CHECK ((authorization_group_type = 'R' and user_role_def_id is not null) or
(authorization_group_type = 'C' and user_role_def_id is null));

CREATE UNIQUE INDEX uidx_lfa_financial_approval_authorization_group_1 ON lfa_financial_approval_authorization_group (authorization_group_type,user_role_def_id);



