/*
  Inserts test leasers 

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dcu_customer
set last_protocol_id = 101
where customer_id = 1;


insert into dpr_protocol (
  protocol_id,
  customer_id,
  follow_up_protocol_id,
  protocol_code,
  valid_since,
  valid_until,
  protocol_base_condition_id,
  protocol_state,
  protocol_state_changed_by,
  protocol_state_changed_at,
  responsible_user_group,
  new_protocol_not_required,
  is_sent_to_customer,
  is_signed,
  comment,
  internal_comment,
  dealer_access_type,
  is_leaser_mandatory,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  501,
  5,
  null,
  'P-PGE-2020-00002',
  '2020-01-01 00:00:00.000',
  '2020-12-31 23:59:59.999',
  501,
  'B',
  1,
  '2020-10-17 14:45:00.000',
  'O',
  false,
  false,
  false,
  'public comment',
  'internal comment',
  'N',
  false,
  1,
  '2020-10-17 14:45:00.000',
  1,
  '2020-10-17 14:45:00.000'
);

insert into dpr_protocol_promo_code (
  protocol_promo_code_id,
  protocol_id,
  promo_code_id
)
values (
  5011,
  501,
  1002
);

update dcu_customer
set last_protocol_id = 501
where customer_id = 5;


insert into dpr_protocol (
  protocol_id,
  customer_id,
  follow_up_protocol_id,
  protocol_code,
  valid_since,
  valid_until,
  protocol_base_condition_id,
  protocol_state,
  protocol_state_changed_by,
  protocol_state_changed_at,
  responsible_user_group,
  new_protocol_not_required,
  is_sent_to_customer,
  is_signed,
  comment,
  internal_comment,
  dealer_access_type,
  is_leaser_mandatory,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  401,
  4,
  null,
  'P-PGE-2020-00003',
  '2020-01-01 00:00:00.000',
  '2020-12-31 23:59:59.999',
  501,
  'A',
  1,
  '2020-10-17 14:50:00.000',
  null,
  false,
  false,
  false,
  'public comment',
  'internal comment',
  'N',
  true,
  1,
  '2020-10-17 14:50:00.000',
  1,
  '2020-10-17 14:50:00.000'
);

insert into dpr_protocol_promo_code (
  protocol_promo_code_id,
  protocol_id,
  promo_code_id
)
values (
  4011,
  401,
  1001
);

insert into dpr_protocol_promo_code (
  protocol_promo_code_id,
  protocol_id,
  promo_code_id
)
values (
  4012,
  401,
  1002
);

insert into dpr_protocol_leaser (
  protocol_leaser_id,
  protocol_id,
  customer_id,
  valid_since,
  valid_until	
)
values (
  4011,
  401,
  1002,	
  '2020-01-01 00:00:00.000',
  '2020-12-31 23:59:59.999'
);

update dcu_customer
set last_protocol_id = 401
where customer_id = 4;



insert into dpr_protocol (
  protocol_id,
  customer_id,
  follow_up_protocol_id,
  protocol_code,
  valid_since,
  valid_until,
  protocol_base_condition_id,
  protocol_state,
  protocol_state_changed_by,
  protocol_state_changed_at,
  responsible_user_group,
  new_protocol_not_required,
  is_sent_to_customer,
  is_signed,
  comment,
  internal_comment,
  dealer_access_type,
  is_leaser_mandatory,
  created_by,
  created_at,
  changed_by,
  changed_at
)
values (
  10011,
  1001,
  null,
  'P-PGE-2020-00004',
  '2020-01-01 00:00:00.000',
  '2020-12-31 23:59:59.999',
  501,
  'A',
  1,
  '2020-10-17 14:50:00.000',
  null,
  false,
  false,
  false,
  'public comment',
  'internal comment',
  'N',
  true,
  1,
  '2020-10-17 14:50:00.000',
  1,
  '2020-10-17 14:50:00.000'
);

insert into dpr_protocol_promo_code (
  protocol_promo_code_id,
  protocol_id,
  promo_code_id
)
values (
  100111,
  10011,
  1001
);

insert into dpr_protocol_promo_code (
  protocol_promo_code_id,
  protocol_id,
  promo_code_id
)
values (
  100112,
  10011,
  1002
);


update dcu_customer
set last_protocol_id = 10011
where customer_id = 1001;

commit;

