/*
  This script creates new summer competition "CLUB 2017"

  (c) 2016 Baader Computer, Simon Kohout
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER < 100;


/* Insert new competition CLUB 2017 */

insert into DSC_COMPETITION (
  COMPETITION_ID,
  COMPETITION_NAME,
  COMPETITION_SHORT_NAME,
  COMPETITION_CODE,
  COMPETITION_TYPE,
  DISPLAY_START_DATE,
  DISPLAY_END_DATE,
  EVALUATION_START_DATE,
  EVALUATION_END_DATE,
  SORT_ORDER
)
values (
  48,
  'CLUB 2017',
  'CLUB 2017',
  'C2017',
  'C',
  to_date('2017-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2018-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2018-01-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  1
);

insert into DSC_SALES_COMPETITION (
  COMPETITION_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE,
  SALESMAN_REG_START_DATE,
  SALESMAN_REG_END_DATE
)
values (
  48,
  to_date('2017-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2018-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  48001,
  48,
  'C2017_R',
  'R'
);

insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  48002,
  48,
  'C2017_W',
  'W'
);

insert into DSC_SALESMAN_GROUP_DEF (
  SALESMAN_GROUP_DEF_ID,
  SALE_EVALUATION_GROUP_ID,
  SALESMAN_GROUP_NAME,
  SALESMAN_GROUP_SHORT_NAME,
  SALESMAN_TYPE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET,
  TOP_SALESMEN_COUNT,
  TOP_SALESMEN_MIN_POINTS
)
values (
  480011,
  48001,
  'Verkäufer Einzelkunden',
  'EK',
  'R',
  null,
  null,
  10,
  1
);

insert into DSC_SALESMAN_GROUP_DEF (
  SALESMAN_GROUP_DEF_ID,
  SALE_EVALUATION_GROUP_ID,
  SALESMAN_GROUP_NAME,
  SALESMAN_GROUP_SHORT_NAME,
  SALESMAN_TYPE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET,
  TOP_SALESMEN_COUNT,
  TOP_SALESMEN_MIN_POINTS
)
values (
  480021,
  48002,
  'Verkäufer Großkunden',
  'GK',
  'W',
  null,
  null,
  2,
  1
);

insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE
)
values (
 4800101,
 48001,
 to_date('2017-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-04-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE
)
values (
 4800102,
 48001,
 to_date('2017-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE
)
values (
 4800103,
 48001,
 to_date('2017-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-10-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE
)
values (
 4800104,
 48001,
 to_date('2017-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2018-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE
)
values (
 4800201,
 48002,
 to_date('2017-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-04-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE
)
values (
 4800202,
 48002,
 to_date('2017-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE
)
values (
 4800203,
 48002,
 to_date('2017-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-10-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE
)
values (
 4800204,
 48002,
 to_date('2017-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2018-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_COMPETITION_SHORTCUT (
  COMPETITION_SHORTCUT_ID,
  COMPETITION_ID,
  COMPETITION_VIEW_TYPE,
  COMPETITION_SHORTCUT_NAME
)
values (
  16,
  48,
  'I',
  'CLUB 2017'
);



update lsy_system_message 
set active = 0
where competition_group_type = 'S';

insert into lsy_system_message (
  system_message_id,
  system_message_code,
  active,
  competition_group_type	
)
values (
  13,
  'SYSMSG13',
  1,
  'S'
);


update lsc_agreement set active = 0 where agreement_id = 15;

insert into LSC_AGREEMENT (
  AGREEMENT_ID,
  AGREEMENT_CODE,
  ACTIVE,
  COMPETITION_GROUP_TYPE,
  SYSTEM_MESSAGE_ID
)
values (
  17,
  '2016_12_22',
  1,
  'S',
  13
);






commit;
