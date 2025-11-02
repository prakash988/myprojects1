create or replace function CONVERTORDERSTATUS(aSeatOrderStatusCode in number) return nvarchar2 is
begin
  if aSeatOrderStatusCode = 1900 then
    return 'DT';
  elsif aSeatOrderStatusCode = 2100 then
    return 'AD';
  elsif aSeatOrderStatusCode = 200 then
    return 'OD';
  elsif aSeatOrderStatusCode = 300 then
    return 'SH';
  elsif aSeatOrderStatusCode = 600 then
    return 'IT';
  elsif aSeatOrderStatusCode = 800 then
    return 'IM';
  elsif aSeatOrderStatusCode = 1800 then
    return 'DR';
  elsif aSeatOrderStatusCode = 500 then
    return 'PR';
  elsif aSeatOrderStatusCode = 400 then
    return 'IP';
  elsif aSeatOrderStatusCode = 280 then
    return 'SH';
  else 
    return 'XX';
  end if;
end CONVERTORDERSTATUS;
/

 SET SERVEROUTPUT ON size 1000000;

declare
  locPlanningInstrumentId int;
  locPlanningYearId int;
  locFcPlanningInstrumentId int;
  locInputId int;
  locVersionId int;
  locPlanningSheetId int;
  locVolumeAssistantId int;
  locOrderStatusItemId int;
  locOrderStatusRelevanceId int;
  locForerunOrderItemId int;
  locValueContextId int;
  locCustomerCategoryId int;
  locCarModelId int;
  locMonthIndex int;
  locCarModelContextId int;
  locCountCarModel int;
  
  locCursorOrderStatusYear int;
  locCursorOrderStatusMonth int;
  
  cursor SCHEDULED_ORDER_STATUS_CURSOR(aYear in int, aMonth in int) is 
   select sum(VALUE) as VALUE, sum(SPECIAL_MODEL_PORTION) as SPECIAL_MODEL_PORTION, sum(SERIAL_MODEL_PORTION) as SERIAL_MODEL_PORTION, CAR_MODEL_CODE, 
    CUSTOMER_CATEGORY_CODE, CONVERTORDERSTATUS(ORDER_STATUS) as ORDER_STATUS, substr(SCHEDULED_WEEK_YEAR,1,4) as YEAR, substr(SCHEDULED_WEEK_YEAR,5,2) as WEEK
      from V_ESR_DWH_ORDER_STATUS
        where CONVERTORDERSTATUS(ORDER_STATUS) = 'SH' and CONVERTORDERSTATUS(ORDER_STATUS) <> 'XX' and MONTH = aMonth and YEAR = aYear
          group by CAR_MODEL_CODE,CUSTOMER_CATEGORY_CODE,CONVERTORDERSTATUS(ORDER_STATUS),SCHEDULED_WEEK_YEAR;
  
  locScheduledOrderStatus SCHEDULED_ORDER_STATUS_CURSOR%rowtype;
  
  cursor NON_SCHDLD_ORDER_STATUS_CRSR(aYear in int, aMonth in int) is 
   select sum(VALUE) as VALUE, sum(SPECIAL_MODEL_PORTION) as SPECIAL_MODEL_PORTION, sum(SERIAL_MODEL_PORTION) as SERIAL_MODEL_PORTION, 
      CAR_MODEL_CODE, CUSTOMER_CATEGORY_CODE, CONVERTORDERSTATUS(ORDER_STATUS) as ORDER_STATUS
      from V_ESR_DWH_ORDER_STATUS
        where CONVERTORDERSTATUS(ORDER_STATUS) <> 'SH' and CONVERTORDERSTATUS(ORDER_STATUS) <> 'XX' and MONTH = aMonth and YEAR = aYear
          group by CAR_MODEL_CODE,CUSTOMER_CATEGORY_CODE,CONVERTORDERSTATUS(ORDER_STATUS);
  
  locNonScheduledOrderStatus NON_SCHDLD_ORDER_STATUS_CRSR%rowtype;
  
  cursor SCHEDULED_RELEVANCE_CURSOR(aVolumeAssistantId in int) is 
    select sum(VALUE) as value, ORDER_STATUS, SCHEDULED_WEEK, SCHEDULED_YEAR
      from DPL_VA_ORDER_STATUS_ITEM
        where ORDER_STATUS = 'SH' and VOLUME_ASSISTANT_ID = aVolumeAssistantId
        group by ORDER_STATUS, SCHEDULED_WEEK, SCHEDULED_YEAR;
    
  locScheduledStatusRelevance SCHEDULED_RELEVANCE_CURSOR%rowtype;
  
  cursor NON_SCHEDULED_RELEVANCE_CURSOR(aVolumeAssistantId in int) is 
    select sum(VALUE) as value, ORDER_STATUS 
      from DPL_VA_ORDER_STATUS_ITEM 
        where ORDER_STATUS <> 'SH' and VOLUME_ASSISTANT_ID = aVolumeAssistantId
        group by ORDER_STATUS;
    
  locNonScheduledStatusRelevance NON_SCHEDULED_RELEVANCE_CURSOR%rowtype;
  
  type CUSTOMER_CATEGORY_ARRAY is varying array(5) of number;
  locPlanningCustomerCategories CUSTOMER_CATEGORY_ARRAY;
  
function switchMonthIndexValue(aMonthIndex in int)  return int is locMonthIndex int;
begin
  if aMonthIndex = 1 then
    return 2;
  elsif aMonthindex = 2 then
    return 1;
  end if;
end;


function planningSheetContainsCarModel(aCarModelCode in nvarchar2) return int is locCarModelId int;
  begin
    locCarModelId := 0;
    
    select count(cm.CAR_MODEL_ID) into locCarModelId 
      from LCA_CAR_MODEL cm 
      join LCA_CAR_MODEL_CONTEXT cmc on (cm.CAR_MODEL_ID = cmc.CAR_MODEL_ID)
      join DPL_PLANNING_YEAR py on (cmc.YEAR = py.YEAR)
      left outer join DPL_PLANNING_INSTRUMENT pi on (pi.PLANNING_INSTRUMENT_TYPE = cmc.PLANNING_INSTRUMENT_TYPE)
      where cm.CAR_MODEL_CODE = aCarModelCode and cmc.YEAR = (select YEAR  from DPL_PLANNING_YEAR where PLANNING_YEAR_ID = locPlanningYearId) and
        (pi.PLANNING_INSTRUMENT_TYPE = (select PLANNING_INSTRUMENT_TYPE  from DPL_PLANNING_INSTRUMENT 
                                          where PLANNING_INSTRUMENT_ID = locPlanningInstrumentId) or  pi.PLANNING_INSTRUMENT_TYPE is null);
    
    if locCarModelId = 1 then
      return 1;
    end if;
    return locCarModelId;
  end;
  
function isPlanningCustomerCategory(aCustomerCategoryCode in nvarchar2) return int is locCustomerCategoryId int;  
  begin
    locCustomerCategoryId := 0;
    select count(cc.CUSTOMER_CATEGORY_ID) into locCustomerCategoryId 
      from LCU_CUSTOMER_CATEGORY cc
        join LCU_CC_STRUCTURE_ITEM si on (cc.CUSTOMER_CATEGORY_ID = si.CUSTOMER_CATEGORY_ID)
        join DPL_PS_CC_CONTEXT co on (cc.CUSTOMER_CATEGORY_ID = co.CUSTOMER_CATEGORY_ID)
        where (cc.CUSTOMER_CATEGORY_CODE = aCustomerCategoryCode or si.CUSTOMER_CATEGORY_CODE = aCustomerCategoryCode) and 
          co.PLANNING_SHEET_ID = 4501 and co.PLANNING_CUSTOMER_CATEGORY = 1 and co.ACTIVE = 1 and si.CC_STRUCTURE_ID = 3000;
        
    if(locCustomerCategoryId = 1) then
      return 1;
    end if;
    return 0;
  end;

function findValueContext(aCarModelCode in nvarchar2, aCustomerCategoryCode in nvarchar2) return int is locValueContextId int;
  begin
    
    select vc.VALUE_CONTEXT_ID into locValueContextId from LPL_VALUE_CONTEXT vc 
      join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID and vc.VALUE_CONTEXT_TYPE = 'P')
      join LCA_CAR_MODEL cm on (cm.CAR_MODEL_ID = vl.CAR_MODEL_ID)
      join LCU_CUSTOMER_CATEGORY cc on (cc.CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID)
      left outer join LCU_CC_STRUCTURE_ITEM si on (cc.CUSTOMER_CATEGORY_ID = si.CUSTOMER_CATEGORY_ID and CC_STRUCTURE_ID = 3000)
        where cm.CAR_MODEL_CODE = aCarModelCode and (cc.CUSTOMER_CATEGORY_CODE = aCustomerCategoryCode or si.CUSTOMER_CATEGORY_CODE = aCustomerCategoryCode);
    return locValueContextId;
  end;
  
function findCarModelContextId(aCarModelCode in nvarchar2) return int is locCarModelContextId int;
  begin
    
    select vc.VALUE_CONTEXT_ID into locCarModelContextId from LPL_VALUE_CONTEXT vc 
      join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID and vc.VALUE_CONTEXT_TYPE = 'P')
      join LCA_CAR_MODEL cm on (cm.CAR_MODEL_ID = vl.CAR_MODEL_ID)
      left outer join LCU_CUSTOMER_CATEGORY cc on (cc.CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID)
      left outer join LCU_CC_STRUCTURE_ITEM si on (cc.CUSTOMER_CATEGORY_ID = si.CUSTOMER_CATEGORY_ID and CC_STRUCTURE_ID = 3000)
        where cm.CAR_MODEL_CODE = aCarModelCode and (cc.CUSTOMER_CATEGORY_CODE is null and si.CUSTOMER_CATEGORY_CODE is null);
    return locCarModelContextId;
  end;
  
begin
  locPlanningInstrumentId := 28;
  locPlanningYearId :=50000000;
  locFcPlanningInstrumentId := 2402;
  locInputId := 280001;
  locVersionId := 320001;
  locPlanningSheetId := 4501;
  
  locVolumeAssistantId := 1;
  locOrderStatusItemId := 1;
  locOrderStatusRelevanceId := 1;
  locForerunOrderItemId := 1;
  locMonthIndex := 1;
  
  locCursorOrderStatusYear := 2011;
  locCursorOrderStatusMonth := 8;
  
  locPlanningCustomerCategories := CUSTOMER_CATEGORY_ARRAY(1, 5, 63, 38, 49);
  
  /* REMOVING DATA*/
  delete from DPL_VA_FORERUN_ORDER_ITEM where VA_FORERUN_ORDER_ID in (1,2);
  delete from DPL_VA_FORERUN_ORDER where VA_FORERUN_ORDER_ID between 1 and 2;
  delete from DPL_VA_ORDER_STATUS_ITEM where VOLUME_ASSISTANT_ID = locVolumeAssistantId;
  delete from DPL_VA_ORDER_STATUS_RELEVANCE where VOLUME_ASSISTANT_ID = locVolumeAssistantId;
  delete from DPL_VOLUME_ASSISTANT where VOLUME_ASSISTANT_ID = locVolumeAssistantId;
  delete from DPL_PS_CC_CONTEXT where PLANNING_SHEET_ID = locPlanningSheetId;
  delete from DPL_PS_USER_RELATION where PLANNING_SHEET_ID = locPlanningSheetId;
  delete from DPL_VOLUME_PLANNING_SHEET where PLANNING_SHEET_ID = locPlanningSheetId;
  delete from DPL_PLANNING_SHEET where PLANNING_SHEET_ID = locPlanningSheetId;
  delete from DPL_PI_VERSION where PI_VERSION_ID = locVersionId;
  delete from DPL_FORECAST_PI_INPUT where PI_INPUT_ID = locInputId and FORECAST_PI_ID = locFcPlanningInstrumentId;
  delete from DPL_PI_INPUT where PI_INPUT_ID = locInputId;
  delete from DPL_FORECAST_PI where FORECAST_PI_ID = locFcPlanningInstrumentId;
  delete from DPL_PLANNING_INSTRUMENT where PLANNING_INSTRUMENT_ID = locPlanningInstrumentId;
  
  -- update V_ESR_DWH_ORDER_STATUS set ORDER_STATUS = 300 where ORDER_STATUS = 280;

  /* CREATING DATA - VFC 2011 0+12 */
  insert into DPL_PLANNING_INSTRUMENT(PLANNING_INSTRUMENT_ID,PLANNING_YEAR_ID,PLANNING_INSTRUMENT_TYPE) values (locPlanningInstrumentId,locPlanningYearId,'VFC');
  insert into DPL_FORECAST_PI(FORECAST_PI_ID,PLANNING_INSTRUMENT_ID,FORECAST_PERIOD_TYPE) values (locFcPlanningInstrumentId,locPlanningInstrumentId,'FC00');
  insert into DPL_PI_INPUT(PI_INPUT_ID,PLANNING_INSTRUMENT_ID,INPUT_NAME,IS_FINAL,INPUT_COMMENT) values (locInputId,locPlanningInstrumentId,'Input 01',0,'VFC Assistants');
  insert into DPL_FORECAST_PI_INPUT(PI_INPUT_ID, FORECAST_PI_ID) values (locInputId,locFcPlanningInstrumentId);
  insert into DPL_PI_VERSION(PI_VERSION_ID,PI_INPUT_ID,VERSION_NAME,IS_FINAL,VERSION_COMMENT) values (locVersionId,locInputId,'Version 01',0,'VFC with assistants');
  insert into DPL_PLANNING_SHEET(PLANNING_SHEET_ID,PI_VERSION_ID,STATE, DATA_SOURCE_TYPE,DESCRIPTION,CC_STRUCTURE_ID) values(locPlanningSheetId,locVersionId,'D','AK','Volume Forecast planning sheet with assistant', 3000);
  insert into DPL_VOLUME_PLANNING_SHEET(PLANNING_SHEET_ID) values(locPlanningSheetId);
  
  insert into DPL_PS_CC_CONTEXT(PS_CC_CONTEXT_ID,PLANNING_SHEET_ID,CUSTOMER_CATEGORY_ID,ACTIVE,PLANNING_CUSTOMER_CATEGORY) values(126,locPlanningSheetId,locPlanningCustomerCategories(1),1,1);
  insert into DPL_PS_CC_CONTEXT(PS_CC_CONTEXT_ID,PLANNING_SHEET_ID,CUSTOMER_CATEGORY_ID,ACTIVE,PLANNING_CUSTOMER_CATEGORY) values(127,locPlanningSheetId,locPlanningCustomerCategories(2),1,1);
  insert into DPL_PS_CC_CONTEXT(PS_CC_CONTEXT_ID,PLANNING_SHEET_ID,CUSTOMER_CATEGORY_ID,ACTIVE,PLANNING_CUSTOMER_CATEGORY) values(128,locPlanningSheetId,locPlanningCustomerCategories(3),1,1);
  insert into DPL_PS_CC_CONTEXT(PS_CC_CONTEXT_ID,PLANNING_SHEET_ID,CUSTOMER_CATEGORY_ID,ACTIVE,PLANNING_CUSTOMER_CATEGORY) values(129,locPlanningSheetId,locPlanningCustomerCategories(4),1,1);
  insert into DPL_PS_CC_CONTEXT(PS_CC_CONTEXT_ID,PLANNING_SHEET_ID,CUSTOMER_CATEGORY_ID,ACTIVE,PLANNING_CUSTOMER_CATEGORY) values(130,locPlanningSheetId,locPlanningCustomerCategories(5),1,1);
  
  insert into DPL_VOLUME_ASSISTANT(VOLUME_ASSISTANT_ID,PLANNING_SHEET_ID) values(locVolumeAssistantId,locPlanningSheetId);
  
  
  for locScheduledOrderStatus in SCHEDULED_ORDER_STATUS_CURSOR(locCursorOrderStatusYear, locCursorOrderStatusMonth)
  loop
    locCustomerCategoryId := isPlanningCustomerCategory(locScheduledOrderStatus.CUSTOMER_CATEGORY_CODE);
    locCarModelId := planningSheetContainsCarModel(locScheduledOrderStatus.CAR_MODEL_CODE);
    
    if locCustomerCategoryId = 1 and locCarModelId = 1 then
      
      locValueContextId := findValueContext(locScheduledOrderStatus.CAR_MODEL_CODE, locScheduledOrderStatus.CUSTOMER_CATEGORY_CODE);
      insert into DPL_VA_ORDER_STATUS_ITEM(VA_ORDER_STATUS_ITEM_ID,VOLUME_ASSISTANT_ID,VALUE_CONTEXT_ID,ORDER_STATUS,SCHEDULED_YEAR,SCHEDULED_WEEK,VALUE,SERIAL_MODEL_PORTION,SPECIAL_MODEL_PORTION)
        values (locOrderStatusItemId,locVolumeAssistantId,locValueContextId, locScheduledOrderStatus.ORDER_STATUS, locScheduledOrderStatus.YEAR, 
                locScheduledOrderStatus.WEEK, locScheduledOrderStatus.VALUE, locScheduledOrderStatus.SERIAL_MODEL_PORTION, locScheduledOrderStatus.SPECIAL_MODEL_PORTION);
      locOrderStatusItemId := locOrderStatusItemId + 1;
      
      locCarModelContextId := findCarModelContextId(locScheduledOrderStatus.CAR_MODEL_CODE);
      select count(VA_ORDER_STATUS_ITEM_ID) into locCountCarModel from DPL_VA_ORDER_STATUS_ITEM where VALUE_CONTEXT_ID = locCarModelContextId 
        and ORDER_STATUS = locScheduledOrderStatus.ORDER_STATUS and SCHEDULED_YEAR = locScheduledOrderStatus.YEAR and SCHEDULED_WEEK = locScheduledOrderStatus.WEEK;
      if locCountCarModel = 0 then
        insert into DPL_VA_ORDER_STATUS_ITEM(VA_ORDER_STATUS_ITEM_ID,VOLUME_ASSISTANT_ID,VALUE_CONTEXT_ID,ORDER_STATUS,SCHEDULED_YEAR,SCHEDULED_WEEK,VALUE,SERIAL_MODEL_PORTION,SPECIAL_MODEL_PORTION)
        values (locOrderStatusItemId, locVolumeAssistantId, locCarModelContextId, locScheduledOrderStatus.ORDER_STATUS,locScheduledOrderStatus.YEAR, 
                locScheduledOrderStatus.WEEK, locScheduledOrderStatus.VALUE, locScheduledOrderStatus.SERIAL_MODEL_PORTION, locScheduledOrderStatus.SPECIAL_MODEL_PORTION);
        locOrderStatusItemId := locOrderStatusItemId + 1; 
        
      elsif locCountCarModel = 1 then
        update DPL_VA_ORDER_STATUS_ITEM set VALUE = (VALUE + locScheduledOrderStatus.VALUE) where VALUE_CONTEXT_ID = locCarModelContextId;
        update DPL_VA_ORDER_STATUS_ITEM set SERIAL_MODEL_PORTION = (SERIAL_MODEL_PORTION + locScheduledOrderStatus.SERIAL_MODEL_PORTION) where VALUE_CONTEXT_ID = locCarModelContextId;
        update DPL_VA_ORDER_STATUS_ITEM set SPECIAL_MODEL_PORTION = (SPECIAL_MODEL_PORTION + locScheduledOrderStatus.SPECIAL_MODEL_PORTION) where VALUE_CONTEXT_ID = locCarModelContextId;
      end if;
    end if;
  end loop;
  
  for locNonScheduledOrderStatus in NON_SCHDLD_ORDER_STATUS_CRSR(locCursorOrderStatusYear, locCursorOrderStatusMonth)
  loop
    locCustomerCategoryId := isPlanningCustomerCategory(locNonScheduledOrderStatus.CUSTOMER_CATEGORY_CODE);
    locCarModelId := planningSheetContainsCarModel(locNonScheduledOrderStatus.CAR_MODEL_CODE);
    
    if locCustomerCategoryId = 1 and locCarModelId = 1 then
      
      locValueContextId := findValueContext(locNonScheduledOrderStatus.CAR_MODEL_CODE, locNonScheduledOrderStatus.CUSTOMER_CATEGORY_CODE);
      insert into DPL_VA_ORDER_STATUS_ITEM(VA_ORDER_STATUS_ITEM_ID,VOLUME_ASSISTANT_ID,VALUE_CONTEXT_ID,ORDER_STATUS,SCHEDULED_YEAR,SCHEDULED_WEEK,VALUE,SERIAL_MODEL_PORTION,SPECIAL_MODEL_PORTION)
        values (locOrderStatusItemId, locVolumeAssistantId, locValueContextId, locNonScheduledOrderStatus.ORDER_STATUS, null, 
                null, locNonScheduledOrderStatus.VALUE, locNonScheduledOrderStatus.SERIAL_MODEL_PORTION, locNonScheduledOrderStatus.SPECIAL_MODEL_PORTION);
      locOrderStatusItemId := locOrderStatusItemId + 1;
      
      locCarModelContextId := findCarModelContextId(locNonScheduledOrderStatus.CAR_MODEL_CODE);
      select count(VA_ORDER_STATUS_ITEM_ID) into locCountCarModel from DPL_VA_ORDER_STATUS_ITEM where VALUE_CONTEXT_ID = locCarModelContextId and ORDER_STATUS = locNonScheduledOrderStatus.ORDER_STATUS;
      if locCountCarModel = 0 then
        insert into DPL_VA_ORDER_STATUS_ITEM(VA_ORDER_STATUS_ITEM_ID,VOLUME_ASSISTANT_ID,VALUE_CONTEXT_ID,ORDER_STATUS,SCHEDULED_YEAR,SCHEDULED_WEEK,VALUE,SERIAL_MODEL_PORTION,SPECIAL_MODEL_PORTION)
        values (locOrderStatusItemId, locVolumeAssistantId, locCarModelContextId, locNonScheduledOrderStatus.ORDER_STATUS, null, 
                null, locNonScheduledOrderStatus.VALUE, locNonScheduledOrderStatus.SERIAL_MODEL_PORTION, locNonScheduledOrderStatus.SPECIAL_MODEL_PORTION);
        locOrderStatusItemId := locOrderStatusItemId + 1; 
        
      elsif locCountCarModel = 1 then
        update DPL_VA_ORDER_STATUS_ITEM set VALUE = (VALUE + locNonScheduledOrderStatus.VALUE) where VALUE_CONTEXT_ID = locCarModelContextId;
        update DPL_VA_ORDER_STATUS_ITEM set SERIAL_MODEL_PORTION = (SERIAL_MODEL_PORTION + locNonScheduledOrderStatus.SERIAL_MODEL_PORTION) where VALUE_CONTEXT_ID = locCarModelContextId;
        update DPL_VA_ORDER_STATUS_ITEM set SPECIAL_MODEL_PORTION = (SPECIAL_MODEL_PORTION + locNonScheduledOrderStatus.SPECIAL_MODEL_PORTION) where VALUE_CONTEXT_ID = locCarModelContextId;
      end if;
    end if;
  end loop;
  
  dbms_output.put_line('*** Insert scheduled order status relevance ***');
  for locScheduledOrderRelevance in SCHEDULED_RELEVANCE_CURSOR(locVolumeAssistantId)
  loop
    locMonthIndex := switchMonthIndexValue(locMonthIndex);
    if locMonthIndex > 0 then
      dbms_output.put_line('DPL_VA_ORDER_STATUS_RELEVANCE [' || locOrderStatusRelevanceId || ', ' || locVolumeAssistantId || ', ' || locScheduledOrderRelevance.ORDER_STATUS || ', ' || 
          locScheduledOrderRelevance.SCHEDULED_YEAR || ', ' || locScheduledOrderRelevance.SCHEDULED_WEEK || ', ' || locMonthIndex || ']');
    
      insert into DPL_VA_ORDER_STATUS_RELEVANCE(VA_ORDER_STATUS_RELEVANCE_ID,VOLUME_ASSISTANT_ID,ORDER_STATUS,SCHEDULED_YEAR,SCHEDULED_WEEK,MONTH_INDEX)
          values(locOrderStatusRelevanceId, locVolumeAssistantId, locScheduledOrderRelevance.ORDER_STATUS, 
          locScheduledOrderRelevance.SCHEDULED_YEAR, locScheduledOrderRelevance.SCHEDULED_WEEK, locMonthIndex);
    locOrderStatusRelevanceId := locOrderStatusRelevanceId + 1;
    end if;
  end loop;
  
  dbms_output.put_line('*** Insert non scheduled order status relevance ***');
  for locNonScheduledOrderRelevance in NON_SCHEDULED_RELEVANCE_CURSOR(locVolumeAssistantId)
  loop
    locMonthIndex := switchMonthIndexValue(locMonthIndex);
    if locMonthIndex > 0 then
      dbms_output.put_line('DPL_VA_ORDER_STATUS_RELEVANCE [' || locOrderStatusRelevanceId || ', ' || locVolumeAssistantId || ', ' || locNonScheduledOrderRelevance.ORDER_STATUS || ', ' || 
          'null' || ', ' || 'null' || ', ' || locMonthIndex || ']');
      
      insert into DPL_VA_ORDER_STATUS_RELEVANCE(VA_ORDER_STATUS_RELEVANCE_ID,VOLUME_ASSISTANT_ID,ORDER_STATUS,SCHEDULED_YEAR,SCHEDULED_WEEK,MONTH_INDEX)
            values(locOrderStatusRelevanceId, locVolumeAssistantId, locNonScheduledOrderRelevance.ORDER_STATUS, null, null, locMonthIndex);
      locOrderStatusRelevanceId := locOrderStatusRelevanceId + 1;
    end if;
  end loop;
  
  /* FORERUN ORDERS DATA */
  insert into DPL_VA_FORERUN_ORDER(VA_FORERUN_ORDER_ID,VOLUME_ASSISTANT_ID,MONTH_INDEX) values(1,1,1);
  insert into DPL_VA_FORERUN_ORDER(VA_FORERUN_ORDER_ID,VOLUME_ASSISTANT_ID,MONTH_INDEX) values(2,1,2);
  
  /* FIRST MONTH */
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(1,1,613,29,17,null,23,null,37,10,27);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(2,1,616,4,6,null,3,null,9,4,5);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(3,1,620,6,null,50,5,null,7,2,5);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(4,1,1488,9,7,null,7,null,11,5,6);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(5,1,653,2,null,50,3,null,5,null,5);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(6,1,664,8,null,null,5,null,5,2,3);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(7,1,614,31,23,null,21,null,24,15,9);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(8,1,666,3,3,null,4,null,2,2,null);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(9,1,670,6,5,null,null,50,11,8,3);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(10,1,1491,8,6,null,6,null,4,4,null);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(11,1,703,5,7,null,null,20,7,1,6);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(12,1,714,9,2,null,7,null,null,null,null);
  
  /* SECOND MONTH */
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(13,2,613,8,6,null,14,null,23,3,20);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(14,2,616,2,2,null,2,null,7,5,2);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(15,2,620,2,null,50,1,null,6,2,4);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(16,2,1488,1,3,null,2,null,9,2,7);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(17,2,653,2,null,50,2,null,3,1,2);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(18,2,664,1,3,null,7,null,-2,3,-5);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(19,2,614,9,9,null,1,null,15,8,7);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(20,2,666,1,2,null,1,null,1,1,null);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(21,2,670,2,1,null,null,50,9,5,4);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(22,2,1491,1,3,null,2,null,3,2,1);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(23,2,703,4,2,null,null,100,3,null,3);
  insert into DPL_VA_FORERUN_ORDER_ITEM(VA_FORERUN_ORDER_ITEM_ID,VA_FORERUN_ORDER_ID,VALUE_CONTEXT_ID,VOLUME_VALUE_FROM_OS,VOLUME_VALUE_FROM_UIS,VOLUME_VALUE_RATE_FROM_UIS,VOLUME_VALUE_FROM_UDS,VOLUME_VALUE_RATE_FROM_UDS,UDS_VALUE,UDS_SERIAL_MODEL_PORTION,UDS_SPECIAL_MODEL_PORTION) values(24,2,714,1,1,null,1,null,-1,null,-1);

    
 -- rollback;
 commit;
end;
/

drop function CONVERTORDERSTATUS;
/
