/*
  Creates new sales support planning sheets

  (c) 2011 Baader Computer, Roman Kunovsky
*/

insert into DPL_PLANNING_INSTRUMENT (
  PLANNING_INSTRUMENT_ID,
  PLANNING_YEAR_ID,
  PLANNING_INSTRUMENT_TYPE
)
values (
  33,
  3,
  'TRIFC'
);

insert into DPL_FORECAST_PI (
  FORECAST_PI_ID,
  PLANNING_INSTRUMENT_ID,
  FORECAST_PERIOD_TYPE  
)
values (
  3300,
  33,
  'FC00'
);


insert into DPL_PI_INPUT (
  PI_INPUT_ID,
  PLANNING_INSTRUMENT_ID,
  INPUT_NAME,
  IS_FINAL,
  VOLUME_BASIS_VERSION_ID
)
values (
  33001,
  33,
  'Input 01',
  0,
  33501
);

insert into DPL_FORECAST_PI_INPUT (
  PI_INPUT_ID,
  FORECAST_PI_ID
)
values (
  33001,
  3300
);

insert into DPL_PI_VERSION (
  PI_VERSION_ID,
  PI_INPUT_ID,
  VERSION_NAME,
  IS_FINAL
)
values (
  33001,
  33001,
  'Variante 01',
  0
);


/* Creation of the sales support planning sheet */

insert into DPL_PLANNING_SHEET (
  PLANNING_SHEET_ID,
  PI_VERSION_ID,
  STATE,
  CC_STRUCTURE_ID,
  DATA_SOURCE_TYPE
)
values (
  3301,
  33001,
  'D',
  3000,
  'AK'
);

insert into DPL_SS_PLANNING_SHEET (
  PLANNING_SHEET_ID,
  CC_GROUP_ID
)
values (
  3301,
  1001
);


insert into DPL_PS_CC_CONTEXT (
  PS_CC_CONTEXT_ID,
  PLANNING_SHEET_ID,
  CUSTOMER_CATEGORY_ID,
  ACTIVE,
  PLANNING_CUSTOMER_CATEGORY
)
values (
  131,
  3301,
  1,
  1,
  1
);

commit;