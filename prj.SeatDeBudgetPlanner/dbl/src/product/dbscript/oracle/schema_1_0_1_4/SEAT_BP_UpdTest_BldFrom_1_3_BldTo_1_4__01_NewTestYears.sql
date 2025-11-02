/*
  Generation of plannig year 2007 and 2008

  (c) 2009 Baader Computer, Roman Kunovsky
*/

/* Insert new planning year 2007 */
insert into DPL_PLANNING_YEAR (
  PLANNING_YEAR_ID,
  YEAR
)
values (
  90007,
  2007
);

/* Insert new planning instrument - volume PR for year 2007 */
insert into DPL_PLANNING_INSTRUMENT (
  PLANNING_INSTRUMENT_ID,
  PLANNING_YEAR_ID,
  PLANNING_INSTRUMENT_TYPE
)
values (
  900071,
  90007,
  'VPR'
);

/* Insert new planning year 2008 */
insert into DPL_PLANNING_YEAR (
  PLANNING_YEAR_ID,
  YEAR
)
values (
  90008,
  2008
);

/* Insert new planning instrument - volume PR for year 2007 */
insert into DPL_PLANNING_INSTRUMENT (
  PLANNING_INSTRUMENT_ID,
  PLANNING_YEAR_ID,
  PLANNING_INSTRUMENT_TYPE
)
values (
  900081,
  90008,
  'VPR'
);

commit;


