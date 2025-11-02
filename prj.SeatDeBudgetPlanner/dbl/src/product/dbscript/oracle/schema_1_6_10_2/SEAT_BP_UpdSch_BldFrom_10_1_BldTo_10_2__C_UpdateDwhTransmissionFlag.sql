/*
  Updates the DWH transmission flag for existing planning sheets

  (c) 2012 Baader Computer, Roman Kunovsky
*/

declare
  locDwhTransmissionId int;

  cursor transmittedPlanningSheetCursor is
    select ps.PLANNING_SHEET_ID,coalesce(piv.CHANGE_DATE, current_date) as CHANGE_DATE, coalesce(piv.CHANGE_USER_ID, (select min(USER_ID) from DSY_USER)) as CHANGE_USER_ID
    from DPL_PLANNING_SHEET ps
         join DPL_VOLUME_PLANNING_SHEET vps on (vps.PLANNING_SHEET_ID = ps.PLANNING_SHEET_ID)
         join DPL_PI_VERSION piv on (piv.PI_VERSION_ID = ps.PI_VERSION_ID)
         join DPL_PI_INPUT pii on (pii.PI_INPUT_ID = piv.PI_INPUT_ID)
         left outer join DPL_FORECAST_PI_INPUT fpii on (pii.PI_INPUT_ID = fpii.PI_INPUT_ID)
         join DPL_PLANNING_INSTRUMENT pi on (pi.PLANNING_INSTRUMENT_ID = pii.PLANNING_INSTRUMENT_ID)
         left outer join DPL_FORECAST_PI fpi on (pi.PLANNING_INSTRUMENT_ID = fpi.PLANNING_INSTRUMENT_ID and fpi.FORECAST_PI_ID = fpii.FORECAST_PI_ID)
         join DPL_PLANNING_YEAR py on (py.PLANNING_YEAR_ID = pi.PLANNING_YEAR_ID)
    where (pi.PLANNING_INSTRUMENT_TYPE IN ('VPR', 'VB', 'VFC')) and (piv.IS_FINAL = 1) and
          (pii.INPUT_NAME =
              (SELECT MAX(pii2.INPUT_NAME)
               FROM DPL_PI_VERSION piv2
                    JOIN DPL_PI_INPUT pii2  ON (pii2.PI_INPUT_ID = piv2.PI_INPUT_ID)
                    LEFT OUTER JOIN DPL_FORECAST_PI_INPUT fpii2 ON (fpii2.PI_INPUT_ID = pii2.PI_INPUT_ID)
                    JOIN DPL_PLANNING_INSTRUMENT pi2 ON (pi2.PLANNING_INSTRUMENT_ID = pii2.PLANNING_INSTRUMENT_ID)
                    LEFT OUTER JOIN DPL_FORECAST_PI fpi2  ON (fpii2.FORECAST_PI_ID = fpi2.FORECAST_PI_ID AND fpi2.PLANNING_INSTRUMENT_ID = pi2.PLANNING_INSTRUMENT_ID)
               WHERE ((piv2.IS_FINAL = 1) and (((fpi.FORECAST_PI_ID IS NOT NULL)  AND (fpi.FORECAST_PI_ID = fpi2.FORECAST_PI_ID)) OR ((fpi.FORECAST_PI_ID IS NULL)
                     AND (pi.PLANNING_INSTRUMENT_ID  = pi2.PLANNING_INSTRUMENT_ID))))
          ));
          
begin
  locDwhTransmissionId := 1;
  
  for locPlanningSheet in transmittedPlanningSheetCursor loop
    
    insert into DPL_VPS_DWH_TRANSMISSION (
      VPS_DWH_TRANSMISSION_ID,
      PLANNING_SHEET_ID,
      IS_TRANSMITTED,
      DWH_TRANSMISSION_DATE,
      DWH_TRANSMISSION_USER_ID
    )
    values (
      locDwhTransmissionId,
      locPlanningSheet.PLANNING_SHEET_ID,
      1,
      locPlanningSheet.CHANGE_DATE,
      locPlanningSheet.CHANGE_USER_ID
    );
  
    update DPL_VOLUME_PLANNING_SHEET
    set LAST_DWH_TRANSMISSION_ID = locDwhTransmissionId
    where PLANNING_SHEET_ID = locPlanningSheet.PLANNING_SHEET_ID;
  
    locDwhTransmissionId := locDwhTransmissionId + 1;
  end loop;

  commit;
end;
