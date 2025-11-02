/*
  Generation of plannig instrument VKH FC 2010

  (c) 2010 Baader Computer, Roman Kunovsky
*/
declare
  locVolumeBasisVersionId int;
  locAssistantValueContextId int;
  i int;

  cursor carModelCursor(aVolumeBasisVersionId IN int) is
    select distinct vl.CAR_MODEL_ID 
    from DPL_PS_VOLUME_VALUE psvv
         join DPL_PLANNING_SHEET ps on (ps.PLANNING_SHEET_ID = psvv.PLANNING_SHEET_ID)
         join LPL_VALUE_CONTEXT vc on (psvv.VALUE_CONTEXT_ID = vc.VALUE_CONTEXT_ID)
         join LPL_VALUE_LEVEL vl on (vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID)
    where vc.VALUE_CONTEXT_TYPE = 'P' and vl.CUSTOMER_CATEGORY_ID is null and ps.PI_VERSION_ID = aVolumeBasisVersionId
    order by vl.CAR_MODEL_ID;    


begin
  select v.PI_VERSION_ID
  into locVolumeBasisVersionId
  from DPL_PI_VERSION v
       join DPL_PI_INPUT i on (i.PI_INPUT_ID = v.PI_INPUT_ID)
       join DPL_FORECAST_PI_INPUT fi on (fi.PI_INPUT_ID = i.PI_INPUT_ID)
       join DPL_FORECAST_PI fpi on (fi.FORECAST_PI_ID = fpi.FORECAST_PI_ID)
       join DPL_PLANNING_INSTRUMENT pi on (fpi.PLANNING_INSTRUMENT_ID = pi.PLANNING_INSTRUMENT_ID)
  where pi.PLANNING_YEAR_ID = 2 and pi.PLANNING_INSTRUMENT_TYPE = 'VFC' and fpi.FORECAST_PERIOD_TYPE ='FC00' and i.INPUT_NAME = 'Input 01' and v.VERSION_NAME = 'Variante 01' and
    exists (select 1 from DPL_PLANNING_SHEET ps where ps.PI_VERSION_ID = v.PI_VERSION_ID and ps.DATA_SOURCE_TYPE = 'AK') and
    exists (select 1 from DPL_PLANNING_SHEET ps where ps.PI_VERSION_ID = v.PI_VERSION_ID and ps.DATA_SOURCE_TYPE = 'AE') and
    exists (select 1 from DPL_PLANNING_SHEET ps where ps.PI_VERSION_ID = v.PI_VERSION_ID and ps.DATA_SOURCE_TYPE = 'WS');


  select vc.VALUE_CONTEXT_ID 
  into locAssistantValueContextId
  from LPL_VALUE_CONTEXT vc
       join LPL_VALUE_LEVEL vl on (vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID)
       join LCU_CUSTOMER_CATEGORY cc on (vl.CUSTOMER_CATEGORY_ID = cc.CUSTOMER_CATEGORY_ID)
   where vc.VALUE_CONTEXT_TYPE = 'S' and cc.CUSTOMER_CATEGORY_CODE = 'CC1000' and vl.CAR_MODEL_ID is null; 

  /* Insert new planning instrument - sales support FC for year 2010 */
  insert into DPL_PLANNING_INSTRUMENT (
    PLANNING_INSTRUMENT_ID,
    PLANNING_YEAR_ID,
    PLANNING_INSTRUMENT_TYPE
  )
  values (
    24,
    2,
    'TRIFC'
  );
  
  /* Insert new planning instrument - sales support forecast 0+12 for year 2010 */
  insert into DPL_FORECAST_PI (
    FORECAST_PI_ID,
    PLANNING_INSTRUMENT_ID,
    FORECAST_PERIOD_TYPE
  )
  values (
    2400,
    24,
    'FC00'
  );
  
  /* New input for sales support FC 0+12 / 2010 */
  insert into DPL_PI_INPUT (
    PI_INPUT_ID,
    PLANNING_INSTRUMENT_ID,
    INPUT_NAME,
    IS_FINAL,
    VOLUME_BASIS_VERSION_ID
  )
  values (
    240001,
    24,
    'Input 01',
    0,
    locVolumeBasisVersionId
  );
  
  
  insert into DPL_FORECAST_PI_INPUT (
    PI_INPUT_ID,
    FORECAST_PI_ID
  )
  values (
    240001,
    2400
  );
  
  
  /* New version for the input for sales support FC 0+12 / 2010 */
  insert into DPL_PI_VERSION (
    PI_VERSION_ID,
    PI_INPUT_ID,
    VERSION_NAME,
    IS_FINAL
  )
  values (
    240001,
    240001,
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
    2401,
    240001,
    'D',
    'AK'
  );
  
  insert into DPL_SS_PLANNING_SHEET (
    PLANNING_SHEET_ID
  )
  values (
    2401
  );
  
  /* Creation of new sales support assistant */
  
  insert into DPL_SS_ASSISTENT (
    SS_ASSISTENT_ID,
    PLANNING_SHEET_ID,
    VALUE_CONTEXT_ID,
    MONTH,
    YEAR
  )
  values (
    1,
    2401,
    locAssistantValueContextId,
    '01',
    null
  );
  
  insert into DPL_SS_ASSISTENT_ACTION (
    SS_ASSISTENT_ACTION_ID,
    SS_ASSISTENT_ID,
    ACTION_NAME,
    DATA_SOURCE_TYPE,
    SORT_ORDER
  )  
  values ( 
    11,
    1,
    'Aktion 1',
    'AK',
    1
  );
  
  i := 0;
  for locCarModel in carModelCursor(locVolumeBasisVersionId) loop
     insert into DPL_SS_ASSISTENT_ACTION_ITEM (
       SS_ASSISTENT_ACTION_ITEM_ID,
       SS_ASSISTENT_ACTION_ID,
       CAR_MODEL_ID,
       VERIFIED
     )
     values (
       1100 + i,
       11,
       locCarModel.CAR_MODEL_ID,
       1
     );

     insert into DPL_SS_ASSISTENT_TOTAL_ITEM (
       SS_ASSISTENT_TOTAL_ITEM_ID,
       SS_ASSISTENT_ID,
       CAR_MODEL_ID,
       VERIFIED
     )
     values (
       100 + i,
       1,
       locCarModel.CAR_MODEL_ID,
       1
     );
     
     i := i + 1;
  end loop;

  commit;
end;





