/*
  Test users for FA

  (c) 2020 Baader Computer, Simon Kohout

*/

begin transaction;

INSERT INTO dsy_user(
	user_id, username, first_name, last_name, email, phone, visible, active, preferred_language_id, user_ident, time_zone, last_used_language_id, external_invalid_user_roles, external_corrupted_user_roles, user_code)
	VALUES (49, 'neumann', 'Peter', 'Neumann', null, null, true, true, null, 'neumann', null, null, null, null, 'neumann');
INSERT INTO dsy_user_role(
	user_role_id, user_id, user_role_def_id, mandant_id, market_id)
	VALUES (491, 49, 50, null, 1);
INSERT INTO dsy_user_role(
	user_role_id, user_id, user_role_def_id, mandant_id, market_id)
	VALUES (492, 49, 50, null, 2);
INSERT INTO dsy_user_role(
	user_role_id, user_id, user_role_def_id, mandant_id, market_id)
	VALUES (493, 49, 50, null, 10);	

INSERT INTO dsy_user_role_market_restriction(
	user_role_market_restriction_id, user_role_id, market_id)
	select ('491' || market_id)::int,491,market_id  from lsy_market where is_international_market=false;

commit;


