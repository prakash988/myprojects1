/*
  Generate prizes

  (c) 2019 Baader Computer, Simon Kohout
*/

DROP SEQUENCE "S_DSC_PRIZE";

CREATE SEQUENCE S_DSC_PRIZE
 INCREMENT BY 1
 START WITH 1000400
 NOMAXVALUE
 NOMINVALUE
 CACHE 20;


insert into dsc_prize(prize_id,prize_definition_id,salesman_id,prize_count,won_at,accepted_by,accepted_at,prize_available_at,prize_state,is_tax_paid_by_seat,lottery_draw_id,active)
  select
    S_DSC_PRIZE.nextval,
    pd.prize_definition_id,
    ld.salesman_id,
    pd.prize_count,
    ld.draw_date,
    500,
    ld.draw_date,
    ld.draw_date,
    'A',
    1,
    ld.lottery_draw_id,
    1
    from dsc_lottery_draw ld 
      join dsc_lottery_prize lp on ld.lottery_prize_id = lp.lottery_prize_id
      join dsc_prize_definition pd on lp.lottery_prize_id = pd.lottery_prize_id
      where pd.prize_definition_id is not null;
  commit;

commit;
