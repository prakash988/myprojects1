/*
  This script generates new database objects

  (c) 2010 Baader Computer, Roman Kunovsky
*/

update DSC_SALES_COMPETITION
set COMPETITION_CODE = 'SSP2011'
where SALES_COMPETITION_ID = 2;


/* Club 2011 - definition */

insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  SALES_COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  1001,
  1,
  'C2011_R',
  'R'
);

insert into DSC_SALESMAN_GROUP_DEF (
  SALESMAN_GROUP_DEF_ID,
  SALE_EVALUATION_GROUP_ID,
  SALESMAN_GROUP_NAME,
  SALESMAN_TYPE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  10011,
  1001,
  'Privatkundenverk‰ufer',
  'R',
  null,
  null
);

insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  SALES_COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  1002,
  1,
  'C2011_W',
  'W'
);

insert into DSC_SALESMAN_GROUP_DEF (
  SALESMAN_GROUP_DEF_ID,
  SALE_EVALUATION_GROUP_ID,
  SALESMAN_GROUP_NAME,
  SALESMAN_TYPE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  10021,
  1002,
  'Groﬂkundenverk‰ufer',
  'W',
  null,
  null
);



/* Seasonal spring 2011 - definition */

insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  SALES_COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  2001,
  2,
  'SSP2011_R',
  'R'
);

insert into DSC_SALESMAN_GROUP_DEF (
  SALESMAN_GROUP_DEF_ID,
  SALE_EVALUATION_GROUP_ID,
  SALESMAN_GROUP_NAME,
  SALESMAN_TYPE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  20011,
  2001,
  'H‰ndlergruppe 1: Jahresabsatzziel zwischen 0 und 70',
  'R',
  0,
  70
);

insert into DSC_SALESMAN_GROUP_DEF (
  SALESMAN_GROUP_DEF_ID,
  SALE_EVALUATION_GROUP_ID,
  SALESMAN_GROUP_NAME,
  SALESMAN_TYPE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  20012,
  2001,
  'H‰ndlergruppe 2: Jahresabsatzziel zwischen 71 und 99',
  'R',
  71,
  99
);

insert into DSC_SALESMAN_GROUP_DEF (
  SALESMAN_GROUP_DEF_ID,
  SALE_EVALUATION_GROUP_ID,
  SALESMAN_GROUP_NAME,
  SALESMAN_TYPE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  20013,
  2001,
  'H‰ndlergruppe 3: Jahresabsatzziel zwischen 100 und 149',
  'R',
  100,
  149
);

insert into DSC_SALESMAN_GROUP_DEF (
  SALESMAN_GROUP_DEF_ID,
  SALE_EVALUATION_GROUP_ID,
  SALESMAN_GROUP_NAME,
  SALESMAN_TYPE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  20014,
  2001,
  'H‰ndlergruppe 4: Jahresabsatzziel zwischen 150 und 299',
  'R',
  150,
  299
);

insert into DSC_SALESMAN_GROUP_DEF (
  SALESMAN_GROUP_DEF_ID,
  SALE_EVALUATION_GROUP_ID,
  SALESMAN_GROUP_NAME,
  SALESMAN_TYPE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  20015,
  2001,
  'H‰ndlergruppe 5: Jahresabsatzziel zwischen 300 und 999',
  'R',
  300,
  99999
);


insert into DSC_SALE_EVALUATION_GROUP (
  SALE_EVALUATION_GROUP_ID,
  SALES_COMPETITION_ID,
  SALE_EVALUATION_CODE,
  SALE_EVALUATION_TYPE
)
values (
  2002,
  2,
  'SSP2011_W',
  'W'
);

insert into DSC_SALESMAN_GROUP_DEF (
  SALESMAN_GROUP_DEF_ID,
  SALE_EVALUATION_GROUP_ID,
  SALESMAN_GROUP_NAME,
  SALESMAN_TYPE,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  20021,
  2002,
  'Groﬂkundenverk‰ufer',
  'W',
  null,
  null
);


/* System message */

insert into LSY_SYSTEM_MESSAGE (
  SYSTEM_MESSAGE_ID,
  SYSTEM_MESSAGE_CODE,
  ACTIVE
)
values (
  1,
  'SYSMSG01',
  1
);

commit;


