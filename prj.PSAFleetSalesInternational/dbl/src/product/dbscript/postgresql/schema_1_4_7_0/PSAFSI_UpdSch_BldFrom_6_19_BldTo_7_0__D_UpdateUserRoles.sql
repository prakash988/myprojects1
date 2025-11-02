/*
  Updates the financial approval user roles

  (c) 2022 Baader Computer, Vojtech Foret

*/

begin transaction;

/* Controller F2M */
UPDATE lsy_user_role_def
SET external_user_role_code = 'CtrlF2ML'
WHERE user_role_def_id = 35;

/* Sales F2M */
UPDATE lsy_user_role_def
SET external_user_role_code = 'SalesF2ML'
WHERE user_role_def_id = 36;

/* Used Car Director */
UPDATE lsy_user_role_def
SET external_user_role_code = 'UVDir'
WHERE user_role_def_id = 37;

/* B2B Director */
UPDATE lsy_user_role_def
SET external_user_role_code = 'B2BDir'
WHERE user_role_def_id = 38;

/* Brand Director */
UPDATE lsy_user_role_def
SET external_user_role_code = 'BrandDir'
WHERE user_role_def_id = 39;

/* Finance Director */
UPDATE lsy_user_role_def
SET external_user_role_code = 'FinDir'
WHERE user_role_def_id = 40;

/* Managing Director */
UPDATE lsy_user_role_def
SET external_user_role_code = 'NSCDir'
WHERE user_role_def_id = 41;

/* International Used Car */
UPDATE lsy_user_role_def
SET external_user_role_code = 'IUsedVehDir'
WHERE user_role_def_id = 42;

/* International F2ML */
UPDATE lsy_user_role_def
SET external_user_role_code = 'IF2ML'
WHERE user_role_def_id = 43;

/* Central B2B/RAC Finance */
UPDATE lsy_user_role_def
SET external_user_role_code = 'IRAC'
WHERE user_role_def_id = 44;

/* Central B2B Sales */
UPDATE lsy_user_role_def
SET external_user_role_code = 'B2BSales'
WHERE user_role_def_id = 45;

/* Central RAC Sales */
UPDATE lsy_user_role_def
SET external_user_role_code = 'RACSales'
WHERE user_role_def_id = 46;

/* LCV Director */
UPDATE lsy_user_role_def
SET external_user_role_code = 'LCVSales'
WHERE user_role_def_id = 47;

/* Brand Leader */
UPDATE lsy_user_role_def
SET external_user_role_code = 'IBrandDir'
WHERE user_role_def_id = 48;

/* FAW POA */
UPDATE lsy_user_role_def
SET external_user_role_code = 'FAW_POA'
WHERE user_role_def_id = 49;

/* FAW Supervisor */
UPDATE lsy_user_role_def
SET external_user_role_code = 'FAWBusinessAdmin'
WHERE user_role_def_id = 50;


commit;
