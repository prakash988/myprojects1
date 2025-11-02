/*
This script updates dealer groups

(c) 2010 Baader Computer, Roman Kunovsky
*/

update DSC_DEALER
set ID_DEALER_GROUP_DEF = null, SALES_TARGET = null;

delete from LSC_DEALER_GROUP_DEF;

insert into LSC_DEALER_GROUP_DEF (
  ID_DEALER_GROUP_DEF, 
  DEALER_GROUP_NAME,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  1,
  'Händlergruppe 1: Jahresabsatzziel zwischen 0 und 70',
  0,
  70
);

insert into LSC_DEALER_GROUP_DEF (
  ID_DEALER_GROUP_DEF, 
  DEALER_GROUP_NAME,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  2,
  'Händlergruppe 2: Jahresabsatzziel zwischen 71 und 99',
  71,
  99
);

insert into LSC_DEALER_GROUP_DEF (
  ID_DEALER_GROUP_DEF, 
  DEALER_GROUP_NAME,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  3,
  'Händlergruppe 3: Jahresabsatzziel zwischen 100 und 149',
  100,
  149
);

insert into LSC_DEALER_GROUP_DEF (
  ID_DEALER_GROUP_DEF, 
  DEALER_GROUP_NAME,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  4,
  'Händlergruppe 4: Jahresabsatzziel zwischen 150 und 299',
  150,
  299
);

insert into LSC_DEALER_GROUP_DEF (
  ID_DEALER_GROUP_DEF, 
  DEALER_GROUP_NAME,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  5,
  'Händlergruppe 5: Jahresabsatzziel zwischen 300 und 999',
  300,
  999999
);


update DSC_DEALER d
set SALES_TARGET = (select gsd.ANNUAL_SALES_TARGET from VSC_GS_DEALER_SALES_TARGET gsd where gsd.DEALER_NUMBER = d.DEALER_NUMBER and gsd.YEAR = 2010)
where exists (select 1 from VSC_GS_DEALER_SALES_TARGET gsd where gsd.DEALER_NUMBER = d.DEALER_NUMBER and gsd.YEAR = 2010);

update DSC_DEALER d
set SALES_TARGET = (select gsd.ANNUAL_SALES_TARGET from VSC_GS_DEALER_SALES_TARGET gsd where gsd.DEALER_NUMBER = d.PARENT_DEALER_NUMBER and gsd.YEAR = 2010)
where (SALES_TARGET is null or SALES_TARGET = 0) and exists (select 1 from VSC_GS_DEALER_SALES_TARGET gsd where gsd.DEALER_NUMBER = d.PARENT_DEALER_NUMBER and gsd.YEAR = 2010 and gsd.ANNUAL_SALES_TARGET is not null);

update DSC_DEALER
set ID_DEALER_GROUP_DEF = (select dg.ID_DEALER_GROUP_DEF from LSC_DEALER_GROUP_DEF dg where DSC_DEALER.SALES_TARGET between dg.MIN_SALES_TARGET and dg.MAX_SALES_TARGET)
where SALES_TARGET is not null;

commit;
