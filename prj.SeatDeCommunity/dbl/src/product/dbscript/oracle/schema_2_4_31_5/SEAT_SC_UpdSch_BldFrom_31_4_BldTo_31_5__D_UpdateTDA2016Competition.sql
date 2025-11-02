/*
  This script update the dealer competitions "TOP Dealer Award 2016"

  (c) 2016 Baader Computer, Roman Kunovský
*/

update DSC_COMPETITION 
set EVALUATION_END_DATE = to_date('2016-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID in (41, 42);


update DSC_DEALER_COMPETITION
set SALE_REPORTING_END_DATE = to_date('2016-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID in (41, 42);
  

insert into DSC_DEALER_EVALUATION_PERIOD (
  DEALER_EVALUATION_PERIOD_ID,
  COMPETITION_ID,
  PERIOD_NAME,
  PERIOD_SHORT_NAME,
  PERIOD_START_DATE,
  PERIOD_END_DATE,
  EVALUABLE
)
values (
  4110,
  41,
  'Oktober',
  'Okt',
  TO_DATE('2016-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  TO_DATE('2016-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1
);

insert into DSC_DEALER_EVALUATION_PERIOD (
  DEALER_EVALUATION_PERIOD_ID,
  COMPETITION_ID,
  PERIOD_NAME,
  PERIOD_SHORT_NAME,
  PERIOD_START_DATE,
  PERIOD_END_DATE,
  EVALUABLE
)
values (
  4210,
  42,
  'Oktober',
  'Okt',
  to_date('2016-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1
);

commit;