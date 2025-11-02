/*
  Inserts the sub sub channel test data

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into dpr_sub_sub_channel (
  sub_sub_channel_id,
  market_mandant_id,
  sub_sub_channel_code,
  sub_sub_channel_name,
  valid_since,
  valid_until,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  11,
  201,
  '01',
  'SSC 01',
  '2020-01-01 00:00:00.000',	
  '2099-12-31 23:59:59.999',
  1,
  '2023-04-24 20:10:00.000',	
  1,
  '2023-04-24 20:10:00.000'
);

insert into dpr_sub_sub_channel (
  sub_sub_channel_id,
  market_mandant_id,
  sub_sub_channel_code,
  sub_sub_channel_name,
  valid_since,
  valid_until,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  12,
  201,
  '02',
  'SSC 02',
  '2020-01-01 00:00:00.000',	
  '2099-12-31 23:59:59.999',
  1,
  '2023-04-24 20:10:00.000',	
  1,
  '2023-04-24 20:10:00.000'
);



insert into dpr_sub_sub_channel (
  sub_sub_channel_id,
  market_mandant_id,
  sub_sub_channel_code,
  sub_sub_channel_name,
  valid_since,
  valid_until,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  21,
  202,
  '01',
  'SSC 01',
  '2020-01-01 00:00:00.000',	
  '2099-12-31 23:59:59.999',
  1,
  '2023-04-24 20:10:00.000',	
  1,
  '2023-04-24 20:10:00.000'
);

insert into dpr_sub_sub_channel (
  sub_sub_channel_id,
  market_mandant_id,
  sub_sub_channel_code,
  sub_sub_channel_name,
  valid_since,
  valid_until,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  22,
  202,
  '02',
  'SSC 02',
  '2020-01-01 00:00:00.000',	
  '2099-12-31 23:59:59.999',
  1,
  '2023-04-24 20:10:00.000',	
  1,
  '2023-04-24 20:10:00.000'
);

commit;
