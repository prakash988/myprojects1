/*
  Generation of planning sheets

  (c) 2011 Baader Computer, Eric Massague
*/

declare

type TEXT_ARRAY is table of nvarchar2(50);
type VOLUME_FIGURE_LIST_TYPE is table of TEXT_ARRAY; 

locVolumeFigureList VOLUME_FIGURE_LIST_TYPE;
locPr2011VolumeFigureList VOLUME_FIGURE_LIST_TYPE;
locPr2012VolumeFigureList VOLUME_FIGURE_LIST_TYPE;

locPlanningYearId int;
locInstrumentId int;
locPlanningInstrumentType nvarchar2(50);
locInputName nvarchar2(50);
locVersionName nvarchar2(50);
locInputId int;
locVersionId int;
locPlanningSheetState nvarchar2(50);
locPlanningSheetId int;
locDataSourceType nvarchar2(50);
locPlanningSheetStructureId int;

locNewVolumeValueId int;
locValue int;
locPlanningLevelId int;
locReturn int;
locPlanningSheetCount int;
locSummedValue int;

function findValueContext(aCarModelCode IN nvarchar2, aCustomerCategoryCode IN nvarchar2) return int is
locValueContextId int;                
locResultsCount int;
begin
    
select count(vc.VALUE_CONTEXT_ID) into locResultsCount
  from LPL_VALUE_CONTEXT vc
    join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID and vc.VALUE_CONTEXT_TYPE = 'P')
    join LCA_CAR_MODEL cm on (cm.CAR_MODEL_ID = vl.CAR_MODEL_ID)
    left outer join LCU_CUSTOMER_CATEGORY cc on (cc.CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID)
    where cm.CAR_MODEL_CODE = aCarModelCode 
      and ((cc.CUSTOMER_CATEGORY_CODE = aCustomerCategoryCode) 
        or ((aCustomerCategoryCode = 'null') and (vl.CUSTOMER_CATEGORY_ID is null)));
        
    if (locResultsCount > 0) then 
        
      select vc.VALUE_CONTEXT_ID into locValueContextId
        from LPL_VALUE_CONTEXT vc
             join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID and vc.VALUE_CONTEXT_TYPE = 'P')
             join LCA_CAR_MODEL cm on (cm.CAR_MODEL_ID = vl.CAR_MODEL_ID)
             left outer join LCU_CUSTOMER_CATEGORY cc on (cc.CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID)
        where cm.CAR_MODEL_CODE = aCarModelCode 
          and ((cc.CUSTOMER_CATEGORY_CODE = aCustomerCategoryCode) 
            or ((aCustomerCategoryCode = 'null') and (vl.CUSTOMER_CATEGORY_ID is null)));
    end if;
        
    if (locResultsCount = 0) then 
    
       select vc.VALUE_CONTEXT_ID into locValueContextId
        from LPL_VALUE_CONTEXT vc
          join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID and vc.VALUE_CONTEXT_TYPE = 'P')
          join LCA_CAR_MODEL cm on (cm.CAR_MODEL_ID = vl.CAR_MODEL_ID)
          left outer join LCU_CUSTOMER_CATEGORY cc on (cc.CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID)
          right outer join LCU_CC_STRUCTURE_ITEM si on (si.CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID)
        where si.CC_STRUCTURE_ID = 3000 and cm.CAR_MODEL_CODE = aCarModelCode 
          and ((cc.CUSTOMER_CATEGORY_CODE = aCustomerCategoryCode or si.CUSTOMER_CATEGORY_CODE = aCustomerCategoryCode) or ((aCustomerCategoryCode = 'null') and (vl.CUSTOMER_CATEGORY_ID is null)));
    end if;
        
   return locValueContextId;
end;

function createVolumePlanningSheet(aVersionId in number, aPlanningSheetState in nvarchar2, aDataSourceType in nvarchar2, 
aStructureId in number, aPlanningSheetId in number, aVolumeFigureList in VOLUME_FIGURE_LIST_TYPE, aSummedValue in number,
aVolumeFiguresLimit in number, aPrYear in number) return int is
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
    
    for locVolumeValue in (select PS_VOLUME_VALUE_ID from DPL_PS_VOLUME_VALUE where PLANNING_SHEET_ID = aPlanningSheetId) loop
      delete from DPL_PS_VOLUME_VALUE_HISTORY where PS_VOLUME_VALUE_ID = locVolumeValue.PS_VOLUME_VALUE_ID;
    end loop;
    
    delete from DPL_PS_CC_CONTEXT where PLANNING_SHEET_ID = aPlanningSheetId;
    delete from DPL_PS_VOLUME_VALUE where PLANNING_SHEET_ID = aPlanningSheetId;
    delete from DPL_VOLUME_PLANNING_SHEET where PLANNING_SHEET_ID = aPlanningSheetId;
    delete from DPL_PS_USER_RELATION where PLANNING_SHEET_ID = aPlanningsheetId;
    delete from DPL_PLANNING_SHEET where PLANNING_SHEET_ID = aPlanningSheetId;
  end if;
  
  ---> INSERTING THE NEW PLANNING SHEET DATA
  insert into DPL_PLANNING_SHEET (PLANNING_SHEET_ID, PI_VERSION_ID, STATE, DATA_SOURCE_TYPE, CC_STRUCTURE_ID) 
    values (aPlanningSheetId, aVersionId, aPlanningSheetState, aDataSourceType, aStructureId);
  
  insert into DPL_VOLUME_PLANNING_SHEET (PLANNING_SHEET_ID) 
    values (aPlanningSheetId);
    
  select max(PS_VOLUME_VALUE_ID) into locNewVolumeValueId from DPL_PS_VOLUME_VALUE where PS_VOLUME_VALUE_ID < 1000000;
  if (locNewVolumeValueId is null) then
    locNewVolumeValueId := 0;
  end if;

  for i in aVolumeFigureList.first..aVolumeFigureList.last loop
      locPlanningLevelId := findValueContext(aVolumeFigureList(i)(1), aVolumeFigureList(i)(2));
      for j in 3..aVolumeFiguresLimit loop
        locValue := aVolumeFigureList(i)(j) + aSummedValue;
        if (locValue is not null) then
          locNewVolumeValueId := locNewVolumeValueId + 1;
          if aPrYear is not null then
            insert into DPL_PS_VOLUME_VALUE (PS_VOLUME_VALUE_ID, PLANNING_SHEET_ID, VALUE_CONTEXT_ID, YEAR, VALUE)
            values (locNewVolumeValueId, aPlanningSheetId, locPlanningLevelId, aPrYear + j - 3, locValue);
          else 
            insert into DPL_PS_VOLUME_VALUE (PS_VOLUME_VALUE_ID, PLANNING_SHEET_ID, VALUE_CONTEXT_ID, MONTH, VALUE)
            values (locNewVolumeValueId, aPlanningSheetId, locPlanningLevelId, trim(to_char(j-2, '09')), locValue);
          end if;
          
        end if;
      end loop;
  end loop;
  
  return 1;
end;




begin

locVolumeFigureList := VOLUME_FIGURE_LIST_TYPE(
    	TEXT_ARRAY('X15','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('X15','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('X15','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('X15','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),
        TEXT_ARRAY('X15','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('X15','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('X16','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('X16','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('X16','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('X16','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('X16','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('X16','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6L1','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('6L1','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('6L1','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('6L1','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('6L1','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6L1','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6J1','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('6J1','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('6J1','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('6J1','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('6J1','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6J1','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6J5','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('6J5','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('6J5','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('6J5','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('6J5','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6J5','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6J8','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('6J8','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('6J8','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('6J8','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('6J8','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6J8','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('1P1','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('1P1','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('1P1','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('1P1','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('1P1','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('1P1','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P1','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('5P1','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('5P1','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('5P1','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('5P1','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P1','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P5','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('5P5','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('5P5','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('5P5','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('5P5','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P5','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P8','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('5P8','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('5P8','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('5P8','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('5P8','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P8','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('3R2','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('3R2','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('3R2','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('3R2','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('3R2','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('3R2','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('3R5','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('3R5','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('3R5','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('3R5','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('3R5','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('3R5','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('7V9','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('7V9','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('7V9','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('7V9','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('7V9','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('7V9','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('710','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('710','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('710','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('710','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('710','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('710','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6L2','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('6L2','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('6L2','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('6L2','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('6L2','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6L2','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P2','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('5P2','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('5P2','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('5P2','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('5P2','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P2','INTERN',14,14,14,14,14,14,14,14,14,14,14,14)
        );
        
locPr2011VolumeFigureList := VOLUME_FIGURE_LIST_TYPE(
    	TEXT_ARRAY('X15','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('X15','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('X15','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('X15','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),
        TEXT_ARRAY('X15','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('X15','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('X16','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('X16','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('X16','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('X16','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('X16','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('X16','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6L1','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('6L1','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('6L1','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('6L1','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('6L1','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6L1','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6J1','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('6J1','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('6J1','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('6J1','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('6J1','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6J1','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6J5','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('6J5','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('6J5','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('6J5','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('6J5','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6J5','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6J8','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('6J8','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('6J8','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('6J8','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('6J8','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6J8','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('1P1','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('1P1','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('1P1','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('1P1','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('1P1','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('1P1','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P1','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('5P1','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('5P1','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('5P1','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('5P1','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P1','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P5','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('5P5','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('5P5','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('5P5','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('5P5','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P5','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P8','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('5P8','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('5P8','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('5P8','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('5P8','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P8','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('3R2','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('3R2','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('3R2','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('3R2','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('3R2','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('3R2','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('3R5','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('3R5','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('3R5','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('3R5','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('3R5','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('3R5','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('7V9','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('7V9','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('7V9','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('7V9','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('7V9','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('7V9','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('710','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('710','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('710','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('710','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('710','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('710','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6L2','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('6L2','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('6L2','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('6L2','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('6L2','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6L2','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P2','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('5P2','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('5P2','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('5P2','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('5P2','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P2','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X17','null',73,73,73,73,73,73,73,73,73,73,73,73),
		TEXT_ARRAY('X17','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
		TEXT_ARRAY('X17','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
		TEXT_ARRAY('X17','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),
		TEXT_ARRAY('X17','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X17','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X18','null',73,73,73,73,73,73,73,73,73,73,73,73),
		TEXT_ARRAY('X18','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
		TEXT_ARRAY('X18','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
		TEXT_ARRAY('X18','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),
		TEXT_ARRAY('X18','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X18','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X19','null',73,73,73,73,73,73,73,73,73,73,73,73),
		TEXT_ARRAY('X19','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
		TEXT_ARRAY('X19','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
		TEXT_ARRAY('X19','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),
		TEXT_ARRAY('X19','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X19','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X20','null',73,73,73,73,73,73,73,73,73,73,73,73),
		TEXT_ARRAY('X20','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
		TEXT_ARRAY('X20','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
		TEXT_ARRAY('X20','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),
		TEXT_ARRAY('X20','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X20','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X21','null',73,73,73,73,73,73,73,73,73,73,73,73),
		TEXT_ARRAY('X21','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
		TEXT_ARRAY('X21','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
		TEXT_ARRAY('X21','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),
		TEXT_ARRAY('X21','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X21','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X22','null',73,73,73,73,73,73,73,73,73,73,73,73),
		TEXT_ARRAY('X22','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
		TEXT_ARRAY('X22','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
		TEXT_ARRAY('X22','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),
		TEXT_ARRAY('X22','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X22','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X23','null',73,73,73,73,73,73,73,73,73,73,73,73),
		TEXT_ARRAY('X23','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
		TEXT_ARRAY('X23','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
		TEXT_ARRAY('X23','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),
		TEXT_ARRAY('X23','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X23','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X24','null',73,73,73,73,73,73,73,73,73,73,73,73),
		TEXT_ARRAY('X24','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
		TEXT_ARRAY('X24','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
		TEXT_ARRAY('X24','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),
		TEXT_ARRAY('X24','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X24','INTERN',14,14,14,14,14,14,14,14,14,14,14,14)
        );

locPr2012VolumeFigureList := VOLUME_FIGURE_LIST_TYPE(
    	TEXT_ARRAY('X15','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('X15','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('X15','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('X15','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),
        TEXT_ARRAY('X15','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('X15','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('X16','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('X16','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('X16','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('X16','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('X16','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('X16','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6L1','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('6L1','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('6L1','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('6L1','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('6L1','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6L1','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6J1','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('6J1','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('6J1','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('6J1','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('6J1','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6J1','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6J5','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('6J5','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('6J5','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('6J5','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('6J5','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6J5','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6J8','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('6J8','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('6J8','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('6J8','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('6J8','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6J8','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('1P1','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('1P1','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('1P1','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('1P1','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('1P1','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('1P1','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P1','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('5P1','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('5P1','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('5P1','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('5P1','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P1','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P5','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('5P5','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('5P5','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('5P5','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('5P5','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P5','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P8','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('5P8','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('5P8','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('5P8','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('5P8','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P8','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('3R2','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('3R2','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('3R2','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('3R2','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('3R2','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('3R2','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('3R5','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('3R5','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('3R5','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('3R5','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('3R5','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('3R5','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('7V9','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('7V9','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('7V9','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('7V9','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('7V9','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('7V9','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('710','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('710','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('710','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('710','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('710','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('710','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6L2','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('6L2','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('6L2','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('6L2','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('6L2','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('6L2','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P2','null',73,73,73,73,73,73,73,73,73,73,73,73),
        TEXT_ARRAY('5P2','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
        TEXT_ARRAY('5P2','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
        TEXT_ARRAY('5P2','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),		
        TEXT_ARRAY('5P2','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
        TEXT_ARRAY('5P2','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X17','null',73,73,73,73,73,73,73,73,73,73,73,73),
		TEXT_ARRAY('X17','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
		TEXT_ARRAY('X17','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
		TEXT_ARRAY('X17','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),
		TEXT_ARRAY('X17','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X17','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X18','null',73,73,73,73,73,73,73,73,73,73,73,73),
		TEXT_ARRAY('X18','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
		TEXT_ARRAY('X18','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
		TEXT_ARRAY('X18','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),
		TEXT_ARRAY('X18','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X18','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X19','null',73,73,73,73,73,73,73,73,73,73,73,73),
		TEXT_ARRAY('X19','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
		TEXT_ARRAY('X19','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
		TEXT_ARRAY('X19','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),
		TEXT_ARRAY('X19','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X19','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X20','null',73,73,73,73,73,73,73,73,73,73,73,73),
		TEXT_ARRAY('X20','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
		TEXT_ARRAY('X20','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
		TEXT_ARRAY('X20','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),
		TEXT_ARRAY('X20','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X20','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X21','null',73,73,73,73,73,73,73,73,73,73,73,73),
		TEXT_ARRAY('X21','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
		TEXT_ARRAY('X21','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
		TEXT_ARRAY('X21','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),
		TEXT_ARRAY('X21','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X21','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X22','null',73,73,73,73,73,73,73,73,73,73,73,73),
		TEXT_ARRAY('X22','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
		TEXT_ARRAY('X22','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
		TEXT_ARRAY('X22','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),
		TEXT_ARRAY('X22','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X22','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X23','null',73,73,73,73,73,73,73,73,73,73,73,73),
		TEXT_ARRAY('X23','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
		TEXT_ARRAY('X23','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
		TEXT_ARRAY('X23','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),
		TEXT_ARRAY('X23','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X23','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X24','null',73,73,73,73,73,73,73,73,73,73,73,73),
		TEXT_ARRAY('X24','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
		TEXT_ARRAY('X24','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
		TEXT_ARRAY('X24','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),
		TEXT_ARRAY('X24','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X24','INTERN',14,14,14,14,14,14,14,14,14,14,14,14),
                TEXT_ARRAY('X25','null',73,73,73,73,73,73,73,73,73,73,73,73),
		TEXT_ARRAY('X25','CC1000',8,8,8,8,8,8,8,8,8,8,8,8),
		TEXT_ARRAY('X25','CC2000',11,11,11,11,11,11,11,11,11,11,11,11),
		TEXT_ARRAY('X25','CC7000',26,26,26,26,26,26,26,26,26,26,26,26),
		TEXT_ARRAY('X25','CC4000',14,14,14,14,14,14,14,14,14,14,14,14),
		TEXT_ARRAY('X25','INTERN',14,14,14,14,14,14,14,14,14,14,14,14)
        );

        
    locPlanningSheetStructureId := 3000;
    locPlanningYearId := 50000000;
    locInstrumentId := 29;
    locPlanningInstrumentType := 'VB';
    locInputName := 'Input 01';
    locVersionName := 'Version 01';
    locInputId := 300001;
    locVersionId := 33101;
    locPlanningSheetState := 'I';
    locPlanningSheetId := 4601;
    locDataSourceType := 'AK';
    locSummedValue := 32;
    
    
    -- 2011 
    -- AK and WS Budget Volume Planning Sheets in INTERNE state
    insert into DPL_PLANNING_INSTRUMENT (PLANNING_INSTRUMENT_ID, PLANNING_YEAR_ID, PLANNING_INSTRUMENT_TYPE) 
      values (locInstrumentId, locPlanningYearId, locPlanningInstrumentType);
    
    insert into DPL_PI_INPUT (PI_INPUT_ID, PLANNING_INSTRUMENT_ID, INPUT_NAME, IS_FINAL) 
      values (locInputId, locInstrumentId, locInputName, 0);
      
    insert into DPL_PI_VERSION (PI_VERSION_ID, PI_INPUT_ID, VERSION_NAME, IS_FINAL, VERSION_COMMENT)
      values (locVersionId, locInputId, locVersionName, 0, 'AK and WS planning sheets in Interne state');
        
    locReturn := createVolumePlanningSheet(locVersionId, locPlanningSheetState, locDataSourceType, locPlanningSheetStructureId, locPlanningSheetId, locVolumeFigureList, locSummedValue, 14, null);
    
    locPlanningSheetId := 4701;
    locDataSourceType := 'WS';
    locSummedValue := 2;
    
    locReturn := createVolumePlanningSheet(locVersionId, locPlanningSheetState, locDataSourceType, locPlanningSheetStructureId, locPlanningSheetId, locVolumeFigureList, locSummedValue, 14, null); 
    
    -- AK and WS Volume Forecast Planning Sheets in INTERNE state
    
    locPlanningInstrumentType := 'VFC';
    locInputId :=  280001;
    locVersionId := 33201;
    locVersionName := 'Version 02';
    
    
    insert into DPL_PI_VERSION (PI_VERSION_ID, PI_INPUT_ID, VERSION_NAME, IS_FINAL, VERSION_COMMENT)
      values (locVersionId, locInputId, locVersionName, 0, 'AK and WS planning sheets in Interne state');
      
    locPlanningSheetId := 4801;
    locDataSourceType := 'AK';
    locSummedValue := 10;
    
    locReturn := createVolumePlanningSheet(locVersionId, locPlanningSheetState, locDataSourceType, locPlanningSheetStructureId, locPlanningSheetId, locVolumeFigureList, locSummedValue, 14, null); 
    
    locPlanningSheetId := 4901;
    locDataSourceType := 'WS';
    locSummedValue := 15;
    
    locReturn := createVolumePlanningSheet(locVersionId, locPlanningSheetState, locDataSourceType, locPlanningSheetStructureId, locPlanningSheetId, locVolumeFigureList, locSummedValue, 14, null); 
    
    -- AK and WS Volume Planning Round Planning Sheets in INTERNE state
    
    locInstrumentId := 50001000;
    locPlanningInstrumentType := 'VPR';
    locInputName := 'Input 02';
    locVersionName := 'Version 01';
    locInputId := 300101;
    locVersionId := 33301;
    locPlanningSheetState := 'I';
    locPlanningSheetId := 5001;
    locDataSourceType := 'AK';
    locSummedValue := 33;
    
    insert into DPL_PI_INPUT (PI_INPUT_ID, PLANNING_INSTRUMENT_ID, INPUT_NAME, IS_FINAL) 
      values (locInputId, locInstrumentId, locInputName, 0);
      
    insert into DPL_PI_VERSION (PI_VERSION_ID, PI_INPUT_ID, VERSION_NAME, IS_FINAL, VERSION_COMMENT)
      values (locVersionId, locInputId, locVersionName, 0, 'AK and WS planning sheets in Interne state');
    
    locReturn := createVolumePlanningSheet(locVersionId, locPlanningSheetState, locDataSourceType, locPlanningSheetStructureId, locPlanningSheetId, locPr2011VolumeFigureList, locSummedValue, 7, 2011); 
    
    locPlanningSheetId := 5101;
    locDataSourceType := 'WS';
    locSummedValue := 15;
    
    locReturn := createVolumePlanningSheet(locVersionId, locPlanningSheetState, locDataSourceType, locPlanningSheetStructureId, locPlanningSheetId, locPr2011VolumeFigureList, locSummedValue, 7, 2011); 
    
    -- 2012
    -- AK and WS Volume Budget Planning Sheets in INTERNE state
    
    locInstrumentId := 30;
    locPlanningInstrumentType := 'VB';
    locInputName := 'Input 01';
    locVersionName := 'Version 01';
    locInputId := 30101;
    locVersionId := 33401;
    locPlanningSheetState := 'I';
    locPlanningSheetId := 5201;
    locDataSourceType := 'AK';
    locSummedValue := 33;
    locPlanningYearId := 3;
    
    insert into DPL_PLANNING_YEAR (PLANNING_YEAR_ID, YEAR) 
      values (locPlanningYearId, 2012);
    
    insert into DPL_PLANNING_INSTRUMENT (PLANNING_INSTRUMENT_ID, PLANNING_YEAR_ID, PLANNING_INSTRUMENT_TYPE) 
      values (locInstrumentId, locPlanningYearId, locPlanningInstrumentType);
    
    insert into DPL_PI_INPUT (PI_INPUT_ID, PLANNING_INSTRUMENT_ID, INPUT_NAME, IS_FINAL) 
      values (locInputId, locInstrumentId, locInputName, 0);
      
    insert into DPL_PI_VERSION (PI_VERSION_ID, PI_INPUT_ID, VERSION_NAME, IS_FINAL, VERSION_COMMENT)
      values (locVersionId, locInputId, locVersionName, 0, 'AK and WS planning sheets in Interne state');
    
    locReturn := createVolumePlanningSheet(locVersionId, locPlanningSheetState, locDataSourceType, locPlanningSheetStructureId, locPlanningSheetId, locVolumeFigureList, locSummedValue, 14, null); 
    
    locPlanningSheetId := 5301;
    locDataSourceType := 'WS';
    locSummedValue := 22;
    
    locReturn := createVolumePlanningSheet(locVersionId, locPlanningSheetState, locDataSourceType, locPlanningSheetStructureId, locPlanningSheetId, locVolumeFigureList, locSummedValue, 14, null); 
    
    -- AK and WS Volume Forecast Planning Sheets in INTERNE state
    
    locInstrumentId := 31;
    locPlanningInstrumentType := 'VFC';
    locInputName := 'Input 01';
    locVersionName := 'Version 01';
    locInputId := 30201;
    locVersionId := 33501;
    locPlanningSheetState := 'I';
    locPlanningSheetId := 5401;
    locDataSourceType := 'AK';
    locSummedValue := 45;
    locPlanningYearId := 3;
    
    insert into DPL_PLANNING_INSTRUMENT (PLANNING_INSTRUMENT_ID, PLANNING_YEAR_ID, PLANNING_INSTRUMENT_TYPE) 
      values (locInstrumentId, locPlanningYearId, locPlanningInstrumentType);
    
    insert into DPL_FORECAST_PI (FORECAST_PI_ID, PLANNING_INSTRUMENT_ID, FORECAST_PERIOD_TYPE)  
      values (2403, locInstrumentId, 'FC00');
    
    insert into DPL_PI_INPUT (PI_INPUT_ID, PLANNING_INSTRUMENT_ID, INPUT_NAME, IS_FINAL) 
      values (locInputId, locInstrumentId, locInputName, 0);
    
    insert into DPL_FORECAST_PI_INPUT (PI_INPUT_ID, FORECAST_PI_ID)
      values (locInputId, 2403);
    
     
    insert into DPL_PI_VERSION (PI_VERSION_ID, PI_INPUT_ID, VERSION_NAME, IS_FINAL, VERSION_COMMENT)
      values (locVersionId, locInputId, locVersionName, 0, 'AK and WS planning sheets in Interne state');
      
    locReturn := createVolumePlanningSheet(locVersionId, locPlanningSheetState, locDataSourceType, locPlanningSheetStructureId, locPlanningSheetId, locVolumeFigureList, locSummedValue, 14, null); 
    
    locPlanningSheetId := 5501;
    locDataSourceType := 'WS';
    locSummedValue := 38;
    
    locReturn := createVolumePlanningSheet(locVersionId, locPlanningSheetState, locDataSourceType, locPlanningSheetStructureId, locPlanningSheetId, locVolumeFigureList, locSummedValue, 14, null); 
    
    -- AK and WS Volume Planning Round Planning Sheets in INTERNE state
    
    locInstrumentId := 32;
    locPlanningInstrumentType := 'VPR';
    locInputName := 'Input 01';
    locVersionName := 'Version 01';
    locInputId := 30301;
    locVersionId := 33601;
    locPlanningSheetState := 'I';
    locPlanningSheetId := 5601;
    locDataSourceType := 'AK';
    locSummedValue := 60;
    locPlanningYearId := 3;
    
    insert into DPL_PLANNING_INSTRUMENT (PLANNING_INSTRUMENT_ID, PLANNING_YEAR_ID, PLANNING_INSTRUMENT_TYPE) 
      values (locInstrumentId, locPlanningYearId, locPlanningInstrumentType);
    
    insert into DPL_PI_INPUT (PI_INPUT_ID, PLANNING_INSTRUMENT_ID, INPUT_NAME, IS_FINAL) 
      values (locInputId, locInstrumentId, locInputName, 0);
    
    insert into DPL_PI_VERSION (PI_VERSION_ID, PI_INPUT_ID, VERSION_NAME, IS_FINAL, VERSION_COMMENT)
      values (locVersionId, locInputId, locVersionName, 0, 'AK and WS planning sheets in Interne state');
      
    locReturn := createVolumePlanningSheet(locVersionId, locPlanningSheetState, locDataSourceType, locPlanningSheetStructureId, locPlanningSheetId, locPr2012VolumeFigureList, locSummedValue, 7, 2012); 
    
    locPlanningSheetId := 5701;
    locDataSourceType := 'WS';
    locSummedValue := 51;
    
    locReturn := createVolumePlanningSheet(locVersionId, locPlanningSheetState, locDataSourceType, locPlanningSheetStructureId, locPlanningSheetId, locPr2012VolumeFigureList, locSummedValue, 7, 2012); 
    
    
    -- rollback;
    commit;
    
end;
/
