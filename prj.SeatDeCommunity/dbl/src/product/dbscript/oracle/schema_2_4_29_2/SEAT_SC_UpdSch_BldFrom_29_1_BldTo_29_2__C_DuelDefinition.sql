/*
  This script creates new duel "VERKÄUFER DUELL 2014"

  (c) 2014 Baader Computer, Roman Kunovsky
*/

insert into DSC_DUEL (
  DUEL_ID,
  DUEL_NAME,
  DUEL_CODE
)
values (
  1,
  'VERKÄUFER DUELL 2014',
  'SSD2014_D'
);

insert into DSC_DUEL_ROUND (
  DUEL_ROUND_ID,
  DUEL_ID,
  DUEL_ROUND_TYPE
)
values (
  11,
  1,
  'P'
);

insert into DSC_DUEL_ROUND (
  DUEL_ROUND_ID,
  DUEL_ID,
  DUEL_ROUND_TYPE
)
values (
  12,
  1,
  'F'
);


insert into DSC_DUEL_RACE (
  DUEL_RACE_ID,
  DUEL_ROUND_ID,
  DUEL_RACE_NAME,
  DUEL_RACE_CODE,
  DUEL_RACE_START_DATE,
  DUEL_RACE_END_DATE
)
values (
  101,
  11,
  '49',
  'SSD2014_DR',
  to_date('2014-12-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-12-07 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DUEL_RACE (
  DUEL_RACE_ID,
  DUEL_ROUND_ID,
  DUEL_RACE_NAME,
  DUEL_RACE_CODE,
  DUEL_RACE_START_DATE,
  DUEL_RACE_END_DATE
)
values (
  102,
  11,
  '50',
  'SSD2014_DR',
  to_date('2014-12-08 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-12-14 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DUEL_RACE (
  DUEL_RACE_ID,
  DUEL_ROUND_ID,
  DUEL_RACE_NAME,
  DUEL_RACE_CODE,
  DUEL_RACE_START_DATE,
  DUEL_RACE_END_DATE
)
values (
  103,
  11,
  '51',
  'SSD2014_DR',
  to_date('2014-12-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2014-12-21 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DUEL_RACE (
  DUEL_RACE_ID,
  DUEL_ROUND_ID,
  DUEL_RACE_NAME,
  DUEL_RACE_CODE,
  DUEL_RACE_START_DATE,
  DUEL_RACE_END_DATE
)
values (
  104,
  11,
  '01',
  'SSD2014_DR',
  to_date('2014-12-29 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DUEL_RACE (
  DUEL_RACE_ID,
  DUEL_ROUND_ID,
  DUEL_RACE_NAME,
  DUEL_RACE_CODE,
  DUEL_RACE_START_DATE,
  DUEL_RACE_END_DATE
)
values (
  105,
  11,
  '02',
  'SSD2014_DR',
  to_date('2015-01-05 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-01-11 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DUEL_RACE (
  DUEL_RACE_ID,
  DUEL_ROUND_ID,
  DUEL_RACE_NAME,
  DUEL_RACE_CODE,
  DUEL_RACE_START_DATE,
  DUEL_RACE_END_DATE
)
values (
  106,
  11,
  '03',
  'SSD2014_DR',
  to_date('2015-01-12 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-01-18 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DUEL_RACE (
  DUEL_RACE_ID,
  DUEL_ROUND_ID,
  DUEL_RACE_NAME,
  DUEL_RACE_CODE,
  DUEL_RACE_START_DATE,
  DUEL_RACE_END_DATE
)
values (
  107,
  11,
  '04',
  'SSD2014_DR',
  to_date('2015-01-19 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-01-25 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DUEL_RACE (
  DUEL_RACE_ID,
  DUEL_ROUND_ID,
  DUEL_RACE_NAME,
  DUEL_RACE_CODE,
  DUEL_RACE_START_DATE,
  DUEL_RACE_END_DATE
)
values (
  108,
  11,
  '05',
  'SSD2014_DR',
  to_date('2015-01-26 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-02-01 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DUEL_RACE (
  DUEL_RACE_ID,
  DUEL_ROUND_ID,
  DUEL_RACE_NAME,
  DUEL_RACE_CODE,
  DUEL_RACE_START_DATE,
  DUEL_RACE_END_DATE
)
values (
  109,
  12,
  '07',
  'SSD2014_DR',
  to_date('2015-02-09 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-02-15 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DUEL_RACE (
  DUEL_RACE_ID,
  DUEL_ROUND_ID,
  DUEL_RACE_NAME,
  DUEL_RACE_CODE,
  DUEL_RACE_START_DATE,
  DUEL_RACE_END_DATE
)
values (
  110,
  12,
  '08',
  'SSD2014_DR',
  to_date('2015-02-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-02-22 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DUEL_RACE (
  DUEL_RACE_ID,
  DUEL_ROUND_ID,
  DUEL_RACE_NAME,
  DUEL_RACE_CODE,
  DUEL_RACE_START_DATE,
  DUEL_RACE_END_DATE
)
values (
  111,
  12,
  '09',
  'SSD2014_DR',
  to_date('2015-02-23 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-03-01 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DUEL_RACE (
  DUEL_RACE_ID,
  DUEL_ROUND_ID,
  DUEL_RACE_NAME,
  DUEL_RACE_CODE,
  DUEL_RACE_START_DATE,
  DUEL_RACE_END_DATE
)
values (
  112,
  12,
  '10',
  'SSD2014_DR',
  to_date('2015-03-02 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-03-08 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DUEL_RACE (
  DUEL_RACE_ID,
  DUEL_ROUND_ID,
  DUEL_RACE_NAME,
  DUEL_RACE_CODE,
  DUEL_RACE_START_DATE,
  DUEL_RACE_END_DATE
)
values (
  113,
  12,
  '11',
  'SSD2014_DR',
  to_date('2015-03-09 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-03-15 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DUEL_RACE (
  DUEL_RACE_ID,
  DUEL_ROUND_ID,
  DUEL_RACE_NAME,
  DUEL_RACE_CODE,
  DUEL_RACE_START_DATE,
  DUEL_RACE_END_DATE
)
values (
  114,
  12,
  '12',
  'SSD2014_DR',
  to_date('2015-03-16 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-03-22 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DUEL_RACE (
  DUEL_RACE_ID,
  DUEL_ROUND_ID,
  DUEL_RACE_NAME,
  DUEL_RACE_CODE,
  DUEL_RACE_START_DATE,
  DUEL_RACE_END_DATE
)
values (
  115,
  12,
  '13',
  'SSD2014_DR',
  to_date('2015-03-23 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-03-29 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);

insert into DSC_DUEL_RACE (
  DUEL_RACE_ID,
  DUEL_ROUND_ID,
  DUEL_RACE_NAME,
  DUEL_RACE_CODE,
  DUEL_RACE_START_DATE,
  DUEL_RACE_END_DATE
)
values (
  116,
  12,
  '14',
  'SSD2014_DR',
  to_date('2015-03-30 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
  to_date('2015-04-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
);



insert into DKB_KNOWLEDGE_BASE (
  KNOWLEDGE_BASE_ID
)
values (
  1
);



insert into DSC_DUEL_SE_GROUP (
  DUEL_SE_GROUP_ID,
  DUEL_ID,
  SALE_EVALUATION_GROUP_ID,
  KNOWLEDGE_BASE_ID
)
values (
  11,
  1,
  22001,
  1
);

insert into DSC_DUEL_SE_GROUP (
  DUEL_SE_GROUP_ID,
  DUEL_ID,
  SALE_EVALUATION_GROUP_ID,
  KNOWLEDGE_BASE_ID
)
values (
  12,
  1,
  22002,
  1
);



update DSC_SALES_COMPETITION 
set 
  SALE_REGISTRATION_END_DATE = to_date('2015-04-06 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  SELLING_END_DATE = to_date('2015-04-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  SALESMAN_REG_END_DATE = to_date('2015-04-06 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where COMPETITION_ID = 22;


update DSC_SALE_EVALUATION_PERIOD 
set  
  SALE_REGISTRATION_END_DATE = to_date('2015-04-06 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
  SELLING_END_DATE = to_date('2015-04-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where SALE_EVALUATION_PERIOD_ID in (2200101, 2200201);


commit;
