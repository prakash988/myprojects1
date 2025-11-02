/*
  Update FA test data

  (c) 2022 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into dre_resource_data (
  resource_data_id,
  bin_resource_data,
  text_resource_data,
  resource_data_format_type,
  data_size,
  stored_data_size
)
values (
  11,
  null,
  null,
  'B',
  0,
  0
);

insert into dre_document (
   document_id,
   name,
   filename,
   comment,
   resource_data_id,
   temporal
)
values (
  11,
  'Financial Approval Deal Sheet #1',
  'dat',
  null,
  11,
  false	
);

insert into dfa_financial_approval_document (
  financial_approval_document_id,
  financial_approval_id,
  financial_approval_document_type_id,
  document_id,	
  created_by,
  created_at	
)
values (
  11,
  1,
  1,
  11,
  1,
  '2022-08-26 11:00:00'	
);

commit;
