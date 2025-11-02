/*
  This script creates new summer competition "CLUB 2016"

  (c) 2015 Baader Computer, Roman Kunovsky
*/

/* Change the sort order of previous competitions */


/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER < 100;


/* Insert new competition CLUB 2016 */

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
  39,
  'CLUB 2016',
  'CLUB 2016',
  'C2016',
  'C',
  to_date('2016-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-01-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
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
  39,
  to_date('2016-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2017-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2016-01-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  39001,
  39,
  'C2016_R',
  'R'
);

insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  39002,
  39,
  'C2016_W',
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
  390011,
  39001,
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
  390021,
  39002,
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
 3900101,
 39001,
 to_date('2016-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-04-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 3900102,
 39001,
 to_date('2016-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 3900103,
 39001,
 to_date('2016-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-10-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 3900104,
 39001,
 to_date('2016-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 3900201,
 39002,
 to_date('2016-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-04-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 3900202,
 39002,
 to_date('2016-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 3900203,
 39002,
 to_date('2016-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-10-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 3900204,
 39002,
 to_date('2016-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2016-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);


insert into DSC_COMPETITION_SHORTCUT (
  COMPETITION_SHORTCUT_ID,
  COMPETITION_ID,
  COMPETITION_VIEW_TYPE,
  COMPETITION_SHORTCUT_NAME
)
values (
  13,
  39,
  'I',
  'CLUB 2016'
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
  11,
  'SYSMSG11',
  1,
  'S'
);


update lsc_agreement set active = 0 where agreement_id = 14;

insert into LSC_AGREEMENT (
  AGREEMENT_ID,
  AGREEMENT_CODE,
  ACTIVE,
  COMPETITION_GROUP_TYPE,
  SYSTEM_MESSAGE_ID
)
values (
  15,
  '2015_12_22',
  1,
  'S',
  11
);






commit;
