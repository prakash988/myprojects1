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
           401,
           21,
           409,
           'N',
           'B-PGE-2021-00003',
           'Test Bonus 3',
           'Bonus 3',
           '2021-01-01 00:00:00.000',
           '2021-12-31 23:59:59.999',
           'L',
           'P',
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
VALUES (4011, 401, 4);
INSERT INTO dbo_bonus_protocol(bonus_protocol_id, bonus_id, protocol_id)VALUES (4011, 401, 401);
INSERT INTO dbo_bonus_car_model(bonus_car_model_id,bonus_id,car_model_id,target_volume,create_date,create_user_id,change_date,change_user_id,is_deleted,bonus_car_model_code) values(4011,401,10501,20,null,null,null,null,false,'BCA-1');


commit;