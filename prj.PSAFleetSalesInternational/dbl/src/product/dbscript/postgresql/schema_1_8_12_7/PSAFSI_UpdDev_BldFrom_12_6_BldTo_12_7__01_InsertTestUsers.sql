/*
  Test users for Confidential Supervisor

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

INSERT INTO dsy_user(
	user_id, user_origin_type, username, first_name, last_name, email, phone, visible, active, preferred_language_id, user_ident, time_zone, last_used_language_id, external_invalid_user_roles, external_corrupted_user_roles, user_code)
	VALUES (50, 'P', 'meyer', 'Alexander', 'Meyer', null, null, true, true, null, 'meyer', null, null, null, null, 'meyer');
INSERT INTO dsy_user_role(
	user_role_id, user_id, user_role_def_id, mandant_id, market_id, is_confidential_data_accessible)
	VALUES (501, 50, 57, null, 1, true);
INSERT INTO dsy_user_role(
	user_role_id, user_id, user_role_def_id, mandant_id, market_id, is_confidential_data_accessible)
	VALUES (502, 50, 57, null, 2, true);
INSERT INTO dsy_user_role(
	user_role_id, user_id, user_role_def_id, mandant_id, market_id, is_confidential_data_accessible)
	VALUES (503, 50, 57, null, 10, true);	

INSERT INTO dsy_user_role_market_restriction(
	user_role_market_restriction_id, user_role_id, market_id)
	select ('501' || market_id)::int, 501, market_id from lsy_market where is_international_market=false;

commit;


