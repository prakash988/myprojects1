/*
  Updates the user role definitions

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

/* Deletion of MANAGEMENT user role */

delete from dsy_user_role
where user_role_def_id = 2;

delete from dsy_news_user_role
where user_role_def_id = 2;

update dcu_contract_history
set responsible_user_role_def_id = 3
where responsible_user_role_def_id = 2;

delete from dpr_protocol_type_user_role
where user_role_def_id = 2;

delete from dsy_user_session
where user_role_def_id = 2;

delete from lsy_system_message_user_role
where user_role_def_id = 2;

delete from lsy_user_role_def
where user_role_def_id = 2;


update lsy_user_role_def
set user_role_code = 'N_BACK_OFFICE'
where user_role_code = 'BACK_OFFICE';

update lsy_user_role_def
set user_role_code = 'N_HEAD_OF_KEY_ACCOUNT_MANAGER'
where user_role_code = 'HEAD_OF_KEY_ACCOUNT_MANAGER';

update lsy_user_role_def
set user_role_code = 'N_KEY_ACCOUNT_MANAGER'
where user_role_code = 'KEY_ACCOUNT_MANAGER';

update lsy_user_role_def
set user_role_code = 'N_HEAD_OF_ZONE_MANAGER'
where user_role_code = 'HEAD_OF_B2B_SMALL_FLEET';

update lsy_user_role_def
set user_role_code = 'N_ZONE_MANAGER'
where user_role_code = 'B2B_SMALL_FLEET';

update lsy_user_role_def
set user_role_code = 'N_MARKETING'
where user_role_code = 'CALL_CENTER';

update lsy_user_role_def
set user_role_code = 'N_READ_ONLY'
where user_role_code = 'READ_ONLY';


/* Deletion of HEAD_OF_MANDANT_DEALERS user role */

delete from dsy_user_role
where user_role_def_id = 12;

delete from dsy_news_user_role
where user_role_def_id = 12;

delete from dpr_protocol_type_user_role
where user_role_def_id = 12;

delete from dsy_user_session
where user_role_def_id = 12;

delete from lsy_system_message_user_role
where user_role_def_id = 12;

delete from lsy_user_role_def
where user_role_def_id = 12;



/* Deletion of parent DEALER user role */

update dsy_user_role
set user_role_def_id = 10
where user_role_def_id = 13;

update dcu_contract_history
set responsible_user_role_def_id = 10
where responsible_user_role_def_id = 13;

delete from dsy_news_user_role
where user_role_def_id = 13;

delete from dpr_protocol_type_user_role
where user_role_def_id = 13;

update dsy_user_session
set user_role_def_id = 10
where user_role_def_id = 13;

delete from lsy_system_message_user_role
where user_role_def_id = 13;

delete from lsy_user_role_def
where user_role_def_id = 13;


/* Deletion of parent SALES_MANAGER user role */

update dsy_user_role
set user_role_def_id = 10
where user_role_def_id = 8;

delete from dsy_news_user_role
where user_role_def_id = 8;

delete from dpr_protocol_type_user_role
where user_role_def_id = 8;

update dsy_user_session
set user_role_def_id = 10
where user_role_def_id = 8;

delete from lsy_system_message_user_role
where user_role_def_id = 8;

delete from lsy_user_role_def
where user_role_def_id = 8;


/* Deletion of parent SALESMAN user role */

update dsy_user_role
set user_role_def_id = 10
where user_role_def_id = 9;

delete from dsy_news_user_role
where user_role_def_id = 9;

delete from dpr_protocol_type_user_role
where user_role_def_id = 9;

update dsy_user_session
set user_role_def_id = 10
where user_role_def_id = 9;

delete from lsy_system_message_user_role
where user_role_def_id = 9;

delete from lsy_user_role_def
where user_role_def_id = 9;



update lsy_user_role_def
set user_role_code = 'DEALER', user_role_name = 'Dealer'
where user_role_code = 'MANAGING_CLERK';


commit;
