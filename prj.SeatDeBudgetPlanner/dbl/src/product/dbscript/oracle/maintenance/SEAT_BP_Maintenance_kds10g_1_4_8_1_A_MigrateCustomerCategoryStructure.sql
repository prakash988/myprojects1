declare
type ID_ARRAY is table of number;
locValue ID_ARRAY;


-- Deletes no longer necessary values in a planning sheet before changing the customer category structure
function deleteUnnecessaryValues(aPlanningSheetId in int, aPlanningInstrumentType in nvarchar2, 
  aPlanningSheetType in nvarchar2, aForecastPeriodType in nvarchar2) return int is
locForecastPeriodType nvarchar2(5);
locOldStructureId int;
locIstCarModelContextIds DPL_PS_VOLUME_VALUE.VALUE_CONTEXT_ID%type;
locIstNonCarModelContextIds DPL_PS_VOLUME_VALUE.VALUE_CONTEXT_ID%type;
locPlannedContextIds DPL_PS_VOLUME_VALUE.VALUE_CONTEXT_ID%type;
begin
  if aPlanningSheetType = 'VOLUME' then
    locForecastPeriodType := to_number(replace(aForecastPeriodType, 'FC', ''), '99');
    
    select distinct(vv.VALUE_CONTEXT_ID) into locIstCarModelContextIds from DPL_PS_VOLUME_VALUE vv
      join LPL_VALUE_CONTEXT vc on (vv.VALUE_CONTEXT_ID = vc.VALUE_CONTEXT_ID)
        join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID)
          where (vc.VALUE_CONTEXT_TYPE = 'P' and vv.MONTH < locForecastPeriodType and vv.PLANNING_SHEET_ID = aPlanningSheetId and vl.CUSTOMER_CATEGORY_ID is null);
          
    select distinct(vv.VALUE_CONTEXT_ID) into locIstNonCarModelContextIds from DPL_PS_VOLUME_VALUE vv
      join LPL_VALUE_CONTEXT vc on (vv.VALUE_CONTEXT_ID = vc.VALUE_CONTEXT_ID)
      join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID)
      join V_CUSTOMER_CATEGORY_STRUCTURE ccs on (ccs.CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID)
        where (vc.VALUE_CONTEXT_TYPE = 'P' and vv.MONTH < locForecastPeriodType and vv.PLANNING_SHEET_ID = aPlanningSheetId) and exists (
          select 1 from V_CUSTOMER_CATEGORY_STRUCTURE where PARENT_CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID);
    
    select distinct(vv.VALUE_CONTEXT_ID) into locPlannedContextIds from DPL_PS_VOLUME_VALUE vv
      join LPL_VALUE_CONTEXT vc on (vv.VALUE_CONTEXT_ID = vc.VALUE_CONTEXT_ID)
      join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID)
      join V_CUSTOMER_CATEGORY_STRUCTURE ccs on (ccs.CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID)
      join DPL_PS_CC_CONTEXT cc on (vl.CUSTOMER_CATEGORY_ID = cc.CUSTOMER_CATEGORY_ID)
        where vc.VALUE_CONTEXT_TYPE = 'P' and vv.MONTH >= locForecastPeriodType and vv.PLANNING_SHEET_ID = aPlanningSheetId 
          and cc.PLANNING_CUSTOMER_CATEGORY = 1 and cc.PLANNING_SHEET_ID = aPlanningSheetId;
          
    delete from DPL_PS_VOLUME_VALUE where VALUE_CONTEXT_ID in locPlannedContextIds and PLANNING_SHEET_ID = aPlanningSheetId;
    delete from DPL_PS_VOLUME_VALUE where VALUE_CONTEXT_ID in locIstNonCarModelContextIds and PLANNING_SHEET_ID = aPlanningSheetId;
    delete from DPL_PS_VOLUME_VALUE where VALUE_CONTEXT_ID in locIstCarModelContextIds and PLANNING_SHEET_ID = aPlanningSheetId;
    
  end if;
end;

-- Gets the forecast period type
function getForecastPeriodType(aPlanningSheetId in int) return nvarchar2 is
locPeriodType nvarchar2(5);
begin
  
  locPeriodType := null;
  
  select finstr.FORECAST_PERIOD_TYPE into locPeriodType 
    from DPL_FORECAST_PI finstr
      join DPL_FORECAST_PI_INPUT pi on (finstr.FORECAST_PI_ID = pi.FORECAST_PI_ID)
      join DPL_PI_VERSION pversion on (pi.PI_INPUT_ID = pversion.PI_INPUT_ID)
      join DPL_PLANNING_SHEET psheet on (pversion.PI_VERSION_ID = psheet.PI_VERSION_ID)
        where psheet.PLANNING_SHEET_ID = aPlanningSheetId;
        
  return locPeriodType;
  
end;

-- Gets the planning sheet type of a planning sheet
function getPlanningSheetType(aPlanningSheetId in varchar2) return varchar2 is
locCount int;
begin

  select count(*) into locCount from DPL_VOLUME_PLANNING_SHEET where PLANNING_SHEET_ID = aPlanningSheetId;
  
  if (locCount > 0) then
    return 'VOLUME';
  end if;
  
  select count(*) into locCount from DPL_SS_PLANNING_SHEET where PLANNING_SHEET_ID = aPlanningSheetId;
  if locCount > 0 then
    return 'SALES_SUPPORT';
  end if;
  
  select count(*) into locCount from DPL_SB_PLANNING_SHEET where PLANNING_SHEET_ID = aPlanningSheetId;
  if locCount > 0 then
    return 'STOCK_BALANCING';
  end if;
end;

-- Gets the planning instrument type of a planning sheet
function getPlanningInstrumentType(aPlanningSheetId in varchar2) return varchar2 is
locPlanningInstrumentType nvarchar2(5);
begin
  
  select pinstr.PLANNING_INSTRUMENT_TYPE into locPlanningInstrumentType 
      from DPL_PLANNING_INSTRUMENT pinstr
        join DPL_PI_INPUT pinp on (pinstr.PLANNING_INSTRUMENT_ID = pinp.PLANNING_INSTRUMENT_ID)
        join DPL_PI_VERSION pvers on (pinp.PI_INPUT_ID = pvers.PI_INPUT_ID)
        join DPL_PLANNING_SHEET psheet on (pvers.PI_VERSION_ID = psheet.PI_VERSION_ID)
          where psheet.PLANNING_SHEET_ID = aPlanningSheetId;

  return locPlanningInstrumentType;

end;

function updatePlanningSheetValues(aPlanningSheetId IN int) return int is
locPlanningInstrumentType nvarchar2(5);
locPlanningSheetType nvarchar2(5);
locForecastPeriodType nvarchar2(5);
begin

  -- Resolve planning instrument type and planning sheet type, only for volume planning sheets
  locPlanningInstrumentType := getPlanningInstrumentType(aPlanningSheetId);
  locPlanningSheetType := getPlanningSheetType(aPlanningSheetId);
  if locPlanningInstrumentType in ('VFC', 'TRIFC') then
    locForecastPeriodType := getForecastPeriodType(aPlanningSheetId);
  else
    locForecastPeriodType := null;
  end if;
  
  -- Delete parent volume values for IST leafs (in case of VFC) and for planning levels in PLANNED value context
  deleteUnnecessaryValues(aPlanningSheetId, locPlanningInstrumentType, locPlanningSheetType, locForecastPeriodType);    
      
  -- Update all parents
  updatePlanningSheetValues(aPlanningSheetId);
  

end;

function updatePlanningSheetValues(aPlanningSheetId in int) return int is

begin
  
  for locValue in (select vv.PS_VOLUME_VALUE_ID from DPL_PS_VOLUME_VALUE vv where vv.PLANNING_SHEET_ID = aPlanningSheetId) loop
    updateParentValues(locValue.PS_VOLUME_VALUE_ID, aPlanningSheetId, locValue.MONTH);
  end loop;
  
end;

-- Recursive method to update parent values 
function updateParentValues(aVolumeValueId in int, aPlanningSheetId in int, aMonth in nvarchar2) return int is
locCustomerCategoryId int;
locCarModelId int;
locValueLevelId int;
locVolumeValueId int;
locValueContextId int;
locValueLevelId int;
begin
  
  select vl.CUSTOMER_CATEGORY_ID, vl.CAR_MODEL_ID into locCustomerCategoryId, locCarModelId from LPL_VALUE_LEVEL vl
    join LPL_VALUE_CONTEXT vc on (vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID)
    join DPL_PS_VOLUME_VALUE vv on (vv.VALUE_CONTEXT_ID = vc.VALUE_CONTEXT_ID)
      where vv.PLANNING_SHEET_ID = aPlanningSheetId and vc.VALUE_CONTEXT_TYPE = 'P' and vv.PS_VOLUME_VALUE_ID = aVolumeValueId;
  
  
  if locCustomerCategory is not null then
    
    select VALUE, SERIAL_MODEL_PORTION, SPECIAL_MODEL_PORTION into locValue, locSerialPortion, locSpecialPortion 
      from DPL_PS_VOLUME_VALUE where PS_VOLUME_VALUE_ID = aVolumeValueId;
    
    locVolumeValueId := null;
    
    select vv.PS_VOLUME_VALUE_ID into locVolumeValueId from DPL_PS_VOLUME_VALUE vv 
      join LPL_VALUE_CONTEXT vc on (vc.VALUE_CONTEXT_ID = vv.VALUE_CONTEXT_ID)
      join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID)
      where vv.PLANNING_SHEET_ID = aPlanningSheetId and vv.MONTH = aMonth;
      
    if locVolumeValueId is null then
      select max(PS_VOLUME_VALUE_ID)+1 into locVolumeValueId from DPL_PS_VOLUME_VALUE;
      
      select vl.VALUE_LEVEL_ID into locValueLevelId from LPL_VALUE_LEVEL vl where vl.CUSTOMER_CATEGORY_ID = locCustomerCategoryid and vl.CAR_MODEL_ID = locCarModelId;
      select vc.VALUE_CONTEXT_ID into locValueContextId from LPL_VALUE_CONTEXT vc where vc.VALUE_LEVEL_ID = locValueLevelId;
      
      insert into DPL_PS_VOLUME_VALUE(PS_VOLUME_VALUE_ID, PLANNING_SHEET_ID, VALUE_CONTEXT_ID, VALUE, MONTH, SERIAL_MODEL_PORTION, SPECIAL_MODEL_PORTION)
      values(locVolumeValueId, aPlanningSheetId, locValueContextId, locValue, aMonth, locSerialPortion, locSpecialPortion);
    else
      update DPL_PS_VOLUME_VALUE set VALUE = VALUE + locValue, SERIAL_MODEL_PORTION = SERIAL_MODEL_PORTION + locSerialPortion,
        SPECIAL_MODEL_PORTION = SPECIAL_MODEL_PORTION + locSpecialPortion where PS_VOLUME_VALUE_ID = locVolumeValueId;
    end if;
    
    updateParentValues(locVolumeValueId, aPlanningSheetId, aMonth);
    
  end if;
  
  
  select PARENT_CUSTOMER_CATEGORY_ID from V_CUSTOMER_CATEGORY_STRUCTURE where CUSTOMER_CATEGORY_ID = locCustomerCategoryId;
  
  
  
  
end;

-- Deletes the volume parent values of a given value context id
function deleteVolumePlanningValues(aVolumeValueId in int, aMonth in nvarchar2, aValueContextId in int, aOldStructureId in int) return int is
locCustomerCategoryId int;
locCarModelId int;
locParentCustomerCategory int;
locParentValueContext int;
locParentValueId int;
begin
  
  select vl.CUSTOMER_CATEGORY_ID, vl.CAR_MODEL_ID into locCustomerCategoryId, locCarModelId from LPL_VALUE_CONTEXT vc 
    join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID) 
      where vc.VALUE_CONTEXT_ID = aValueContextId;
  
  select PARENT_CUSTOMER_CATEGORY_ID into locParentCustomerCategory from LCU_CC_STRUCTURE_ITEM where CUSTOMER_CATEGORY_ID = locCustomerCategoryId;
  
  if locParentCustomerCategoryId is not null then
    select vc.VALUE_CONTEXT_ID into locParentValueContext from LPL_VALUE_CONTEXT vc
      where vc.VALUE_LEVEL_ID = (select vl.VALUE_LEVEL_ID from LPL_VALUE_LEVEL vl  where vl.CAR_MODEL_ID = locCarModelId 
                                  and vl.CUSTOMER_CATEGORY_ID = locParentCustomerCategoryId);
    
    select vv.PS_VOLUME_VALUE_ID into locParentValueId from DPL_PS_VOLUME_VALUE vv WHERE vv.VALUE_CONTEXT_ID = locParentValueContext and vv.MONTH = aMonth;
    deleteVolumePlanningValues(locParentValueId, aMonth, locParentValueContext, aOldStructureId);
    
  end if;
  
  delete from DPL_PS_VOLUME_VALUE where PS_VOLUME_VALUE_ID = aVolumeValueId;
  
end;

-- Returns 1 if aMonth belongs to IST period, 0 otherwise
function isIstValue(aFcPeriodType in nvarchar2, aMonth in nvarchar2) return int is
locPeriod int;
begin
  locPeriod := replace(aFcPeriodType, 'FC');

end;





begin

 updatePlanningSheetValues(50010000);
 
 rollback;
 

end;