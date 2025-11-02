/*
  Updates the test protocols (2021) 

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into dcu_customer_protocol_statistics (
  customer_protocol_statistics_id,
  customer_id,
  market_mandant_id,
  last_protocol_id,
  last_protocol_remaining_days,
  suggested_customer_type	
)
values (
  101,
  1,
  21,
  102,
  null,
  'C'	
);

insert into dcu_customer_protocol_statistics (
  customer_protocol_statistics_id,
  customer_id,
  market_mandant_id,
  last_protocol_id,
  last_protocol_remaining_days,
  suggested_customer_type	
)
values (
  401,
  4,
  21,
  402,
  null,
  'C'	
);


insert into dcu_customer_protocol_statistics (
  customer_protocol_statistics_id,
  customer_id,
  market_mandant_id,
  last_protocol_id,
  last_protocol_remaining_days,
  suggested_customer_type	
)
values (
  100101,
  1001,
  21,
  10011,
  null,
  'C'	
);

update dcu_customer
set customer_type = 'P', customer_buy_phase_state = 'W'
where customer_id = 5;

commit;
