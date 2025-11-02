/*
  Inserts the financing providers

  (c) 2019 Baader Computer, Roman Kunovsky

*/

begin transaction
go


insert into lsy_financing_provider (
  financing_provider_id,
  mandant_id,
  financing_provider_context,
  financing_provider_name
)
values (
  716,
  1,
  'A',
  'Sonstige'
);

insert into lsy_financing_provider (
  financing_provider_id,
  mandant_id,
  financing_provider_context,
  financing_provider_name
)
values (
  1716,
  2,
  'A',
  'Sonstige'
);

insert into lsy_financing_provider (
  financing_provider_id,
  mandant_id,
  financing_provider_context,
  financing_provider_name
)
values (
  2716,
  3,
  'A',
  'Sonstige'
);


commit
go


