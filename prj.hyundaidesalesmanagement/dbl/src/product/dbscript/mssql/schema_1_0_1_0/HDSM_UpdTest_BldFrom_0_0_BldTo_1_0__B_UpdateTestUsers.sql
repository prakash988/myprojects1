/*
  Update test users

  (c) 2019 Baader Computer, Richard Lipka
*/

begin transaction;

-- Users --------------------------------

INSERT INTO esy_sso_user (
  sso_user_id,
  sso_user_ident,
  sso_user_name,
  user_id,
  first_name,
  last_name,
  position_code,
  position_name,
  active,
  sso_user_created_at,
  sso_user_changed_at
)
VALUES (
  1,
  '1',
  'SUPERVISOR',
  1,
  'Marcus',
  'Brown',
  '1',
  'System Administrator',
  1,
  GETDATE(),
  GETDATE()
)
           
commit;