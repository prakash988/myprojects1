/*
  Inserts the financial approval data

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into dfa_financial_approval_document_type (
  financial_approval_document_type_id,
  document_type_name	
)
values (
  1,
  'Test document type #1'	
);

insert into dfa_financial_approval_document_type (
  financial_approval_document_type_id,
  document_type_name	
)
values (
  2,
  'Test document type #2'	
);



insert into dfa_financial_approval_request_type (
  financial_approval_request_type_id,
  request_type_name	
)
values (
  1,
  'Test request type #1'	
);

insert into dfa_financial_approval_request_type (
  financial_approval_request_type_id,
  request_type_name	
)
values (
  2,
  'Test request type #2'	
);

insert into dfa_financial_approval_request_type (
  financial_approval_request_type_id,
  request_type_name	
)
values (
  3,
  'Test request type #3'	
);



insert into dfa_financial_approval_type (
  financial_approval_type_id,
  financial_approval_type_name	
)
values (
  1,
  'Test financial approval type #1'	
);


commit;

