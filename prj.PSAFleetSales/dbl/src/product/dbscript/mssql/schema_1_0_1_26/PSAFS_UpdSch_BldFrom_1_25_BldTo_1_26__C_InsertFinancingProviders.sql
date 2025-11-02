/*
  Inserts sales targets

  (c) 2014 Baader Computer, Roman Kunovsky

*/

begin transaction
go

insert into lsy_financing_provider (
  financing_provider_id,
  financing_provider_name,
  mandant_id
)
values (
  1020,
  'VW Leasing',
  2
)
go

commit
go
