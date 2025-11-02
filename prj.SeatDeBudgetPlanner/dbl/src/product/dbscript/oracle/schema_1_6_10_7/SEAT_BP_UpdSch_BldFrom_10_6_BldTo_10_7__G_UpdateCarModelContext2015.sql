/*
  Updates of the car model context for 2015

  (c) 2015 Baader Computer, Roman Kunovsky
*/

/* Update of car model names */

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'Mii (KF1)'
where CAR_MODEL_CODE = 'KF1';

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'Ibiza SC (6J1)'
where CAR_MODEL_CODE = '6J1';

insert into LCA_CAR_MODEL(
  CAR_MODEL_ID,
  CAR_MODEL_NAME,
  CAR_MODEL_CODE,
  ACTIVE,
  SORT_ORDER
)
values (
  29,
  'Ibiza SC (6P5)',
  '6P5',
  0,
  22
);

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'Ibiza (6J5)'
where CAR_MODEL_CODE = '6J5';

insert into LCA_CAR_MODEL(
  CAR_MODEL_ID,
  CAR_MODEL_NAME,
  CAR_MODEL_CODE,
  ACTIVE,
  SORT_ORDER
)
values (
  30,
  'Ibiza (6P1)',
  '6P1',
  0,
  27
);


update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'Ibiza ST (6J8)'
where CAR_MODEL_CODE = '6J8';


insert into LCA_CAR_MODEL(
  CAR_MODEL_ID,
  CAR_MODEL_NAME,
  CAR_MODEL_CODE,
  ACTIVE,
  SORT_ORDER
)
values (
  31,
  'Ibiza ST (6P8)',
  '6P8',
  0,
  33
);

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'Leon SC (5F5)'
where CAR_MODEL_CODE = '5F5';

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'Leon (5F1)'
where CAR_MODEL_CODE = '5F1';

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'Leon ST (5F8)'
where CAR_MODEL_CODE = '5F8';

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'Altea (5P1)'
where CAR_MODEL_CODE = '5P1';

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'Altea XL (5P5)'
where CAR_MODEL_CODE = '5P5';

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'Toledo (KG3)'
where CAR_MODEL_CODE = 'KG3';

update LCA_CAR_MODEL
set CAR_MODEL_NAME = 'Alhambra (710)'
where CAR_MODEL_CODE = '710';

insert into LCA_CAR_MODEL(
  CAR_MODEL_ID,
  CAR_MODEL_NAME,
  CAR_MODEL_CODE,
  ACTIVE,
  SORT_ORDER
)
values (
  32,
  'Alhambra (711)',
  '711',
  0,
  130
);



insert into LCA_CAR_MODEL_CONTEXT (
  CAR_MODEL_CONTEXT_ID,
  CAR_MODEL_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  DATA_SOURCE_TYPE,
  ACTIVE,
  SORT_ORDER
)
values (
  2901,
  29,
  2015,
  null,
  null,
  1,
  null
);



insert into LCA_CAR_MODEL_CONTEXT (
  CAR_MODEL_CONTEXT_ID,
  CAR_MODEL_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  DATA_SOURCE_TYPE,
  ACTIVE,
  SORT_ORDER
)
values (
  3001,
  30,
  2015,
  null,
  null,
  1,
  null
);


insert into LCA_CAR_MODEL_CONTEXT (
  CAR_MODEL_CONTEXT_ID,
  CAR_MODEL_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  DATA_SOURCE_TYPE,
  ACTIVE,
  SORT_ORDER
)
values (
  3101,
  31,
  2015,
  null,
  null,
  1,
  null
);

insert into LCA_CAR_MODEL_CONTEXT (
  CAR_MODEL_CONTEXT_ID,
  CAR_MODEL_ID,
  YEAR,
  PLANNING_INSTRUMENT_TYPE,
  DATA_SOURCE_TYPE,
  ACTIVE,
  SORT_ORDER
)
values (
  3201,
  32,
  2015,
  null,
  null,
  1,
  null
);



update LCA_CAR_MODEL_CONTEXT
set PLANNING_INSTRUMENT_TYPE = null
where CAR_MODEL_CONTEXT_ID = 901;

update LCA_CAR_MODEL_CONTEXT
set PLANNING_INSTRUMENT_TYPE = null
where CAR_MODEL_CONTEXT_ID = 1101;


commit;

