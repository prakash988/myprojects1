/*
  Alter database objects

  (c) 2020 Baader Computer, Roman Kunovsky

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
  1,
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
  1,
  'Protocol base conditions #1',
  'dat',
  null,
  1,
  false	
);

update dpr_protocol_base_condition
set document_id = 1
where  protocol_base_condition_id = 501;

commit;
