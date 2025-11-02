/*
  Inserts new car model / car model set test data

  (c) 2019 Baader Computer, Roman Kunovsky

*/

begin transaction
go

insert into esy_external_bank_product (
  external_bank_product_id,
  mandant_id,
  bank_product_number,
  bank_product_code,
  bank_product_name,
  campaign_name,
  dealer_number,
  customer_contract_usage_types,
  vin,
  request_date,
  amount,
  invoice_date,
  update_enabled,
  deleted,
  bank_product_deletion_type,
  create_date,
  create_user_id,
  change_date,
  change_user_id
)
values (
  1,
  1,
  2188470,
  '001140D',
  'PSA RETAIL GMBH, NL HAMBURG',
  null,
  196601,
  null,
 'VF30U5FVACS274828',
  '2020-02-03 14:00:00.000',
  0,
  '2020-02-03 14:00:00.000',
  1,
  0,
  null,
  '2020-02-03 14:00:00.000',
  1,
  '2020-02-03 14:00:00.000',
  1
);


insert into esy_external_bank_product (
  external_bank_product_id,
  mandant_id,
  bank_product_number,
  bank_product_code,
  bank_product_name,
  campaign_name,
  dealer_number,
  customer_contract_usage_types,
  vin,
  request_date,
  amount,
  invoice_date,
  update_enabled,
  deleted,
  bank_product_deletion_type,
  create_date,
  create_user_id,
  change_date,
  change_user_id
)
values (
  2,
  1,
  2197159,
  '486401W',
  'PSA RETAIL GMBH, NL MUENCHEN',
  null,
  137703,
  null,
  'VF3CU9HD8DY054487',
  '2020-02-03 14:00:00.000',
  0,
  '2020-02-03 14:00:00.000',
  1,
  0,
  null,
  '2020-02-03 14:00:00.000',
  1,
  '2020-02-03 14:00:00.000',
  1
);

insert into esy_external_bank_product (
  external_bank_product_id,
  mandant_id,
  bank_product_number,
  bank_product_code,
  bank_product_name,
  campaign_name,
  dealer_number,
  customer_contract_usage_types,
  vin,
  request_date,
  amount,
  invoice_date,
  update_enabled,
  deleted,
  bank_product_deletion_type,
  create_date,
  create_user_id,
  change_date,
  change_user_id
)
values (
  3,
  1,
  2251633,
  '002140D',
  'PSA RETAIL GMBH, NL HAMBURG',
  null,
  195601,
  null,
 'VF30U5FVACS374828',
  '2020-02-03 14:00:00.000',
  0,
  '2020-02-03 14:00:00.000',
  1,
  0,
  null,
  '2020-02-03 14:00:00.000',
  1,
  '2020-02-03 14:00:00.000',
  1
);

insert into esy_external_bank_product (
  external_bank_product_id,
  mandant_id,
  bank_product_number,
  bank_product_code,
  bank_product_name,
  campaign_name,
  dealer_number,
  customer_contract_usage_types,
  vin,
  request_date,
  amount,
  invoice_date,
  update_enabled,
  deleted,
  bank_product_deletion_type,
  create_date,
  create_user_id,
  change_date,
  change_user_id
)
values (
  4,
  1,
  2251599,
  '003140D',
  'PSA RETAIL GMBH, NL HAMBURG',
  null,
  196501,
  null,
 'VF30U5FVACS274428',
  '2020-02-03 14:00:00.000',
  0,
  '2020-02-03 14:00:00.000',
  1,
  0,
  null,
  '2020-02-03 14:00:00.000',
  1,
  '2020-02-03 14:00:00.000',
  1
);

commit;
go

