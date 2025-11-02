/*
  Inserts Arcad test data

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into dcu_customer_rrdi_number(
  customer_rrdi_number_id,
  customer_id,
  market_mandant_id,
  rrdi_number,
  active,
  created_by,
  created_at,
  deactivated_by,
  deactivated_at
)
values (
  501,
  5,
  21,
  '668278B',
  true,
  1,
  '2020-01-01 00:00:00.000',
  null,
  null
);

commit;