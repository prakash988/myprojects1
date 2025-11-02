/*
  Updates FAW mail configuration 

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dfa_financial_approval_email_configuration
set body = '<p>A fleet proposal requires your opinion / validation. Click on the following link to give your opinion:</p>
{URL}
<p>- If accepted, the document will continue the planned validation circuit. - In case of refusal, a "comments" field will allow you to add the reasons for the refusal or to request additional information Thank you</p>'
where financial_approval_email_configuration_id = 101;

update dfa_financial_approval_email_configuration
set body = '<p>{MANDANT_NAME} {MARKET_NAME} sends you a fleet proposal requiring your opinion / validation. Click on the following link to comment:</p>
{URL}
<p>- If accepted, the document will continue the planned validation circuit. - In case of refusal, a "comments" field will allow you to add the reasons for the refusal or to request additional information Thank you</p>'
where financial_approval_email_configuration_id = 102;

update dfa_financial_approval_email_configuration
set body = '<p>A Fleet proposal for {MARKET_NAME} is under study. Click on the following link for more details.</p>
{URL}'
where financial_approval_email_configuration_id = 103;

update dfa_financial_approval_email_configuration
set body = '<p>The {MARKET_NAME} fleet proposal for the prospect {CUSTOMER_NAME} has been canceled by the applicant. You can consult the request by clicking on the link below.</p>
{URL}
<p>Good reception</p>'
where financial_approval_email_configuration_id = 104;

update dfa_financial_approval_email_configuration 
set body = '<p>Your {CUSTOMER_NAME} fleet proposal has been accepted. Please consult the document by clicking on the link below:</p>
{URL}
<p>Good reception.</p>'
where financial_approval_email_configuration_id = 105;

update dfa_financial_approval_email_configuration 
set body = '<p>Your {CUSTOMER_NAME} fleet proposal has been rejected as is. Please consult the document by clicking on the link below:</p>
{URL}
<p>Please complete the information or modify your request if requested. Good reception.</p>'
where financial_approval_email_configuration_id = 106;

update dfa_financial_approval_email_configuration 
set body = '<p>Additional information is required to be able to process your request. Click on the following link to answer it:</p>
{URL}
<p>The document will then continue the planned validation circuit. Thank you.</p>'
where financial_approval_email_configuration_id = 107;

commit;