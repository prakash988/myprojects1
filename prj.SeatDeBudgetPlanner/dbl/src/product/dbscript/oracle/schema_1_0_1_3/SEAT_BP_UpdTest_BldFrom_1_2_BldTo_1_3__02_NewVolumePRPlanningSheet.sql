/*
  Volume PR planning sheet

  (c) 2009 Baader Computer, Roman Kunovsky
*/

/* Insert new planning instrument - volume PR for year 2010 */
insert into DPL_PLANNING_INSTRUMENT (
  PLANNING_INSTRUMENT_ID,
  PLANNING_YEAR_ID,
  PLANNING_INSTRUMENT_TYPE
)
values (
  21,
  2,
  'VPR'
);

/* New input for volume PR / 2010 */
insert into DPL_PI_INPUT (
  PI_INPUT_ID,
  PLANNING_INSTRUMENT_ID,
  INPUT_NAME,
  IS_FINAL
)
values (
  210001,
  21,
  'Input 01',
  0
);

/* New version for the input for volume PR / 2010 */
insert into DPL_PI_VERSION (
  PI_VERSION_ID,
  PI_INPUT_ID,
  VERSION_NAME,
  IS_FINAL
)
values (
  210001,
  210001,
  'Variante 01',
  0
);

insert into DPL_PLANNING_SHEET (
  PLANNING_SHEET_ID,
  PI_VERSION_ID,
  STATE,
  DATA_SOURCE_TYPE
)
values (
  201,
  210001,
  'D',
  'AK'
);


commit;


