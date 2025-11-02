/*
  Generation of plannig year 2010 and budget

  (c) 2009 Baader Computer, Roman Kunovsky
*/

/* Insert new planning year 2009 */
insert into DPL_PLANNING_YEAR (
  PLANNING_YEAR_ID,
  YEAR
)
values (
  2,
  2010
);

/* Insert new planning instrument - volume budget for year 2010 */
insert into DPL_PLANNING_INSTRUMENT (
  PLANNING_INSTRUMENT_ID,
  PLANNING_YEAR_ID,
  PLANNING_INSTRUMENT_TYPE
)
values (
  22,
  2,
  'VB'
);

/* New input for volume budget / 2010 */
insert into DPL_PI_INPUT (
  PI_INPUT_ID,
  PLANNING_INSTRUMENT_ID,
  INPUT_NAME,
  IS_FINAL
)
values (
  220001,
  22,
  'Input 01',
  0
);

/* New version for the input for volume budget / 2010 */
insert into DPL_PI_VERSION (
  PI_VERSION_ID,
  PI_INPUT_ID,
  VERSION_NAME,
  IS_FINAL
)
values (
  220001,
  220001,
  'Variante 01',
  0
);

commit;


