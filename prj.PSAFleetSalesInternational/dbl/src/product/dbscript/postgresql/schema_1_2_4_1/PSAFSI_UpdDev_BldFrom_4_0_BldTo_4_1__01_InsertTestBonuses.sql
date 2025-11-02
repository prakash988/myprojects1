/*
  Inserts test bonuses (2021) 

  (c) 2021 Baader Computer, Simon Kohout

*/

begin transaction;

INSERT INTO dbo_bonus(
	bonus_id,
	market_mandant_id,
	kam_district_id,
	bonus_perimeter,
	bonus_code,
	bonus_name,
	bonus_short_name,
	valid_since,
	valid_until,
	bonus_type,
	bonus_state,
	bonus_recipient_type,
	reference_date_type, 
	bonus_calculation_type,
	comment,
	internal_comment, 
	created_by,
	created_at,
	changed_by,
	changed_at)
	VALUES (	
	101,
	21,
	409,
	'N',
	'B-PGE-2021-00001',
	'Test Bonus 1',
	'Bonus 1',
	'2021-01-01 00:00:00.000',
  	'2021-12-31 23:59:59.999',
	'V',
	'A',
	'C',
	'O',
	'C',
	'commnet',
	'internal comment',
	1,
  	'2021-01-21 16:50:00.000',
  	1,
  	'2021-01-21 16:50:00.000');

INSERT INTO dbo_bonus_customer(bonus_customer_id, bonus_id, customer_id)
	VALUES (1011, 101, 1);

INSERT INTO dbo_bonus(
	bonus_id,
	market_mandant_id,
	kam_district_id,
	bonus_perimeter,
	bonus_code,
	bonus_name,
	bonus_short_name,
	valid_since,
	valid_until,
	bonus_type,
	bonus_state,
	bonus_recipient_type,
	reference_date_type, 
	bonus_calculation_type,
	comment,
	internal_comment, 
	created_by,
	created_at,
	changed_by,
	changed_at)
	VALUES (	
	102,
	21,
	409,
	'N',
	'B-PGE-2021-00002',
	'Test Bonus 2',
	'Bonus 2',
	'2021-01-01 00:00:00.000',
  	'2021-12-31 23:59:59.999',
	'V',
	'A',
	'C',
	'O',
	'C',
	'commnet',
	'internal comment',
	1,
  	'2021-01-21 16:50:00.000',
  	1,
  	'2021-01-21 16:50:00.000');	

INSERT INTO dbo_bonus_customer(bonus_customer_id, bonus_id, customer_id)
	VALUES (1021, 102, 1);
INSERT INTO public.dbo_bonus_protocol(
	bonus_protocol_id, bonus_id, protocol_id)
	VALUES (1021, 102, 102);	
	
INSERT INTO dbo_bonus_number_sequence(
	bonus_number_sequence_id, market_mandant_id, year, next_bonus_number)
	VALUES (1, 21, 2021, 3);

/* Profitability study */	

insert into dpr_profitability_study(
	profitability_study_id,
	protocol_id,
	protocol_request_id,
	state,
	is_historical_protocol_profitability_study,
	is_volume_bonus_considered,
	is_special_bonus_considered,
	is_range_bonus_considered,
	expired_at,
	created_by,
	created_at,
	changed_by,
	changed_at) 
	values(
	1,
	502,
	null,
	'C',
	false,
	false,
	false,
	false,
	'2021-01-21 18:50:00.000',
	1,
  	'2021-01-21 16:50:00.000',
  	1,
  	'2021-01-21 16:50:00.000');
	
insert into dpr_profitability_study(
	profitability_study_id,
	protocol_id,
	protocol_request_id,
	state,
	is_historical_protocol_profitability_study,
	is_volume_bonus_considered,
	is_special_bonus_considered,
	is_range_bonus_considered,
	expired_at,
	created_by,
	created_at,
	changed_by,
	changed_at) 
	values(
	2,
	401,
	4011,
	'C',
	false,
	false,
	false,
	false,
	'2021-01-21 18:50:00.000',
	1,
  	'2021-01-21 16:50:00.000',
  	1,
  	'2021-01-21 16:50:00.000');

update dpr_protocol set current_profitability_study_id=1 where protocol_id=502;
update dpr_protocol_request set current_profitability_study_id=2 where protocol_request_id=4011;

commit;