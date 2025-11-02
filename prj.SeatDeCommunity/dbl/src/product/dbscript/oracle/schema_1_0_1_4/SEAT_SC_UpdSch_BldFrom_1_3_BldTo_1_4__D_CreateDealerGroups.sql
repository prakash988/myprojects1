/*
This script updates dealer groups

(c) 2009 Baader Computer, Roman Kunovsky
*/


update DSC_DEALER
set ID_DEALER_GROUP_DEF = null;

delete from LSC_DEALER_GROUP_DEF;

insert into LSC_DEALER_GROUP_DEF (
  ID_DEALER_GROUP_DEF, 
  DEALER_GROUP_NAME,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  1,
  'Händlergruppe 1: Jahresabsatzziel zwischen 0 und 79',
  0,
  79
);

insert into LSC_DEALER_GROUP_DEF (
  ID_DEALER_GROUP_DEF, 
  DEALER_GROUP_NAME,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  2,
  'Händlergruppe 2: Jahresabsatzziel zwischen 80 und 119',
  80,
  119
);

insert into LSC_DEALER_GROUP_DEF (
  ID_DEALER_GROUP_DEF, 
  DEALER_GROUP_NAME,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  3,
  'Händlergruppe 3: Jahresabsatzziel zwischen 120 und 199',
  120,
  199
);

insert into LSC_DEALER_GROUP_DEF (
  ID_DEALER_GROUP_DEF, 
  DEALER_GROUP_NAME,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  4,
  'Händlergruppe 4: Jahresabsatzziel zwischen 200 und 399',
  200,
  399
);

insert into LSC_DEALER_GROUP_DEF (
  ID_DEALER_GROUP_DEF, 
  DEALER_GROUP_NAME,
  MIN_SALES_TARGET,
  MAX_SALES_TARGET
)
values (
  5,
  'Händlergruppe 5: Jahresabsatzziel zwischen 400 und 999',
  400,
  999999
);

update DSC_DEALER
set ID_DEALER_GROUP_DEF = null
where SALES_TARGET is null;

update DSC_DEALER
set ID_DEALER_GROUP_DEF = (select dg.ID_DEALER_GROUP_DEF from LSC_DEALER_GROUP_DEF dg where DSC_DEALER.SALES_TARGET between dg.MIN_SALES_TARGET and dg.MAX_SALES_TARGET)
where SALES_TARGET is not null;

commit;
