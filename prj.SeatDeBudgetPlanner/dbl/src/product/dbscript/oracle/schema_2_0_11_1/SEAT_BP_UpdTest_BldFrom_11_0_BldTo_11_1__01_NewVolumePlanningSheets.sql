/*
  Generation of planning sheets

  (c) 2011 Baader Computer, Eric Massague
*/

SET SERVEROUTPUT ON size 1000000;

declare
  type TEXT_ARRAY is table of nvarchar2(50);
  type VOLUME_FIGURE_LIST_TYPE is table of TEXT_ARRAY; 

  locVolumeFigureList VOLUME_FIGURE_LIST_TYPE;
  locCarModeCodes TEXT_ARRAY;
  locCustomerCategoryCodes TEXT_ARRAY;
  

  function findValueContextId(aCarModelCode IN varchar2, aCustomerCategoryCode IN varchar2, aValueContextType IN varchar2, aCCStructureId IN int) return int is
    locValueContextId int;                
  begin
    begin
    select vc.VALUE_CONTEXT_ID 
    into locValueContextId
    from LPL_VALUE_CONTEXT vc
         join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID and vc.VALUE_CONTEXT_TYPE = aValueContextType)
         left outer join LCA_CAR_MODEL cm on (cm.CAR_MODEL_ID = vl.CAR_MODEL_ID)
         left outer join V_CUSTOMER_CATEGORY_STRUCTURE ccs on (ccs.CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID and ccs.CC_STRUCTURE_ID = aCCStructureId)
    where ((cm.CAR_MODEL_CODE = aCarModelCode) or (cm.CAR_MODEL_ID is null and aCarModelCode = 'null')) and 
          ((ccs.CUSTOMER_CATEGORY_CODE = aCustomerCategoryCode) or (ccs.CUSTOMER_CATEGORY_ID is null and aCustomerCategoryCode = 'null'));
          
    return locValueContextId;
    EXCEPTION WHEN NO_DATA_FOUND THEN
      DBMS_OUTPUT.PUT_LINE ('The value context was not found for customer category code ' || aCustomerCategoryCode || ' and car model code ' || aCarModelCode || '.');

     raise;
    end;
  end;

  procedure createVolumePlanningSheet(aPlanningInstrumentVersionId IN int, aPlanningSheetId IN int, aPlanningSheetState in varchar2, aDataSourceType in varchar2, 
    aCCStructureId IN int, aVolumeFigureList IN VOLUME_FIGURE_LIST_TYPE, aCustomerCategoryCodes IN TEXT_ARRAY) is
    
    locPlanningSheetCount int;
    locYear int;
    locPlanningInstrumentType varchar2(10);
    locNewVolumeValueId int;
    locNewCCContextId int;
    locValueContextId int;
    locValue int;
    locVolumeFiguresSize int;
    
  begin
    ---> REMOVING POSSIBLE EXISTING DATA BEFORE INSERTING NEW PLANNING SHEET
    select count(PLANNING_SHEET_ID) into locPlanningSheetCount from DPL_PLANNING_SHEET where PLANNING_SHEET_ID = aPlanningSheetId;
    if (locPlanningSheetCount > 0) then
      for locAssistant in (select VOLUME_ASSISTANT_ID from DPL_VOLUME_ASSISTANT where PLANNING_SHEET_ID = aPlanningSheetId) loop
        for locForerunOrder in (select VA_FORERUN_ORDER_ID from DPL_VA_FORERUN_ORDER where VOLUME_ASSISTANT_ID = locAssistant.VOLUME_ASSISTANT_ID) loop
          for locForerunOrderItem in (select VA_FORERUN_ORDER_ITEM_ID from DPL_VA_FORERUN_ORDER_ITEM where VA_FORERUN_ORDER_ID = locForerunOrder.VA_FORERUN_ORDER_ID) loop
            delete from DPL_VA_FORERUN_ORDER_ITEM where VA_FORERUN_ORDER_ITEM_ID = locForerunOrderItem.VA_FORERUN_ORDER_ITEM_ID;
          end loop;
          delete from DPL_VA_FORERUN_ORDER where VA_FORERUN_ORDER_ID = locForerunOrder.VA_FORERUN_ORDER_ID;
        end loop;
        delete from DPL_VA_ORDER_STATUS_ITEM where VOLUME_ASSISTANT_ID = locAssistant.VOLUME_ASSISTANT_ID;
        delete from DPL_VA_OS_RELEVANCE where VOLUME_ASSISTANT_ID = locAssistant.VOLUME_ASSISTANT_ID;
      end loop;
      
      delete from DPL_PS_VOLUME_VALUE_HISTORY psvvh where exists (select 1 from DPL_PS_VOLUME_VALUE psvv where psvvh.PS_VOLUME_VALUE_ID = psvv.PS_VOLUME_VALUE_ID and PLANNING_SHEET_ID = aPlanningSheetId);  
      delete from DPL_PS_VOLUME_VALUE where PLANNING_SHEET_ID = aPlanningSheetId;
      delete from DPL_PS_USER_RELATION where PLANNING_SHEET_ID = aPlanningsheetId;
      delete from DPL_PS_CC_CONTEXT where PLANNING_SHEET_ID = aPlanningSheetId;
      delete from DPL_VOLUME_PLANNING_SHEET where PLANNING_SHEET_ID = aPlanningSheetId;
      delete from DPL_PLANNING_SHEET where PLANNING_SHEET_ID = aPlanningSheetId;
    end if;
    
    select py.YEAR, pi.PLANNING_INSTRUMENT_TYPE
    into locYear, locPlanningInstrumentType
    from DPL_PI_VERSION piv
         join DPL_PI_INPUT pii on (pii.PI_INPUT_ID = piv.PI_INPUT_ID)     
         join DPL_PLANNING_INSTRUMENT pi on (pi.PLANNING_INSTRUMENT_ID = pii.PLANNING_INSTRUMENT_ID)          
         join DPL_PLANNING_YEAR py on (py.PLANNING_YEAR_ID = pi.PLANNING_YEAR_ID)
    where piv.PI_VERSION_ID = aPlanningInstrumentVersionId;     
    
    ---> INSERTING THE NEW PLANNING SHEET DATA
    insert into DPL_PLANNING_SHEET (
      PLANNING_SHEET_ID, 
      PI_VERSION_ID, 
      STATE, 
      DATA_SOURCE_TYPE, 
      CC_STRUCTURE_ID,
      DELETED) 
    values (
      aPlanningSheetId, 
      aPlanningInstrumentVersionId, 
      aPlanningSheetState, 
      aDataSourceType, 
      aCCStructureId,
      0
    );
    
    insert into DPL_VOLUME_PLANNING_SHEET (
      PLANNING_SHEET_ID
    ) 
    values (
      aPlanningSheetId
    );
      
    select max(PS_VOLUME_VALUE_ID) into locNewVolumeValueId from DPL_PS_VOLUME_VALUE where PS_VOLUME_VALUE_ID < 1000000;
    if (locNewVolumeValueId is null) then
      locNewVolumeValueId := 0;
    end if;

    if (locPlanningInstrumentType = 'VPR') then
      locVolumeFiguresSize := 7;
    else
      locVolumeFiguresSize := 12;
    end if;
  
    /* Insert of volume figures */
    
    
    for i in aVolumeFigureList.first..aVolumeFigureList.last loop
     locValueContextId := findValueContextId(aVolumeFigureList(i)(1), aVolumeFigureList(i)(2), 'P', aCCStructureId);
     for j in 3..locVolumeFiguresSize loop
          locValue := aVolumeFigureList(i)(j);
          if (locValue is not null) then
            locNewVolumeValueId := locNewVolumeValueId + 1;
            if (locPlanningInstrumentType = 'VPR') then
              insert into DPL_PS_VOLUME_VALUE (PS_VOLUME_VALUE_ID, PLANNING_SHEET_ID, VALUE_CONTEXT_ID, YEAR, VALUE)
              values (locNewVolumeValueId, aPlanningSheetId, locValueContextId, locYear + j - 3, locValue);
            elsif (locPlanningInstrumentType = 'VB') then
              insert into DPL_PS_VOLUME_VALUE (PS_VOLUME_VALUE_ID, PLANNING_SHEET_ID, VALUE_CONTEXT_ID, MONTH, VALUE)
              values (locNewVolumeValueId, aPlanningSheetId, locValueContextId, trim(to_char(j-2, '09')), locValue);
            elsif (locPlanningInstrumentType = 'VFC') then
              insert into DPL_PS_VOLUME_VALUE (PS_VOLUME_VALUE_ID, PLANNING_SHEET_ID, VALUE_CONTEXT_ID, MONTH, VALUE, SERIAL_MODEL_PORTION)
              values (locNewVolumeValueId, aPlanningSheetId, locValueContextId, trim(to_char(j-2, '09')), locValue, locValue);
            end if;
          end if;
        end loop;
    end loop;
    
    
    select max(PS_CC_CONTEXT_ID) into locNewCCContextId from DPL_PS_CC_CONTEXT where PS_CC_CONTEXT_ID < 1000000;
    if (locNewCCContextId is null) then
      locNewCCContextId := 0;
    end if;
    
    /* Insert of planning customer categories */
    for i in aCustomerCategoryCodes.first..aCustomerCategoryCodes.last loop
      locNewCCContextId := locNewCCContextId + 1;
      
      insert into DPL_PS_CC_CONTEXT (
        PS_CC_CONTEXT_ID,
        PLANNING_SHEET_ID,
        CUSTOMER_CATEGORY_ID,
        ACTIVE,
        PLANNING_CUSTOMER_CATEGORY
      )
      select locNewCCContextId, aPlanningSheetId, ccs.CUSTOMER_CATEGORY_ID, 1, 1
      from V_CUSTOMER_CATEGORY_STRUCTURE ccs
      where ccs.CC_STRUCTURE_ID = aCCStructureId and ccs.CUSTOMER_CATEGORY_CODE = aCustomerCategoryCodes(i);
    end loop;
    
    
  end;

  function generateVolumeFigures(aCarModelCodes IN TEXT_ARRAY, aCustomerCategoryCodes IN TEXT_ARRAY, aSize IN int, aSeed IN int) return VOLUME_FIGURE_LIST_TYPE is
    locVolumeFigures VOLUME_FIGURE_LIST_TYPE;
    locVolumeArray TEXT_ARRAY;
  begin
    locVolumeFigures := VOLUME_FIGURE_LIST_TYPE();
    locVolumeFigures.extend(aCarModelCodes.count*aCustomerCategoryCodes.count);
  
    for i in aCarModelCodes.first..aCarModelCodes.last loop
      for j in aCustomerCategoryCodes.first..aCustomerCategoryCodes.last loop
        locVolumeArray := TEXT_ARRAY();
        locVolumeArray.extend(2+aSize);
        locVolumeArray(1) := aCarModelCodes(i);
        locVolumeArray(2) := aCustomerCategoryCodes(j);
        for k in 3..(aSize+2) loop
          locVolumeArray(k) := ((3+i)*(j mod 3)) + aSeed + ((k-3)*(k mod 2));
        end loop;
      
        locVolumeFigures((i-1)*aCustomerCategoryCodes.count + j) := locVolumeArray;
      end loop;
    end loop;
  
    return locVolumeFigures;
  end;


begin
  /* Planning year 2019 */
  
  insert into DPL_PLANNING_YEAR (
    PLANNING_YEAR_ID,
    YEAR
  )
  values (
    19,
    2019
  );

  /* Volume Forecast 2019 0+12 */
  
  insert into DPL_PLANNING_INSTRUMENT (
    PLANNING_INSTRUMENT_ID,
    PLANNING_YEAR_ID,
    PLANNING_INSTRUMENT_TYPE
  )
  values (
    193,
    19,
    'VFC'
  );

  insert into DPL_FORECAST_PI (
    FORECAST_PI_ID,
    PLANNING_INSTRUMENT_ID,
    FORECAST_PERIOD_TYPE
  )
  values (
    19301,
    193,
    'FC00'
  );
  
  insert into DPL_PI_INPUT (
    PI_INPUT_ID, 
    PLANNING_INSTRUMENT_ID, 
    INPUT_NAME, 
    IS_FINAL) 
  values (
    19301, 
    193, 
    'Input 01', 
    1);
    
  insert into DPL_FORECAST_PI_INPUT (
    PI_INPUT_ID,
    FORECAST_PI_ID
  )
  values (
    19301,
    19301
  );
    
  insert into DPL_PI_VERSION (
    PI_VERSION_ID, 
    PI_INPUT_ID, 
    VERSION_NAME, 
    IS_FINAL,
    IS_TRANSMITTED_TO_DWH)
  values (
    193011, 
    19301,
    'Variante 01', 
    1,
    0);

  locCarModeCodes := TEXT_ARRAY('KF1', '6J1', '6J5', '6J8', '1P1', '5P1', '5P5', '5P8', '3R2', '3R5', '710');
  locCustomerCategoryCodes := TEXT_ARRAY('PRIVAT', 'SERVICEP', 'DEMOCAR', 'CC1100', 'CC2100', 'CC2200', 'GK9000', 'CC2300', 'CC3000', 'CC4000', 'INTERN');
      
  locVolumeFigureList := generateVolumeFigures(locCarModeCodes, locCustomerCategoryCodes, 12, 35);
  createVolumePlanningSheet(193011, 6001, 'I', 'AK', 10000, locVolumeFigureList, locCustomerCategoryCodes);
 
  locVolumeFigureList := generateVolumeFigures(locCarModeCodes, locCustomerCategoryCodes, 12, 30);
  createVolumePlanningSheet(193011, 6002, 'I', 'AE', 10000, locVolumeFigureList, locCustomerCategoryCodes);

  locVolumeFigureList := generateVolumeFigures(locCarModeCodes, locCustomerCategoryCodes, 12, 25);
  createVolumePlanningSheet(193011, 6003, 'I', 'WS', 10000, locVolumeFigureList, locCustomerCategoryCodes);

  commit;
    
end;
/
