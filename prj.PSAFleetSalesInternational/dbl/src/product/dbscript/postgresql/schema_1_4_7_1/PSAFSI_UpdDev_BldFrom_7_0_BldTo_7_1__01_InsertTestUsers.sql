/*
  Test users for FA

  (c) 2020 Baader Computer, Simon Kohout

*/

begin transaction;

INSERT INTO public.dsy_user_role(
	user_role_id, user_id, user_role_def_id, mandant_id, market_id)
	VALUES (11, 1, 1, null, 10);
INSERT INTO public.dsy_user_role(
	user_role_id, user_id, user_role_def_id, mandant_id, market_id)
	VALUES (12, 1, 1, null, 1);	

INSERT INTO public.dsy_user_role_market_restriction(
	user_role_market_restriction_id, user_role_id, market_id)
	select ('12' || market_id)::int,12,market_id  from lsy_market where is_international_market=false;

/* International F2ML */

INSERT INTO public.dsy_user(
	user_id, username, first_name, last_name, email, phone, visible, active, preferred_language_id, user_ident, time_zone, last_used_language_id, external_invalid_user_roles, external_corrupted_user_roles, user_code)
	VALUES (42, 'fraser', 'Robert', 'Fraser', null, null, true, true, null, 'fraser', null, null, null, null, 'fraser');
INSERT INTO public.dsy_user_role(
	user_role_id, user_id, user_role_def_id, mandant_id, market_id)
	VALUES (421, 42, 43, null, 1);
	
INSERT INTO public.dsy_user_role_market_restriction(
	user_role_market_restriction_id, user_role_id, market_id)
	values (4211,421,2);	
INSERT INTO public.dsy_user_role_market_restriction(
	user_role_market_restriction_id, user_role_id, market_id)
	values (4212,421,10);

INSERT INTO public.dsy_user_role_market_mandant_restriction(
	user_role_market_mandant_restriction_id, user_role_market_restriction_id, mandant_id)
	VALUES (42111, 4211, 1);
INSERT INTO public.dsy_user_role_market_mandant_restriction(
	user_role_market_mandant_restriction_id, user_role_market_restriction_id, mandant_id)
	VALUES (42121, 4212, 1);

/* LCV Director */

INSERT INTO public.dsy_user(
	user_id, username, first_name, last_name, email, phone, visible, active, preferred_language_id, user_ident, time_zone, last_used_language_id, external_invalid_user_roles, external_corrupted_user_roles, user_code)
	VALUES (43, 'bradley', 'Louis', 'Bradley', null, null, true, true, null, 'bradley', null, null, null, null, 'bradley');
INSERT INTO public.dsy_user_role(
	user_role_id, user_id, user_role_def_id, mandant_id, market_id)
	VALUES (431, 43, 47, null, 1);
	
INSERT INTO public.dsy_user_role_market_restriction(
	user_role_market_restriction_id, user_role_id, market_id)
	values (4311,431,2);	
INSERT INTO public.dsy_user_role_market_restriction(
	user_role_market_restriction_id, user_role_id, market_id)
	values (4312,431,10);

INSERT INTO public.dsy_user_role_market_mandant_restriction(
	user_role_market_mandant_restriction_id, user_role_market_restriction_id, mandant_id)
	VALUES (43111, 4311, 1);
INSERT INTO public.dsy_user_role_market_mandant_restriction(
	user_role_market_mandant_restriction_id, user_role_market_restriction_id, mandant_id)
	VALUES (43121, 4312, 1);
	
/* Brand Leader */

INSERT INTO public.dsy_user(
	user_id, username, first_name, last_name, email, phone, visible, active, preferred_language_id, user_ident, time_zone, last_used_language_id, external_invalid_user_roles, external_corrupted_user_roles, user_code)
	VALUES (44, 'ellis', 'Alfred', 'Ellis', null, null, true, true, null, 'ellis', null, null, null, null, 'ellis');
INSERT INTO public.dsy_user_role(
	user_role_id, user_id, user_role_def_id, mandant_id, market_id)
	VALUES (441, 44, 48, null, 1);
	
INSERT INTO public.dsy_user_role_market_restriction(
	user_role_market_restriction_id, user_role_id, market_id)
	values (4411,441,2);	
INSERT INTO public.dsy_user_role_market_restriction(
	user_role_market_restriction_id, user_role_id, market_id)
	values (4412,441,10);

INSERT INTO public.dsy_user_role_market_mandant_restriction(
	user_role_market_mandant_restriction_id, user_role_market_restriction_id, mandant_id)
	VALUES (44111, 4411, 1);
INSERT INTO public.dsy_user_role_market_mandant_restriction(
	user_role_market_mandant_restriction_id, user_role_market_restriction_id, mandant_id)
	VALUES (44121, 4412, 1);	

/* NKAM */

INSERT INTO public.dsy_user(
	user_id, username, first_name, last_name, email, phone, visible, active, preferred_language_id, user_ident, time_zone, last_used_language_id, external_invalid_user_roles, external_corrupted_user_roles, user_code)
	VALUES (45, 'bennett', 'Tyler', 'Bennett', null, null, true, true, null, 'bennett', null, null, null, null, 'bennett');
INSERT INTO public.dsy_user_role(
	user_role_id, user_id, user_role_def_id, mandant_id, market_id)
	VALUES (451, 45, 48, null, 10);
	
INSERT INTO public.dsy_user_role_market_restriction(
	user_role_market_restriction_id, user_role_id, market_id)
	values (4511,451,10);
INSERT INTO public.dsy_user_role_market_mandant_restriction(
	user_role_market_mandant_restriction_id, user_role_market_restriction_id, mandant_id)
	VALUES (45111, 4511, 1);		

/* NKAM F2ML */

INSERT INTO public.dsy_user(
	user_id, username, first_name, last_name, email, phone, visible, active, preferred_language_id, user_ident, time_zone, last_used_language_id, external_invalid_user_roles, external_corrupted_user_roles, user_code)
	VALUES (46, 'burns', 'Danny', 'Burns', null, null, true, true, null, 'burns', null, null, null, null, 'burns');
INSERT INTO public.dsy_user_role(
	user_role_id, user_id, user_role_def_id, mandant_id, market_id)
	VALUES (461, 46, 33, null, 10);
	
INSERT INTO public.dsy_user_role_market_restriction(
	user_role_market_restriction_id, user_role_id, market_id)
	values (4611,461,10);
INSERT INTO public.dsy_user_role_market_mandant_restriction(
	user_role_market_mandant_restriction_id, user_role_market_restriction_id, mandant_id)
	VALUES (46111, 4611, 1);
	
/* B2B director - DE */

INSERT INTO public.dsy_user(
	user_id, username, first_name, last_name, email, phone, visible, active, preferred_language_id, user_ident, time_zone, last_used_language_id, external_invalid_user_roles, external_corrupted_user_roles, user_code)
	VALUES (47, 'robinson', 'Marco', 'robinson', null, null, true, true, null, 'robinson', null, null, null, null, 'robinson');
INSERT INTO public.dsy_user_role(
	user_role_id, user_id, user_role_def_id, mandant_id, market_id)
	VALUES (471, 47, 38, null, 2);
	
INSERT INTO public.dsy_user_role_market_restriction(
	user_role_market_restriction_id, user_role_id, market_id)
	values (4711,471,2);
INSERT INTO public.dsy_user_role_market_mandant_restriction(
	user_role_market_mandant_restriction_id, user_role_market_restriction_id, mandant_id)
	VALUES (47111, 4711, 1);

/* B2B director - BE */

INSERT INTO public.dsy_user(
	user_id, username, first_name, last_name, email, phone, visible, active, preferred_language_id, user_ident, time_zone, last_used_language_id, external_invalid_user_roles, external_corrupted_user_roles, user_code)
	VALUES (48, 'hamilton', 'David', 'Hamilton', null, null, true, true, null, 'hamilton', null, null, null, null, 'hamilton');
INSERT INTO public.dsy_user_role(
	user_role_id, user_id, user_role_def_id, mandant_id, market_id)
	VALUES (481, 48, 38, null, 10);
	
INSERT INTO public.dsy_user_role_market_restriction(
	user_role_market_restriction_id, user_role_id, market_id)
	values (4811,481,10);
INSERT INTO public.dsy_user_role_market_mandant_restriction(
	user_role_market_mandant_restriction_id, user_role_market_restriction_id, mandant_id)
	VALUES (48111, 4811, 1);		

commit;


