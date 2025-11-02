/*
  Inserts the test data

  (c) 2022 Baader Computer, Roman Kunovsky
*/

/* Volume Forecast 2019 1+11 */
  
  insert into DPL_FORECAST_PI (
    FORECAST_PI_ID,
    PLANNING_INSTRUMENT_ID,
    FORECAST_PERIOD_TYPE
  )
  values (
    19302,
    193,
    'FC01'
  );


insert into DPL_PI_INPUT (
    PI_INPUT_ID, 
    PLANNING_INSTRUMENT_ID, 
    INPUT_NAME, 
    IS_FINAL) 
  values (
    19302, 
    193, 
    'Input 01', 
    0);
    
  insert into DPL_FORECAST_PI_INPUT (
    PI_INPUT_ID,
    FORECAST_PI_ID
  )
  values (
    19302,
    19302
  );
    
  insert into DPL_PI_VERSION (
    PI_VERSION_ID, 
    PI_INPUT_ID, 
    VERSION_NAME, 
    IS_FINAL,
    IS_TRANSMITTED_TO_DWH)
  values (
    193021, 
    19302,
    'Variante 01', 
    0,
    0);

commit;
