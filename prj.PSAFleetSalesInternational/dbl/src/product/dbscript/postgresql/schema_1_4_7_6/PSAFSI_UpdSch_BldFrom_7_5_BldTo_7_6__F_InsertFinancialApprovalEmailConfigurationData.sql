/*
  Inserts FAW mail configuration 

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
	changed_at,
	body_plain_text
)
values (
	101,
	'FANV',
	null,
	25,
	'Fleet proposal for the prospect {CUSTOMER_NAME}',
	'<p>A fleet proposal requires your opinion / validation. Click on the following link to give your opinion:</p>
<a href="{URL}">{URL}</a>
<p>- If accepted, the document will continue the planned validation circuit. - In case of refusal, a "comments" field will allow you to add the reasons for the refusal or to request additional information Thank you</p>',
	500,
	'2022-10-03 00:00:00.000',	
	500,
	'2022-10-03 00:00:00.000',
	'A fleet proposal requires your opinion / validation. Click on the following link to give your opinion:
{URL}
- If accepted, the document will continue the planned validation circuit. - In case of refusal, a "comments" field will allow you to add the reasons for the refusal or to request additional information Thank you'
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
	changed_at,
	body_plain_text
)
values (
	102,
	'FAIV',
	null,
	25,
	'Fleet proposal for the prospect {CUSTOMER_NAME}',
	'<p>{MANDANT_NAME} {MARKET_NAME} sends you a fleet proposal requiring your opinion / validation. Click on the following link to comment:</p>
<a href="{URL}">{URL}</a>
<p>- If accepted, the document will continue the planned validation circuit. - In case of refusal, a "comments" field will allow you to add the reasons for the refusal or to request additional information Thank you</p>',
	500,
	'2022-10-03 00:00:00.000',	
	500,
	'2022-10-03 00:00:00.000',
	'{MANDANT_NAME} {MARKET_NAME} sends you a fleet proposal requiring your opinion / validation. Click on the following link to comment:
{URL}
- If accepted, the document will continue the planned validation circuit. - In case of refusal, a "comments" field will allow you to add the reasons for the refusal or to request additional information Thank you'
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
	changed_at,
	body_plain_text
)
values (
	103,
	'FAVA',
	null,
	25,
	'Notification of a Fleet {MARKET_NAME} proposal for the prospect {CUSTOMER_NAME}',
	'<p>A Fleet proposal for {MARKET_NAME} is under study. Click on the following link for more details.</p>
<a href="{URL}">{URL}</a>',
	500,
	'2022-10-03 00:00:00.000',	
	500,
	'2022-10-03 00:00:00.000',
	'A Fleet proposal for {MARKET_NAME} is under study. Click on the following link for more details.
{URL}'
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
	changed_at,
	body_plain_text
)
values (
	104,
	'FAC',
	null,
	25,
	'Cancellation of the request {MARKET_NAME} - {CUSTOMER_NAME}',
	'<p>The {MARKET_NAME} fleet proposal for the prospect {CUSTOMER_NAME} has been canceled by the applicant. You can consult the request by clicking on the link below.</p>
<a href="{URL}">{URL}</a>
<p>Good reception</p>',
	500,
	'2022-10-03 00:00:00.000',	
	500,
	'2022-10-03 00:00:00.000',
	'The {MARKET_NAME} fleet proposal for the prospect {CUSTOMER_NAME} has been canceled by the applicant. You can consult the request by clicking on the link below.
{URL}
Good reception'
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
	changed_at,
	body_plain_text
)
values (
	105,
	'FAA',
	null,
	25,
	'Prospect {CUSTOMER_NAME} positive response to your Fleet proposal',
	'<p>Your {CUSTOMER_NAME} fleet proposal has been accepted. Please consult the document by clicking on the link below:</p>
<a href="{URL}">{URL}</a>
<p>Good reception.</p>',
	500,
	'2022-10-03 00:00:00.000',	
	500,
	'2022-10-03 00:00:00.000',
	'>Your {CUSTOMER_NAME} fleet proposal has been accepted. Please consult the document by clicking on the link below:
{URL}
Good reception.'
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
	changed_at,
	body_plain_text
)
values (
	106,
	'FAR',
	null,
	25,
	'Negative response to your Fleet proposal for the prospect {CUSTOMER_NAME}',
	'<p>Your {CUSTOMER_NAME} fleet proposal has been rejected as is. Please consult the document by clicking on the link below:</p>
<a href="{URL}">{URL}</a>
<p>Please complete the information or modify your request if requested. Good reception.</p>',
	500,
	'2022-10-03 00:00:00.000',
	500,
	'2022-10-03 00:00:00.000',
	'Your {CUSTOMER_NAME} fleet proposal has been rejected as is. Please consult the document by clicking on the link below:
{URL}
Please complete the information or modify your request if requested. Good reception.');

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
	changed_at,
	body_plain_text
)
values (
	107,
	'FARC',
	null,
	25,
	'Request for additional information for the prospect {CUSTOMER_NAME}',
	'<p>Additional information is required to be able to process your request. Click on the following link to answer it:</p>
<a href="{URL}">{URL}</a>
<p> The document will then continue the planned validation circuit. Thank you.</p>',
	500,
	'2022-10-03 00:00:00.000',
	500,
	'2022-10-03 00:00:00.000',
	'Additional information is required to be able to process your request. Click on the following link to answer it:
{URL}
The document will then continue the planned validation circuit. Thank you.');

commit;