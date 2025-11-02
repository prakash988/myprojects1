/*
  Update FA test data

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dfa_financial_approval_document 
set financial_approval_document_type_id = (select financial_approval_document_type_id from dfa_financial_approval_document_type where is_deal_sheet = true);

commit;
