/*
  This script updates the competition "CLUB 2017"

  (c) 2017 Baader Computer, Roman Kunovsky
*/

update DSC_SALES_COMPETITION
set SALESMAN_REG_END_DATE = to_date('2018-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 48;

delete from DSC_SALE_EVALUATION_PERIOD
where SALE_EVALUATION_GROUP_ID in (48001, 48002);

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
 to_date('2017-03-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-02-28 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 to_date('2017-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-04-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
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
 4800103,
 48001,
 to_date('2017-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-05-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 to_date('2017-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-06-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 4800105,
 48001,
 to_date('2017-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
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
 4800106,
 48001,
 to_date('2017-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 4800107,
 48001,
 to_date('2017-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-09-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 4800108,
 48001,
 to_date('2017-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-10-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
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
 4800109,
 48001,
 to_date('2017-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-11-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 4800110,
 48001,
 to_date('2017-11-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-12-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-11-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-11-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 4800111,
 48001,
 to_date('2017-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2018-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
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
 to_date('2017-03-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-01-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-02-28 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 to_date('2017-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-04-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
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
 4800203,
 48002,
 to_date('2017-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-05-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 to_date('2017-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-06-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 4800205,
 48002,
 to_date('2017-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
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
 4800206,
 48002,
 to_date('2017-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 4800207,
 48002,
 to_date('2017-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-09-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 4800208,
 48002,
 to_date('2017-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-10-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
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
 4800209,
 48002,
 to_date('2017-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-11-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 4800210,
 48002,
 to_date('2017-11-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-12-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-11-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-11-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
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
 4800211,
 48002,
 to_date('2017-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2018-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
 to_date('2017-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

commit;
