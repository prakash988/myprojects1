/*
  Updates the system data

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_market_mandant
set external_mandant_code = 
  case mandant_id 
    when 1 then 'AP'
    when 2 then 'AC'
    when 3 then 'DS'
    when 4 then 'OV' end;

update lsy_user_role_def
set external_user_role_code =
  case
    when user_role_code = 'SUPERVISOR' then 'BusinessAdmin'
    when user_role_code = 'I_BACK_OFFICE' then 'IBO'
    when user_role_code = 'I_POA' then 'IPOA'
    when user_role_code = 'I_HEAD_OF_KEY_ACCOUNT_MANAGER' then 'IKAM_Manager'
    when user_role_code = 'I_KEY_ACCOUNT_MANAGER' then 'IKAM'
    when user_role_code = 'I_MARKETING' then 'Marketing'
    when user_role_code = 'I_READ_ONLY' then 'IRead'
    when user_role_code = 'N_BACK_OFFICE' then 'NBO'
    when user_role_code = 'N_POA' then 'NPOA'
    when user_role_code = 'N_HEAD_OF_KEY_ACCOUNT_MANAGER' then 'NKAM_Manager'
    when user_role_code = 'N_KEY_ACCOUNT_MANAGER' then 'KAM'
    when user_role_code = 'N_HEAD_OF_ZONE_MANAGER' then 'ZM_Manager'
    when user_role_code = 'N_ZONE_MANAGER' then 'ZM'
    when user_role_code = 'N_READ_ONLY' then 'NReader'
    when user_role_code = 'DEALER' then 'Dealer'
  end;

commit;



