/*
  Deletion of the mandants Chrysler (9), Dodge (11)

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

DELETE FROM dsy_user_role_market_mandant_restriction where mandant_id in (9, 11);
DELETE FROM dsy_user_role where mandant_id in (9, 11);
DELETE FROM dsy_user_session where mandant_id in (9, 11);
DELETE FROM dsy_external_system_log where mandant_id in (9, 11);

DELETE FROM dfa_financial_approval_authorization_rule_restriction
WHERE financial_approval_authorization_rule_mandant_restriction_id in (
  select financial_approval_authorization_rule_mandant_restriction_id from dfa_financial_approval_authorization_rule_mandant_restrict where mandant_id in (9, 11));
DELETE FROM dfa_financial_approval_authorization_rule_mandant_restrict where mandant_id in (9, 11);

DELETE FROM dfa_financial_approval_email_notification where mandant_id in (9, 11);


delete from dfa_financial_approval_car_segment_relation
where financial_approval_id in (
  select fa.financial_approval_id
  from dfa_financial_approval fa
	   join lsy_market_mandant mm on (mm.market_mandant_id = fa.market_mandant_id)
  where mm.mandant_id in (9, 11)	
);

delete from dfa_financial_approval_document
where financial_approval_id in (
  select fa.financial_approval_id
  from dfa_financial_approval fa
	   join lsy_market_mandant mm on (mm.market_mandant_id = fa.market_mandant_id)
  where mm.mandant_id in (9, 11)	
);

delete from dfa_financial_approval_authorization
where financial_approval_authorization_ranking_group_id in (
  select faarg.financial_approval_authorization_ranking_group_id
  from dfa_financial_approval fa
	   join dfa_financial_approval_authorization_ranking_group faarg on (faarg.financial_approval_id = fa.financial_approval_id) 
	   join lsy_market_mandant mm on (mm.market_mandant_id = fa.market_mandant_id)
  where mm.mandant_id in (9, 11)
);

delete from dfa_financial_approval_authorization_ranking_group
where financial_approval_id in (
  select fa.financial_approval_id
  from dfa_financial_approval fa
	   join lsy_market_mandant mm on (mm.market_mandant_id = fa.market_mandant_id)
  where mm.mandant_id in (9, 11)	
);


delete from dfa_financial_approval_request_authorization_group
where financial_approval_request_id in (
  select far.financial_approval_request_id
  from dfa_financial_approval fa
	   join dfa_financial_approval_request far on (far.financial_approval_id = fa.financial_approval_id)
	   join lsy_market_mandant mm on (mm.market_mandant_id = fa.market_mandant_id)
  where mm.mandant_id in (9, 11)	
);

delete from dfa_financial_approval_request_message_document
where financial_approval_request_message_id in (
  select farm.financial_approval_request_message_id
  from dfa_financial_approval fa
	   join dfa_financial_approval_request far on (far.financial_approval_id = fa.financial_approval_id)
	   join dfa_financial_approval_request_message farm on (farm.financial_approval_request_id = far.financial_approval_request_id)
	   join lsy_market_mandant mm on (mm.market_mandant_id = fa.market_mandant_id)
  where mm.mandant_id in (9, 11)	
);

delete from dfa_financial_approval_request_message
where financial_approval_request_id in (
  select far.financial_approval_request_id
  from dfa_financial_approval fa
	   join dfa_financial_approval_request far on (far.financial_approval_id = fa.financial_approval_id)
	   join lsy_market_mandant mm on (mm.market_mandant_id = fa.market_mandant_id)
  where mm.mandant_id in (9, 11)	
);

delete from dfa_financial_approval_request
where financial_approval_id in (
  select fa.financial_approval_id
  from dfa_financial_approval fa
	   join lsy_market_mandant mm on (mm.market_mandant_id = fa.market_mandant_id)
  where mm.mandant_id in (9, 11)	
);

delete from dfa_financial_approval_notification
where financial_approval_id in (
  select fa.financial_approval_id
  from dfa_financial_approval fa
	   join lsy_market_mandant mm on (mm.market_mandant_id = fa.market_mandant_id)
  where mm.mandant_id in (9, 11)	
);

delete from dfa_financial_approval_authorization_rule_relation
where financial_approval_id in (
  select fa.financial_approval_id
  from dfa_financial_approval fa
	   join lsy_market_mandant mm on (mm.market_mandant_id = fa.market_mandant_id)
  where mm.mandant_id in (9, 11)	
);

delete from dfa_financial_approval where market_mandant_id in (select market_mandant_id from lsy_market_mandant where mandant_id in (9, 11));


update dfa_financial_approval_type set current_financial_approval_type_version_id = null where market_mandant_id in (select market_mandant_id from lsy_market_mandant where mandant_id in (9, 11));


delete from dfa_financial_approval_type_authorization_restriction
where financial_approval_type_authorization_id in (
  select fata.financial_approval_type_authorization_id
  from dfa_financial_approval_type fat
	   join dfa_financial_approval_type_version fatv on (fatv.financial_approval_type_id = fat.financial_approval_type_id)
	   join dfa_financial_approval_type_authorization fata on (fata.financial_approval_type_version_id = fatv.financial_approval_type_version_id)
	   join lsy_market_mandant mm on (mm.market_mandant_id = fat.market_mandant_id)
  where mm.mandant_id in (9, 11)	
);

delete from dfa_financial_approval_type_authorization_market_restriction
where financial_approval_type_authorization_id in (
  select fata.financial_approval_type_authorization_id
  from dfa_financial_approval_type fat
	   join dfa_financial_approval_type_version fatv on (fatv.financial_approval_type_id = fat.financial_approval_type_id)
	   join dfa_financial_approval_type_authorization fata on (fata.financial_approval_type_version_id = fatv.financial_approval_type_version_id)
	   join lsy_market_mandant mm on (mm.market_mandant_id = fat.market_mandant_id)
  where mm.mandant_id in (9, 11)	
);


delete from dfa_financial_approval_type_authorization
where financial_approval_type_version_id in (
  select fatv.financial_approval_type_version_id
  from dfa_financial_approval_type fat
	   join dfa_financial_approval_type_version fatv on (fatv.financial_approval_type_id = fat.financial_approval_type_id)
	   join lsy_market_mandant mm on (mm.market_mandant_id = fat.market_mandant_id)
  where mm.mandant_id in (9, 11)	
);

delete from dfa_financial_approval_type_authorization_trn
where financial_approval_type_version_id in (
  select fatv.financial_approval_type_version_id
  from dfa_financial_approval_type fat
	   join dfa_financial_approval_type_version fatv on (fatv.financial_approval_type_id = fat.financial_approval_type_id)
	   join lsy_market_mandant mm on (mm.market_mandant_id = fat.market_mandant_id)
  where mm.mandant_id in (9, 11)	
);


delete from dfa_financial_approval_type_version
where financial_approval_type_id in (
  select fat.financial_approval_type_id
  from dfa_financial_approval_type fat
	   join lsy_market_mandant mm on (mm.market_mandant_id = fat.market_mandant_id)
  where mm.mandant_id in (9, 11)	
);

delete from dfa_financial_approval_type_customer_category
where financial_approval_type_id in (
  select fat.financial_approval_type_id
  from dfa_financial_approval_type fat
	   join lsy_market_mandant mm on (mm.market_mandant_id = fat.market_mandant_id)
  where mm.mandant_id in (9, 11)	
);

delete from dfa_financial_approval_type where market_mandant_id in (select market_mandant_id from lsy_market_mandant where mandant_id in (9, 11));

delete from dfa_financial_approval_number_sequence where market_mandant_id in (select market_mandant_id from lsy_market_mandant where mandant_id in (9, 11));

delete from dsy_system_configuration where market_mandant_id in (select market_mandant_id from lsy_market_mandant where mandant_id in (9, 11));
delete from lsy_external_system_configuration where market_mandant_id in (select market_mandant_id from lsy_market_mandant where mandant_id in (9, 11));

delete from lsy_market_mandant where mandant_id in (9, 11);
delete from lsy_mandant where mandant_id in (9, 11);

commit;




