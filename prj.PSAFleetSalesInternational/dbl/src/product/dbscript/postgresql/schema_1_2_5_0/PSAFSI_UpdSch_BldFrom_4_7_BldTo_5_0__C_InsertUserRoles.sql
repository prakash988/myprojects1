/*
  Inserts the new user roles

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into lsy_user_role_def(user_role_def_id,
                              user_role_code,
                              user_role_name,
                              external_user_role_code)
VALUES (33,
        'N_F2M_LEASER',
        'F2M-Leaser internal',
        'F2ML');

insert into lsy_user_role_def(user_role_def_id,
                              user_role_code,
                              user_role_name,
                              external_user_role_code)
VALUES (34,
        'N_F2M_FINANCIAL_PARTNER',
        'Financial partner (F2M)',
        'F2MFP');

commit;