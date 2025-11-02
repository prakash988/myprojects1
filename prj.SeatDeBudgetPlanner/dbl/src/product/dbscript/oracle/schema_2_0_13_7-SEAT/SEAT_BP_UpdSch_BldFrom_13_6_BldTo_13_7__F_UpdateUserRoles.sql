/*
  Updates the user roles

  (c) 2022 Baader Computer, Roman Kunovsky
*/

update LSY_USER_ROLE_DEF
set EXTERNAL_USER_ROLE_CODE = 'AUDI_VKFA_VHRLTG'
where USER_ROLE_DEF_ID = 15;

update LSY_USER_ROLE_DEF
set EXTERNAL_USER_ROLE_CODE = 'AUDI_VKFA_VKLTG'
where USER_ROLE_DEF_ID = 14;

update LSY_USER_ROLE_DEF
set EXTERNAL_USER_ROLE_CODE = 'AUDI_VKFA_READBP'
where USER_ROLE_DEF_ID = 2;


commit;


