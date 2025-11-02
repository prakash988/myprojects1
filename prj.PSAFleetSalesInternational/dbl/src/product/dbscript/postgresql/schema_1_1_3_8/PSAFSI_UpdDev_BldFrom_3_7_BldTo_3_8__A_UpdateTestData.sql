/*
  Updates the test data

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dpr_protocol_base_condition
set valid_until = '2021-12-31 23:59:59.999'
where protocol_base_condition_id in (501, 502);

update dpr_promo_code
set valid_until = '2021-12-31 23:59:59.999'
where promo_code_id in (1001, 1011, 1002, 1012);

commit;

