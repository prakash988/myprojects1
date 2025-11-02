/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dfa_financial_approval_document_type ADD is_deal_sheet Boolean;

begin transaction;

update dfa_financial_approval_document_type
set is_deal_sheet = false;

commit;

ALTER TABLE dfa_financial_approval_document_type ALTER COLUMN is_deal_sheet SET NOT NULL;


begin transaction;

update dfa_financial_approval_document_type
set is_deal_sheet = true
where document_type_name = 'dealsheet';

insert into dfa_financial_approval_document_type (
  financial_approval_document_type_id,
  document_type_name,
  is_deal_sheet	
)
select 
  1000,
  'dealsheet',
  true	
where not exists (select 1 from dfa_financial_approval_document_type where is_deal_sheet = true);

commit;



ALTER TABLE dfa_financial_approval_document ADD origin_type Character(1) 
        CONSTRAINT financial_approval_document_origin_type_check CHECK (origin_type in ('U', 'P'));

begin transaction;

update dfa_financial_approval_document 
set origin_type = 'U';

commit;
		
ALTER TABLE dfa_financial_approval_document ALTER COLUMN origin_type SET NOT NULL; 

