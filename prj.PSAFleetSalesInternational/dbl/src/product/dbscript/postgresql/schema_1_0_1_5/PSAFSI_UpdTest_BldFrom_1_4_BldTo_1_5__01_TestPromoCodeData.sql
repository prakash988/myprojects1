/*
  Inserts promo code test data

  (c) 2020 Baader Computer, Roman Kunovsky
*/

begin transaction;

insert into dpr_promo_code_group (
  promo_code_group_id,
  promo_code_group_name,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  1,
  'Promo code group #1',
  1,
  '2020-08-27 15:00:00',
  1,
  '2020-08-27 15:00:00'
);


insert into dpr_promo_code (
  promo_code_id,
  market_id,
  market_mandant_id,
  promo_code_group_id,
  promo_code,
  promo_code_name,
  valid_since,
  valid_until,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  101,
  2,
  21,
  1,
  'AA',
  'Promo code AA',
  '2020-01-01 00:00:00.000',
  '2020-12-31 23:59:59.999',
  1,
  '2020-08-27 15:00:00',
  1,
  '2020-08-27 15:00:00'
);

insert into dpr_promo_code (
  promo_code_id,
  market_id,
  market_mandant_id,
  promo_code_group_id,
  promo_code,
  promo_code_name,
  valid_since,
  valid_until,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  102,
  2,
  22,
  1,
  'AA',
  'Promo code AA',
  '2020-01-01 00:00:00.000',
  '2020-12-31 23:59:59.999',
  1,
  '2020-08-27 15:00:00',
  1,
  '2020-08-27 15:00:00'
);

insert into dpr_promo_code (
  promo_code_id,
  market_id,
  market_mandant_id,
  promo_code_group_id,
  promo_code,
  promo_code_name,
  valid_since,
  valid_until,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  103,
  2,
  null,
  null,
  'BB',
  'Central promo code BB',
  '2020-01-01 00:00:00.000',
  '2020-12-31 23:59:59.999',
  1,
  '2020-08-27 15:00:00',
  1,
  '2020-08-27 15:00:00'
);


commit;

