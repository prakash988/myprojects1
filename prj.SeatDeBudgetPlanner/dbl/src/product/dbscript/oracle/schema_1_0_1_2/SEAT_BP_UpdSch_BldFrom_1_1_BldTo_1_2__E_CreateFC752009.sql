
/* Insert new planning instrument - volume forecast 7+5 for year 2009 */

  insert into DPL_FORECAST_PI (
    FORECAST_PI_ID,
    PLANNING_INSTRUMENT_ID,
    FORECAST_PERIOD_TYPE
  )
  values (
    1007,
    10,
    'FC07'
  );


/* New input for FC 7+5 / 2009 */
  insert into DPL_PI_INPUT (
    PI_INPUT_ID,
    PLANNING_INSTRUMENT_ID,
    INPUT_NAME,
    IS_FINAL
  )
  values (
    100701,
    10,
    'Input 01',
    0
  );

  insert into DPL_FORECAST_PI_INPUT (
    PI_INPUT_ID,
    FORECAST_PI_ID
  )
  values (
    100701,
    1007
  );

/* New version for the input for FC 7+5 / 2009 */
  insert into DPL_PI_VERSION (
    PI_VERSION_ID,
    PI_INPUT_ID,
    VERSION_NAME,
    IS_FINAL
  )
  values (
    100701,
    100701,
    'Variante 01',
    0
  );

commit;
