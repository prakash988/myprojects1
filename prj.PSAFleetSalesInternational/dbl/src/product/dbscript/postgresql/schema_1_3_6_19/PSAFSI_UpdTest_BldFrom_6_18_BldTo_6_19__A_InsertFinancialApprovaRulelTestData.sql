/*
  Inserts the financial approval data

  (c) 2022 Baader Computer, Simon Kohout

*/

begin transaction;

/* GCRV */

INSERT INTO public.dfa_financial_approval_authorization_rule(
	financial_approval_authorization_rule_id,
	financial_approval_deal_type_id,
	authorization_rule_type, 
	authorization_rule_name,
	authorization_level, 
	created_by, 
	created_at, 
	changed_by,
	changed_at, 
	current_financial_approval_authorization_rule_version_id)
	VALUES (
		2, 
		1,
		'G',
		'GCRV rule 1',
		'I',
		1,
		current_date,
		1,
		current_date,
		null);

INSERT INTO public.dfa_financial_approval_authorization_rule_version(
	financial_approval_authorization_rule_version_id,
	financial_approval_authorization_rule_id,
	created_by,
	created_at, 
	changed_by, 
	changed_at,
	description)
	VALUES (
		21,
		2,
		1,
		current_date,
		1,
		current_date,
		'Test GCRV rule');

update dfa_financial_approval_authorization_rule set current_financial_approval_authorization_rule_version_id=21 where financial_approval_authorization_rule_id=2;

INSERT INTO public.dfa_financial_approval_authorization_rule_market_restriction(
	financial_approval_authorization_rule_market_restriction_id,
	financial_approval_authorization_rule_version_id, 
	market_id)
	VALUES (2101, 21, 2);
INSERT INTO public.dfa_financial_approval_authorization_rule_market_restriction(
	financial_approval_authorization_rule_market_restriction_id,
	financial_approval_authorization_rule_version_id, 
	market_id)
	VALUES (2102, 21, 3);	
INSERT INTO public.dfa_financial_approval_authorization_rule_market_restriction(
	financial_approval_authorization_rule_market_restriction_id,
	financial_approval_authorization_rule_version_id, 
	market_id)
	VALUES (2103, 21, 10);	


INSERT INTO public.dfa_financial_approval_authorization_rule_mandant_restrict(
	financial_approval_authorization_rule_mandant_restriction_id,
	financial_approval_authorization_rule_version_id,
	mandant_id,
	car_utilization_type,
	is_obsolete,
	conflict_authorization_rule_mandant_restriction_id)
	VALUES (2101, 21, 1, 'P', false, null);	
INSERT INTO public.dfa_financial_approval_authorization_rule_restriction(
	financial_approval_authorization_rule_restriction_id,
	financial_approval_authorization_rule_version_id,
	financial_approval_authorization_rule_mandant_restriction_id,
	restriction_type,
	operator, 
	integer_value,
	decimal_value,
	string_value,
	logical_value)
	VALUES (21011, null, 2101, 'M', 'IC', null, null, 'Boxer', null);


INSERT INTO public.dfa_financial_approval_authorization_rule_mandant_restrict(
	financial_approval_authorization_rule_mandant_restriction_id,
	financial_approval_authorization_rule_version_id,
	mandant_id,
	car_utilization_type,
	is_obsolete,
	conflict_authorization_rule_mandant_restriction_id)
	VALUES (2102, 21, 2, 'C', false, null);		
INSERT INTO public.dfa_financial_approval_authorization_rule_restriction(
	financial_approval_authorization_rule_restriction_id,
	financial_approval_authorization_rule_version_id,
	financial_approval_authorization_rule_mandant_restriction_id,
	restriction_type,
	operator, 
	integer_value,
	decimal_value,
	string_value,
	logical_value)
	VALUES (21021, null, 2102, 'M', 'EC', null, null, 'AMI', null);

INSERT INTO public.dfa_financial_approval_authorization_rule_mandant_restrict(
	financial_approval_authorization_rule_mandant_restriction_id,
	financial_approval_authorization_rule_version_id,
	mandant_id,
	car_utilization_type,
	is_obsolete,
	conflict_authorization_rule_mandant_restriction_id)
	VALUES (2103, 21, 1, 'C', false, null);		
	

/* BUYBACK */

INSERT INTO public.dfa_financial_approval_authorization_rule(
	financial_approval_authorization_rule_id,
	financial_approval_deal_type_id,
	authorization_rule_type, 
	authorization_rule_name,
	authorization_level, 
	created_by, 
	created_at, 
	changed_by,
	changed_at, 
	current_financial_approval_authorization_rule_version_id)
	VALUES (
		3, 
		1,
		'B',
		'Buyback rule 1',
		'I',
		1,
		current_date,
		1,
		current_date,
		null);

INSERT INTO public.dfa_financial_approval_authorization_rule_version(
	financial_approval_authorization_rule_version_id,
	financial_approval_authorization_rule_id,
	created_by,
	created_at, 
	changed_by, 
	changed_at,
	description)
	VALUES (
		31,
		3,
		1,
		current_date,
		1,
		current_date,
		'Test Buyback rule');
update dfa_financial_approval_authorization_rule set current_financial_approval_authorization_rule_version_id=31 where financial_approval_authorization_rule_id=3;

INSERT INTO public.dfa_financial_approval_authorization_rule_market_restriction(
	financial_approval_authorization_rule_market_restriction_id,
	financial_approval_authorization_rule_version_id, 
	market_id)
	VALUES (3101, 31, 2);
INSERT INTO public.dfa_financial_approval_authorization_rule_market_restriction(
	financial_approval_authorization_rule_market_restriction_id,
	financial_approval_authorization_rule_version_id, 
	market_id)
	VALUES (3103, 31, 10);	

INSERT INTO public.dfa_financial_approval_authorization_rule_restriction(
	financial_approval_authorization_rule_restriction_id,
	financial_approval_authorization_rule_version_id,
	financial_approval_authorization_rule_mandant_restriction_id,
	restriction_type,
	operator, 
	integer_value,
	decimal_value,
	string_value,
	logical_value)
	VALUES (3101, 31, null, 'BB', 'EQ', null, null, null, true);
INSERT INTO public.dfa_financial_approval_authorization_rule_restriction(
	financial_approval_authorization_rule_restriction_id,
	financial_approval_authorization_rule_version_id,
	financial_approval_authorization_rule_mandant_restriction_id,
	restriction_type,
	operator, 
	integer_value,
	decimal_value,
	string_value,
	logical_value)
	VALUES (3102, 31, null, 'IV', 'GT', 20, null, null, null);	

INSERT INTO public.dfa_financial_approval_authorization_rule_mandant_restrict(
	financial_approval_authorization_rule_mandant_restriction_id,
	financial_approval_authorization_rule_version_id,
	mandant_id,
	car_utilization_type,
	is_obsolete,
	conflict_authorization_rule_mandant_restriction_id)
	VALUES (3101, 31, 1, 'C', false, null);	
INSERT INTO public.dfa_financial_approval_authorization_rule_mandant_restrict(
	financial_approval_authorization_rule_mandant_restriction_id,
	financial_approval_authorization_rule_version_id,
	mandant_id,
	car_utilization_type,
	is_obsolete,
	conflict_authorization_rule_mandant_restriction_id)
	VALUES (3102, 31, 2, 'C', false, null);	
INSERT INTO public.dfa_financial_approval_authorization_rule_mandant_restrict(
	financial_approval_authorization_rule_mandant_restriction_id,
	financial_approval_authorization_rule_version_id,
	mandant_id,
	car_utilization_type,
	is_obsolete,
	conflict_authorization_rule_mandant_restriction_id)
	VALUES (3103, 31, 3, 'P', false, null);		


/* Obosolete volume rule */

INSERT INTO public.dfa_financial_approval_authorization_rule(
	financial_approval_authorization_rule_id,
	financial_approval_deal_type_id,
	authorization_rule_type, 
	authorization_rule_name,
	authorization_level, 
	created_by, 
	created_at, 
	changed_by,
	changed_at, 
	current_financial_approval_authorization_rule_version_id)
	VALUES (
		4, 
		1,
		'V',
		'Obosolete volume rule',
		'I',
		1,
		current_date,
		1,
		current_date,
		null);
		
INSERT INTO public.dfa_financial_approval_authorization_rule_version(
	financial_approval_authorization_rule_version_id,
	financial_approval_authorization_rule_id,
	created_by,
	created_at, 
	changed_by, 
	changed_at,
	description)
	VALUES (
		41,
		1,
		1,
		current_date,
		1,
		current_date,
		'Obosolete rule');

update dfa_financial_approval_authorization_rule set current_financial_approval_authorization_rule_version_id=41 where financial_approval_authorization_rule_id=4;
INSERT INTO public.dfa_financial_approval_authorization_rule_market_restriction(
	financial_approval_authorization_rule_market_restriction_id,
	financial_approval_authorization_rule_version_id, 
	market_id)
	VALUES (4101, 41, 2);
	
INSERT INTO public.dfa_financial_approval_authorization_rule_mandant_restrict(
	financial_approval_authorization_rule_mandant_restriction_id,
	financial_approval_authorization_rule_version_id,
	mandant_id,
	car_utilization_type,
	is_obsolete,
	conflict_authorization_rule_mandant_restriction_id)
	VALUES (4101, 41, 1, 'P', true, 1101);		
INSERT INTO public.dfa_financial_approval_authorization_rule_restriction(
	financial_approval_authorization_rule_restriction_id,
	financial_approval_authorization_rule_version_id,
	financial_approval_authorization_rule_mandant_restriction_id,
	restriction_type,
	operator, 
	integer_value,
	decimal_value,
	string_value,
	logical_value)
	VALUES (41011, null, 4101, 'V', 'LE', 90, null, null, null);	

commit;

