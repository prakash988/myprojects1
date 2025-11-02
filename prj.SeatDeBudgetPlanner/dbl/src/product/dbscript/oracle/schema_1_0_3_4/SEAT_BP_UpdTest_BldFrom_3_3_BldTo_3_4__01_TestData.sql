/*
  Generation of plannig instrument VKH PR 2010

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
       join DPL_PLANNING_INSTRUMENT pi on (i.PLANNING_INSTRUMENT_ID = pi.PLANNING_INSTRUMENT_ID)
  where pi.PLANNING_YEAR_ID = 2 and pi.PLANNING_INSTRUMENT_TYPE = 'VPR' and i.INPUT_NAME = 'Input 01' and v.VERSION_NAME = 'Variante 01' and
    exists (select 1 from DPL_PLANNING_SHEET ps where ps.PI_VERSION_ID = v.PI_VERSION_ID and ps.DATA_SOURCE_TYPE = 'AK');

  select vc.VALUE_CONTEXT_ID 
  into locAssistantValueContextId
  from LPL_VALUE_CONTEXT vc
       join LPL_VALUE_LEVEL vl on (vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID)
       join LCU_CUSTOMER_CATEGORY cc on (vl.CUSTOMER_CATEGORY_ID = cc.CUSTOMER_CATEGORY_ID)
   where vc.VALUE_CONTEXT_TYPE = 'S' and cc.CUSTOMER_CATEGORY_CODE = 'PRIVAT_1' and vl.CAR_MODEL_ID is null; 

  /* Insert new planning instrument - sales support FC for year 2010 */
  insert into DPL_PLANNING_INSTRUMENT (
    PLANNING_INSTRUMENT_ID,
    PLANNING_YEAR_ID,
    PLANNING_INSTRUMENT_TYPE
  )
  values (
    25,
    2,
    'TRIPR'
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
    250001,
    25,
    'Input 01',
    0,
    locVolumeBasisVersionId
  );
  
  
  /* New version for the input for sales support FC 0+12 / 2010 */
  insert into DPL_PI_VERSION (
    PI_VERSION_ID,
    PI_INPUT_ID,
    VERSION_NAME,
    IS_FINAL
  )
  values (
    250001,
    250001,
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
    2501,
    250001,
    'D',
    'AK'
  );
  
  insert into DPL_SS_PLANNING_SHEET (
    PLANNING_SHEET_ID,
    ROOT_CUSTOMER_CATEGORY_ID
  )
  values (
    2501,
    1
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
    250001,
    2501,
    locAssistantValueContextId,
    null,
    2010
  );
  
  insert into DPL_SS_ASSISTENT_ACTION (
    SS_ASSISTENT_ACTION_ID,
    SS_ASSISTENT_ID,
    ACTION_NAME,
    DATA_SOURCE_TYPE,
    SORT_ORDER
  )  
  values ( 
    250011,
    250001,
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
       ACTIVE,
       VERIFIED,
       APPLICATION_WARNING
     )
     values (
       25001100 + i,
       250011,
       locCarModel.CAR_MODEL_ID,
       1,
       1,
       0
     );

     insert into DPL_SS_ASSISTENT_TOTAL_ITEM (
       SS_ASSISTENT_TOTAL_ITEM_ID,
       SS_ASSISTENT_ID,
       CAR_MODEL_ID
     )
     values (
       25000100 + i,
       250001,
       locCarModel.CAR_MODEL_ID
     );
     
     i := i + 1;
  end loop;

  commit;
--  rollback;
end;





