/*
  Updates the "marketing" user role definitions 

  (c) 2021 Baader Computer, Vojta Foret

*/

begin
transaction;

UPDATE lsy_user_role_def
SET external_user_role_code = 'IMarketing'
WHERE user_role_code = 'I_MARKETING';

UPDATE lsy_user_role_def
SET external_user_role_code = 'Marketing'
WHERE user_role_code = 'N_MARKETING';

commit;