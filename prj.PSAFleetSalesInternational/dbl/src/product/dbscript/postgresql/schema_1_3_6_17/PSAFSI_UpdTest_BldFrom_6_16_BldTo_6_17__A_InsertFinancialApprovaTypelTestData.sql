/*
  Inserts the financial approval data

  (c) 2022 Baader Computer, Simon Kohout

*/

begin transaction;
INSERT INTO dfa_financial_approval_type(
	financial_approval_type_id,
	financial_approval_type_name,
	market_mandant_id,
	financial_approval_type_code,
	car_utilization_type,
	created_by,
	created_at,
	changed_by,
	changed_at, 
	current_financial_approval_type_version_id)
	VALUES (
		1,
		'Test approval type',
		 11,
		'FATINT01',
		'A', 
		1,
		current_date,
		1,
		current_date,
		null);

INSERT INTO public.dfa_financial_approval_type_customer_category(
	financial_approval_type_customer_category_id,
	financial_approval_type_id,
	financial_approval_customer_category_id)
	VALUES (11, 1, 1);

INSERT INTO public.dfa_financial_approval_type_version(
	financial_approval_type_version_id, 
	financial_approval_type_id,
	original_financial_approval_type_version_id,
	created_by,
	created_at,
	changed_by,
	changed_at, 
	is_obsolete)
	VALUES (
		11,
		1,
		null,
		1,
		current_date,
		1,
		current_date,
		false);		

update dfa_financial_approval_type set current_financial_approval_type_version_id=11 where financial_approval_type_id=1;

/* National */

INSERT INTO public.dfa_financial_approval_type_authorization(
	financial_approval_type_authorization_id, 
	financial_approval_type_version_id,
	financial_approval_authorization_group_id,
	ranking,
	authorization_level,
	authorization_type,
	is_buyback,
	is_f2m,
	is_mandatory,
	sort_order)
	VALUES (1101, 11, 1, 1, 'N', 'V', false, false, true, 1);
	
INSERT INTO public.dfa_financial_approval_type_authorization(
	financial_approval_type_authorization_id, 
	financial_approval_type_version_id,
	financial_approval_authorization_group_id,
	ranking,
	authorization_level,
	authorization_type,
	is_buyback,
	is_f2m,
	is_mandatory,
	sort_order)
	VALUES (1102, 11, 2, 1, 'N', 'V', false, true, false, 2);	
	
INSERT INTO public.dfa_financial_approval_type_authorization(
	financial_approval_type_authorization_id, 
	financial_approval_type_version_id,
	financial_approval_authorization_group_id,
	ranking,
	authorization_level,
	authorization_type,
	is_buyback,
	is_f2m,
	is_mandatory,
	sort_order)
	VALUES (1103, 11, 6, 1, 'N', 'O', true, false, false, 3);		

INSERT INTO public.dfa_financial_approval_type_authorization_volume_restriction(
	financial_approval_type_authorization_volume_restriction_id,
	financial_approval_type_authorization_id,
	financial_approval_type_authorization_trn_id,
	market_id,
	threshold)
	VALUES (11011, 1101, null, 2, 2);
INSERT INTO public.dfa_financial_approval_type_authorization_volume_restriction(
	financial_approval_type_authorization_volume_restriction_id,
	financial_approval_type_authorization_id,
	financial_approval_type_authorization_trn_id,
	market_id,
	threshold)
	VALUES (11012, 1101, null, 6, 50);	
INSERT INTO public.dfa_financial_approval_type_authorization_volume_restriction(
	financial_approval_type_authorization_volume_restriction_id,
	financial_approval_type_authorization_id,
	financial_approval_type_authorization_trn_id,
	market_id,
	threshold)
	VALUES (11013, 1101, null, 10, 100);
INSERT INTO public.dfa_financial_approval_type_authorization_volume_restriction(
	financial_approval_type_authorization_volume_restriction_id,
	financial_approval_type_authorization_id,
	financial_approval_type_authorization_trn_id,
	market_id,
	threshold)
	VALUES (11014, 1101, null, null, 200);		

/* International */

INSERT INTO public.dfa_financial_approval_type_authorization(
	financial_approval_type_authorization_id, 
	financial_approval_type_version_id,
	financial_approval_authorization_group_id,
	ranking,
	authorization_level,
	authorization_type,
	is_buyback,
	is_f2m,
	is_mandatory,
	sort_order)
	VALUES (1104, 11, 22, 2, 'I', 'V', false, true, true, 4);
INSERT INTO public.dfa_financial_approval_type_authorization(
	financial_approval_type_authorization_id, 
	financial_approval_type_version_id,
	financial_approval_authorization_group_id,
	ranking,
	authorization_level,
	authorization_type,
	is_buyback,
	is_f2m,
	is_mandatory,
	sort_order)
	VALUES (1105, 11, 27, 2, 'I', 'V', false, false, true, 5);	
INSERT INTO public.dfa_financial_approval_type_authorization(
	financial_approval_type_authorization_id, 
	financial_approval_type_version_id,
	financial_approval_authorization_group_id,
	ranking,
	authorization_level,
	authorization_type,
	is_buyback,
	is_f2m,
	is_mandatory,
	sort_order)
	VALUES (1106, 11, 26, 2, 'I', 'V', false, false, true, 7);		

INSERT INTO public.dfa_financial_approval_type_authorization_market_restriction(
	financial_approval_type_authorization_market_restriction_id,
	financial_approval_type_authorization_id,
	financial_approval_type_authorization_trn_id,
	market_id,
	included)
	VALUES (11051, 1105, null, 2, true);
INSERT INTO public.dfa_financial_approval_type_authorization_market_restriction(
	financial_approval_type_authorization_market_restriction_id,
	financial_approval_type_authorization_id,
	financial_approval_type_authorization_trn_id,
	market_id,
	included)
	VALUES (11052, 1105, null, 10, true);
	
INSERT INTO public.dfa_financial_approval_type_authorization_market_restriction(
	financial_approval_type_authorization_market_restriction_id,
	financial_approval_type_authorization_id,
	financial_approval_type_authorization_trn_id,
	market_id,
	included)
	VALUES (11061, 1106, null, 2, false);	

/* Brand X */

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
		1, 
		1,
		'V',
		'Volume rule 1',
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
		11,
		1,
		1,
		current_date,
		1,
		current_date,
		'Test rule');

update dfa_financial_approval_authorization_rule set current_financial_approval_authorization_rule_version_id=11 where financial_approval_authorization_rule_id=1;

INSERT INTO public.dfa_financial_approval_authorization_rule_market_restriction(
	financial_approval_authorization_rule_market_restriction_id,
	financial_approval_authorization_rule_version_id, 
	market_id)
	VALUES (1101, 11, 2);
INSERT INTO public.dfa_financial_approval_authorization_rule_market_restriction(
	financial_approval_authorization_rule_market_restriction_id,
	financial_approval_authorization_rule_version_id, 
	market_id)
	VALUES (1102, 11, 3);	
INSERT INTO public.dfa_financial_approval_authorization_rule_market_restriction(
	financial_approval_authorization_rule_market_restriction_id,
	financial_approval_authorization_rule_version_id, 
	market_id)
	VALUES (1103, 11, 6);
INSERT INTO public.dfa_financial_approval_authorization_rule_market_restriction(
	financial_approval_authorization_rule_market_restriction_id,
	financial_approval_authorization_rule_version_id, 
	market_id)
	VALUES (1104, 11, 10);	
	
INSERT INTO public.dfa_financial_approval_authorization_rule_mandant_restrict(
	financial_approval_authorization_rule_mandant_restriction_id,
	financial_approval_authorization_rule_version_id,
	mandant_id,
	car_utilization_type,
	is_obsolete,
	conflict_authorization_rule_mandant_restriction_id)
	VALUES (1101, 11, 1, 'P', false, null);		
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
	VALUES (11011, null, 1101, 'V', 'LE', 100, null, null, null);

INSERT INTO public.dfa_financial_approval_authorization_rule_mandant_restrict(
	financial_approval_authorization_rule_mandant_restriction_id,
	financial_approval_authorization_rule_version_id,
	mandant_id,
	car_utilization_type,
	is_obsolete,
	conflict_authorization_rule_mandant_restriction_id)
	VALUES (1102, 11, 1, 'C', false, null);	
	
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
	VALUES (11021, null, 1102, 'V', 'LE', 10, null, null, null);	

commit;	

