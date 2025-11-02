/*
  Updates the test protocol data 

  (c) 2020 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dpr_protocol_base_condition
set valid_until = '2021-06-30 23:59:59.999'
where protocol_base_condition_id in (501, 502);

update dpr_protocol
set valid_until = '2021-06-30 23:59:59.999'
where protocol_id in (101, 401, 501, 502, 10011);

update dpr_protocol_leaser
set valid_until = '2021-06-30 23:59:59.999'
where protocol_id in (101, 401, 501, 502, 10011);

update dpr_protocol_car_model
set valid_until = '2021-06-30 23:59:59.999'
where protocol_id in (101, 401, 501, 502, 10011) and valid_until = '2020-12-31 23:59:59.999';

update dpr_protocol_request
set valid_until = '2021-06-30 23:59:59.999'
where protocol_id in (101, 401, 501, 502, 10011) and valid_until = '2020-12-31 23:59:59.999';

commit;



