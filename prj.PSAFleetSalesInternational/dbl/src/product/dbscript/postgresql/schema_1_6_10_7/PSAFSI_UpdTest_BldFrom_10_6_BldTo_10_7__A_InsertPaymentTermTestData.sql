/*
  Inserts the payment terms test data

  (c) 2023 Baader Computer, Simon Kohout

*/


begin transaction;

insert into lsy_payment_term_lead_time_type (
  payment_term_lead_time_type_id,
  payment_term_lead_time_type_code,
  payment_term_lead_time_type_name,
  active,
  is_default,
  created_by,
  created_at,	
  changed_by,
  changed_at
)
values (
  11,
  '123',
  'End of month',
  true,
  false,
  500,
  '2023-03-21 00:00:00.000',	
  500,
  '2023-03-21 00:00:00.000'	
);

insert into lsy_payment_term_lead_time_type_restriction (
	payment_term_lead_time_type_restriction_id,
	payment_term_lead_time_type_id,
	market_id)
values(111,11,2);
insert into lsy_payment_term_lead_time_type_restriction (
	payment_term_lead_time_type_restriction_id,
	payment_term_lead_time_type_id,
	market_id)
values(112,11,3);	

insert into lsy_payment_term_lead_time_type (
  payment_term_lead_time_type_id,
  payment_term_lead_time_type_code,
  payment_term_lead_time_type_name,
  active,
  is_default,
  created_by,
  created_at,	
  changed_by,
  changed_at
)
values (
  12,
  '222',
  'First of month',
  true,
  false,
  500,
  '2023-03-21 00:00:00.000',	
  500,
  '2023-03-21 00:00:00.000'	
);

insert into lsy_payment_term_lead_time_type_restriction (
	payment_term_lead_time_type_restriction_id,
	payment_term_lead_time_type_id,
	market_id)
values(121,12,2);

insert into lsy_payment_term_lead_time_type (
  payment_term_lead_time_type_id,
  payment_term_lead_time_type_code,
  payment_term_lead_time_type_name,
  active,
  is_default,
  created_by,
  created_at,	
  changed_by,
  changed_at
)
values (
  13,
  '444',
  'After delivery',
  true,
  false,
  500,
  '2023-03-21 00:00:00.000',	
  500,
  '2023-03-21 00:00:00.000'	
);

insert into lsy_payment_term_lead_time_type_restriction (
	payment_term_lead_time_type_restriction_id,
	payment_term_lead_time_type_id,
	market_id)
values(131,13,3);

insert into lsy_payment_term_lead_time (
  payment_term_lead_time_id,
  payment_term_lead_time_code,
  lead_time_in_days,
  active,
  created_by,
  created_at,	
  changed_by,
  changed_at
)
values (
  1,
  'T15',
  15,
  true,
  500,
  '2023-03-21 00:00:00.000',	
  500,
  '2023-03-21 00:00:00.000'	
);
insert into lsy_payment_term_lead_time_restriction (
	payment_term_lead_time_restriction_id,
	payment_term_lead_time_id,
	market_id)
values(11,1,2);

insert into lsy_payment_term_lead_time (
  payment_term_lead_time_id,
  payment_term_lead_time_code,
  lead_time_in_days,
  active,
  created_by,
  created_at,	
  changed_by,
  changed_at
)
values (
  2,
  'T30',
  30,
  true,
  500,
  '2023-03-21 00:00:00.000',	
  500,
  '2023-03-21 00:00:00.000'	
);
insert into lsy_payment_term_lead_time_restriction (
	payment_term_lead_time_restriction_id,
	payment_term_lead_time_id,
	market_id)
values(21,2,2);

insert into lsy_payment_term_lead_time (
  payment_term_lead_time_id,
  payment_term_lead_time_code,
  lead_time_in_days,
  active,
  created_by,
  created_at,	
  changed_by,
  changed_at
)
values (
  3,
  'T60',
  60,
  true,
  500,
  '2023-03-21 00:00:00.000',	
  500,
  '2023-03-21 00:00:00.000'	
);
insert into lsy_payment_term_lead_time_restriction (
	payment_term_lead_time_restriction_id,
	payment_term_lead_time_id,
	market_id)
values(31,3,2);
insert into lsy_payment_term_lead_time_restriction (
	payment_term_lead_time_restriction_id,
	payment_term_lead_time_id,
	market_id)
values(32,3,3);

insert into dcu_customer_payment_term(
	customer_payment_term_id,
	customer_id,
	payment_term_lead_time_type_id,
	payment_term_lead_time_id,
	valid_since,
	valid_until,
	state,
	created_by,
	created_at,
	changed_by,
	changed_at
)
values(
	41,
	4,
	11,
	3,
	'2023-03-21 00:00:00.000',
	'2099-12-31 23:59:59.999',
	'A',
	 500,
	'2023-03-21 00:00:00.000',
	 500,
	'2023-03-21 00:00:00.000'	
);

insert into dcu_customer_payment_term(
	customer_payment_term_id,
	customer_id,
	payment_term_lead_time_type_id,
	payment_term_lead_time_id,
	valid_since,
	valid_until,
	state,
	created_by,
	created_at,
	changed_by,
	changed_at
)
values(
	42,
	4,
	12,
	3,
	'2055-01-01 00:00:00.000',
	'2099-12-31 23:59:59.999',
	'P',
	 500,
	'2023-03-21 00:00:00.000',
	 500,
	'2023-03-21 00:00:00.000'	
);

update dcu_customer set current_customer_payment_term_id=41 where customer_id=4;

commit;