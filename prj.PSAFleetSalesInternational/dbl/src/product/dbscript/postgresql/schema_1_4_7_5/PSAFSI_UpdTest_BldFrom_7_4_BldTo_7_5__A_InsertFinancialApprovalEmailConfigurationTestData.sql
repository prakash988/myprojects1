/*
  Inserts Netherlands "market" 

  (c) 2022 Baader Computer, Marketa Jarkovska

*/


begin transaction;

insert into dfa_financial_approval_email_configuration (
	financial_approval_email_configuration_id,
	financial_approval_email_type,
	market_id,
	language_id,
	subject,
	body,
	created_by,
	created_at,
	changed_by,
	changed_at
)
values (
	1,
	'FANV',
	2,
	22,
	'Subject1',
	'Body1',
	1,
	'2022-09-21 00:00:00.000',	
	1,
	'2022-09-21 00:00:00.000'
);

insert into dfa_financial_approval_email_configuration (
	financial_approval_email_configuration_id,
	financial_approval_email_type,
	market_id,
	language_id,
	subject,
	body,
	created_by,
	created_at,
	changed_by,
	changed_at
)
values (
	2,
	'FAIV',
	2,
	22,
	'Subject2',
	'Body2',
	1,
	'2022-09-21 00:00:00.000',	
	1,
	'2022-09-21 00:00:00.000'
);

insert into dfa_financial_approval_email_configuration (
	financial_approval_email_configuration_id,
	financial_approval_email_type,
	market_id,
	language_id,
	subject,
	body,
	created_by,
	created_at,
	changed_by,
	changed_at
)
values (
	3,
	'FAVA',
	2,
	22,
	'Subject3',
	'Body3',
	1,
	'2022-09-21 00:00:00.000',	
	1,
	'2022-09-21 00:00:00.000'
);

insert into dfa_financial_approval_email_configuration (
	financial_approval_email_configuration_id,
	financial_approval_email_type,
	market_id,
	language_id,
	subject,
	body,
	created_by,
	created_at,
	changed_by,
	changed_at
)
values (
	4,
	'FAC',
	2,
	22,
	'Subject4',
	'Body4',
	1,
	'2022-09-21 00:00:00.000',	
	1,
	'2022-09-21 00:00:00.000'
);

insert into dfa_financial_approval_email_configuration (
	financial_approval_email_configuration_id,
	financial_approval_email_type,
	market_id,
	language_id,
	subject,
	body,
	created_by,
	created_at,
	changed_by,
	changed_at
)
values (
	5,
	'FAA',
	2,
	22,
	'Subject5',
	'Body5',
	1,
	'2022-09-21 00:00:00.000',	
	1,
	'2022-09-21 00:00:00.000'
);

insert into dfa_financial_approval_email_configuration (
	financial_approval_email_configuration_id,
	financial_approval_email_type,
	market_id,
	language_id,
	subject,
	body,
	created_by,
	created_at,
	changed_by,
	changed_at
)
values (
           6,
           'FAR',
           2,
           22,
           'Subject6',
           'Body6',
           1,
           '2022-09-21 00:00:00.000',
           1,
           '2022-09-21 00:00:00.000');

commit;