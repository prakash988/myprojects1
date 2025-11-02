/*
  This script updates the competition "Enjoy competition 2013"

  (c) 2013 Baader Computer, Jiri Pergl
*/

/* Change the sort order of previous competitions */

update DSC_COMPETITION
set SORT_ORDER = SORT_ORDER + 1
where SORT_ORDER between 2 and 100;


/* Updates competition Enjoy competition 2013 */

update DSC_COMPETITION set COMPETITION_NAME = 'ENJOY THE COMPETITION 2013', 
  COMPETITION_SHORT_NAME = 'ENJOY THE COMPETITION 2013', 
  DISPLAY_START_DATE = to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'), 
  DISPLAY_END_DATE =  to_date('2013-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  SORT_ORDER = 2
where COMPETITION_ID = 11;

/* update sales competition */
update DSC_SALES_COMPETITION set
  SALE_REGISTRATION_START_DATE = to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  SALE_REGISTRATION_END_DATE = to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  SELLING_START_DATE = to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  SELLING_END_DATE = to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  SALESMAN_REG_START_DATE = to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  SALESMAN_REG_END_DATE = to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
  where COMPETITION_ID = 11;

/* update salesman group */
update DSC_SALESMAN_GROUP_DEF set TOP_SALESMEN_COUNT = 5 where SALESMAN_GROUP_DEF_ID in(110011, 110012, 110013, 110014, 110021);

/* new sales evaluation period*/
insert into DSC_SALE_EVALUATION_PERIOD (
  SALE_EVALUATION_PERIOD_ID,
  SALE_EVALUATION_GROUP_ID,
  SALE_REGISTRATION_START_DATE,
  SALE_REGISTRATION_END_DATE,
  SELLING_START_DATE,
  SELLING_END_DATE
)
values (
 1100101,
 11001,
 to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-04-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 1100102,
 11001,
 to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 1100103,
 11001,
  to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 1100201,
 11002,
 to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-04-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 1100202,
 11002,
 to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 1100203,
 11002,
  to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

commit;
