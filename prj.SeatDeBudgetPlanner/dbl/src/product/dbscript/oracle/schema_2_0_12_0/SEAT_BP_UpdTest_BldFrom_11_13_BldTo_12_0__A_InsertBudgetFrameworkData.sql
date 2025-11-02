/*
  Inserts test data

  (c) 2021 Baader Computer, Roman Kunovsky
*/

insert into DPL_PLANNING_YEAR (
  PLANNING_YEAR_ID,
  YEAR)
select 
  20,
  2020
from dual
where not exists (select 1 from DPL_PLANNING_YEAR where YEAR = 2020);

insert into DPL_PLANNING_YEAR (
  PLANNING_YEAR_ID,
  YEAR)
select 
  21,
  2021
from dual
where not exists (select 1 from DPL_PLANNING_YEAR where YEAR = 2021);



insert into DBU_BUDGET_FRAMEWORK (
  BUDGET_FRAMEWORK_ID,
  PLANNING_YEAR_ID,
  CAR_BRAND,
  FORECAST,
  DESCRIPTION
)
values (
  201,
  (select PLANNING_YEAR_ID from DPL_PLANNING_YEAR where YEAR = 2020),
  'S',
  null,
  'Final budget 2020 (SEAT)'
);

insert into DBU_BUDGET_FRAMEWORK (
  BUDGET_FRAMEWORK_ID,
  PLANNING_YEAR_ID,
  CAR_BRAND,
  FORECAST,
  DESCRIPTION
)
values (
  202,
  (select PLANNING_YEAR_ID from DPL_PLANNING_YEAR where YEAR = 2020),
  'C',
  null,
  'Final budget 2020 (CUPRA)'
);


insert into DBU_BUDGET_FRAMEWORK (
  BUDGET_FRAMEWORK_ID,
  PLANNING_YEAR_ID,
  CAR_BRAND,
  FORECAST,
  DESCRIPTION
)
values (
  211,
  (select PLANNING_YEAR_ID from DPL_PLANNING_YEAR where YEAR = 2021),
  'S',
  'FC 00+12',
  'Forecast budget 2021 (SEAT)'
);

insert into DBU_BUDGET_FRAMEWORK (
  BUDGET_FRAMEWORK_ID,
  PLANNING_YEAR_ID,
  CAR_BRAND,
  FORECAST,
  DESCRIPTION
)
values (
  212,
  (select PLANNING_YEAR_ID from DPL_PLANNING_YEAR where YEAR = 2021),
  'C',
  'FC 00+12',
  'Forecast budget 2020 (CUPRA)'
);


commit;