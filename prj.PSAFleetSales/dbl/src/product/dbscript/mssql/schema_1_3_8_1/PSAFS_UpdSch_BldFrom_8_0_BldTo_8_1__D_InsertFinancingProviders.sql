/*
  Inserts financing providers

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction
go


insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  financing_provider_context,
  mandant_id
)
values (
  717,
  'ALD Lease Finanz GmbH/BDK',
  'A',
  1
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  financing_provider_context,
  mandant_id
)
values (
  718,
  'akf Servicelease GmbH & Co KG',
  'A',
  1
);


insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  financing_provider_context,
  mandant_id
)
values (
  1717,
  'ALD Lease Finanz GmbH/BDK',
  'A',
  2
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  financing_provider_context,
  mandant_id
)
values (
  1718,
  'akf Servicelease GmbH & Co KG',
  'A',
  2
);


insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  financing_provider_context,
  mandant_id
)
values (
  2717,
  'ALD Lease Finanz GmbH/BDK',
  'A',
  3
);

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  financing_provider_context,
  mandant_id
)
values (
  2718,
  'akf Servicelease GmbH & Co KG',
  'A',
  3
);


commit
go