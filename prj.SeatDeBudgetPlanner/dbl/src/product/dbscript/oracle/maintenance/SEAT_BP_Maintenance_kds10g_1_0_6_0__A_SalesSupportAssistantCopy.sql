/*
  Generation of value levels for customer categories

  (c) 2010 Baader Computer, Roman Kunovsky
*/

SET SERVEROUTPUT ON size 1000000;

declare
  type IdentifierList is table of int;

  locSourcePlanningSheetId int;
  locTargetPlanningSheetId int;
 
  locSourceValueContextId int;
  locTargetValueContextId int;
  locTargetValueContextIds IdentifierList;
  
  locSalesSupportAssistantId int;
  locAssistantActionId int;
  locAssistantActionItemId int;
  
  locResult int;
 
  cursor salesSupportAssistantCursor(aPlanningSheetId IN int) is
    select * 
    from DPL_SS_ASSISTENT ssa 
    where ssa.PLANNING_SHEET_ID = aPlanningSheetId;

  cursor availableCarModelCursor(aPlanningSheetId IN int) is
    select distinct(cm.CAR_MODEL_ID) as CAR_MODEL_ID
    from DPL_VOLUME_PLANNING_SHEET vps
         join DPL_PLANNING_SHEET ps2 on (vps.PLANNING_SHEET_ID = ps2.PLANNING_SHEET_ID)
         join DPL_PS_VOLUME_VALUE psvv on (vps.PLANNING_SHEET_ID = psvv.PLANNING_SHEET_ID)
         join LPL_VALUE_CONTEXT vc on (vc.VALUE_CONTEXT_ID = psvv.VALUE_CONTEXT_ID and vc.VALUE_CONTEXT_TYPE = 'P')
         join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID)
         join LCA_CAR_MODEL cm on (cm.CAR_MODEL_ID = vl.CAR_MODEL_ID)
    where (psvv.VALUE is not null) and 
          (exists (select 1 
             from DPL_SS_PLANNING_SHEET ssps
                  join DPL_PLANNING_SHEET ps on (ssps.PLANNING_SHEET_ID = ps.PLANNING_SHEET_ID)
                  join DPL_PI_VERSION piv on (ps.PI_VERSION_ID = piv.PI_VERSION_ID)
                  join DPL_PI_INPUT pii on (pii.PI_INPUT_ID = piv.PI_INPUT_ID)
            where (ssps.PLANNING_SHEET_ID = aPlanningSheetId) and (pii.VOLUME_BASIS_VERSION_ID = ps2.PI_VERSION_ID)));

  cursor assistantActionCursor(aSalesSupportAssistantId IN int) is
    select * 
    from DPL_SS_ASSISTENT_ACTION ssaa 
    where ssaa.SS_ASSISTENT_ID = aSalesSupportAssistantId;

  cursor assistantActionItemCursor(aSalesSupportAssistantId IN int, aOriginalAssistantActionId IN int) is
    select ti.CAR_MODEL_ID as TOTAL_CAR_MODEL_ID, aai.*
    from DPL_SS_ASSISTENT_TOTAL_ITEM ti
         left outer join DPL_SS_ASSISTENT_ACTION_ITEM aai on (ti.CAR_MODEL_ID = aai.CAR_MODEL_ID and aai.SS_ASSISTENT_ACTION_ID = aOriginalAssistantActionId)
    where ti.SS_ASSISTENT_ID = aSalesSupportAssistantId;

  function convertSourceValueContextId(aSourceValueContextId IN int) return IdentifierList is
  begin
    if (aSourceValueContextId = 40760) then
      return IdentifierList(40760, 41523);
    elsif (aSourceValueContextId = 50760) then  
      return IdentifierList(50760, 51523);
    else  
      return IdentifierList(aSourceValueContextId);
    end if;  
  end;
  
  function resolveCustomerCategoryName(aValueContextId IN int) return nvarchar2 is
    locCustomerCategoryName nvarchar2(30);
  begin
    select cc.CUSTOMER_CATEGORY_NAME 
    into locCustomerCategoryName
    from LPL_VALUE_CONTEXT vc
         join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID)
         join LCU_CUSTOMER_CATEGORY cc on (cc.CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID)
    where vc.VALUE_CONTEXT_ID = aValueContextId;
    
    return locCustomerCategoryName; 
  end;
  
  function salesSupportAssistantExists(aPlanningSheetId IN int, aValueContextId IN int, aMonth IN varchar2) return int is
    locCount int;
  begin
    select count(*)
    into locCount
    from DPL_SS_ASSISTENT
    where (PLANNING_SHEET_ID = aPlanningSheetId) and (VALUE_CONTEXT_ID = aValueContextId) and (MONTH = aMonth);
    
    return locCount;
  end;
  
  function createSalesSupportAssistant(aPlanningSheetId IN int, aValueContextId IN int, aMonth IN varchar2) return int is
    locSalesSupportAssistantId int;
    locAssistantTotalItemId int;
  begin
    select S_DPL_SS_ASSISTENT.nextval into locSalesSupportAssistantId from dual;
    
    insert into DPL_SS_ASSISTENT (
      SS_ASSISTENT_ID,
      PLANNING_SHEET_ID,
      VALUE_CONTEXT_ID,
      MONTH
    )
    values (
      locSalesSupportAssistantId,
      aPlanningSheetId,
      aValueContextId,
      aMonth
    );
  
    for locCarModel in availableCarModelCursor(aPlanningSheetId) loop
      select S_DPL_SS_ASSISTENT_TOTAL_ITEM.nextval into locAssistantTotalItemId from dual;
    
      insert into DPL_SS_ASSISTENT_TOTAL_ITEM (
        SS_ASSISTENT_TOTAL_ITEM_ID,
        SS_ASSISTENT_ID,
        CAR_MODEL_ID
      )
      values (
        locAssistantTotalItemId,
        locSalesSupportAssistantId,
        locCarModel.CAR_MODEL_ID
      );
    end loop;
  
    return locSalesSupportAssistantId;
  end;
  
  function createAssistantAction(aSalesSupportAssistantId IN int, aGsActionDefinitionId IN int, aActionName IN nvarchar2, aActionDescription IN nvarchar2, aDataSourceType IN varchar2, aSortOrder IN int) return int is 
    locAssistantActionId int;
  begin
    select S_DPL_SS_ASSISTENT_ACTION.nextval into locAssistantActionId from dual;
    
    insert into DPL_SS_ASSISTENT_ACTION (
      SS_ASSISTENT_ACTION_ID,
      SS_ASSISTENT_ID,
      GS_ACTION_DEF_ID,
      ACTION_NAME,
      ACTION_DESCRIPTION, 
      DATA_SOURCE_TYPE, 
      SORT_ORDER
    )
    values (
      locAssistantActionId,
      aSalesSupportAssistantId,
      aGsActionDefinitionId,
      aActionName,
      aActionDescription,
      aDataSourceType,
      aSortOrder
    );
  
    return locAssistantActionId;
  end;

  function createAssistantActionItem(aAssistantActionId IN int,
      aCarModelId IN int,
      aUpe IN Number,
      aUpeComment IN nvarchar2,
      aVolumeValue IN int,
      aVolumeValueRate IN Number,
      aPlannedVolumeValue IN int,
      aPlannedPricePerCar IN Number,
      aPlannedPricePerCarRate IN Number,
      aPayedApplicationCount IN int,
      aPayedTotalPrice IN Number,
      aApplicationCount IN int,
      aInvoicedApplicationCount IN int,
      aActive IN int) return int is 
      
    locAssistantActionItemId int;
    locActive int;
  begin
    select S_DPL_SS_ASSISTENT_ACTION_ITEM.nextval into locAssistantActionItemId from dual;
    
    locActive := aActive;
    if (locActive is null) then
      locActive := 1;
    end if;
    
    insert into DPL_SS_ASSISTENT_ACTION_ITEM (
      SS_ASSISTENT_ACTION_ITEM_ID,
      SS_ASSISTENT_ACTION_ID,
      CAR_MODEL_ID,
      UPE,
      UPE_COMMENT,
      VOLUME_VALUE,
      VOLUME_VALUE_RATE,
      PLANNED_VOLUME_VALUE,
      PLANNED_PRICE_PER_CAR,
      PLANNED_PRICE_PER_CAR_RATE,
      PAYED_APPLICATION_COUNT,
      PAYED_TOTAL_PRICE,
      APPLICATION_COUNT,
      INVOICED_APPLICATION_COUNT,
      ACTIVE,
      VERIFIED,
      APPLICATION_WARNING
    )
    values (
      locAssistantActionItemId,
      aAssistantActionId,
      aCarModelId,
      aUpe,
      aUpeComment,
      aVolumeValue,
      aVolumeValueRate,
      aPlannedVolumeValue,
      aPlannedPricePerCar,
      aPlannedPricePerCarRate,
      aPayedApplicationCount,
      aPayedTotalPrice,
      aApplicationCount,
      aInvoicedApplicationCount,
      locActive,
      0,
      0
    );
  
    return locAssistantActionItemId;
  end;


begin
  locSourcePlanningSheetId := 50051004;
  locTargetPlanningSheetId := 50055007;

  for locSourceSalesSupportAssistant in salesSupportAssistantCursor(locSourcePlanningSheetId) loop
    locSourceValueContextId := locSourceSalesSupportAssistant.VALUE_CONTEXT_ID;
    locTargetValueContextIds := convertSourceValueContextId(locSourceValueContextId);
     
    for i in locTargetValueContextIds.first..locTargetValueContextIds.last loop
      locTargetValueContextId := locTargetValueContextIds(i);
      locResult := salesSupportAssistantExists(locTargetPlanningSheetId, locTargetValueContextId, locSourceSalesSupportAssistant.MONTH);
      if (locResult = 0) then 
        locSalesSupportAssistantId := createSalesSupportAssistant(locTargetPlanningSheetId, locTargetValueContextId, locSourceSalesSupportAssistant.MONTH);
        
        dbms_output.put_line('Assistant: ' || locSalesSupportAssistantId);
        dbms_output.put_line('  valueContextId: ' || locTargetValueContextId);
        dbms_output.put_line('  customer category: ' || resolveCustomerCategoryName(locTargetValueContextId));
        dbms_output.put_line('  month: ' || locSourceSalesSupportAssistant.MONTH);
        
        for locSourceAssistantAction in assistantActionCursor(locSourceSalesSupportAssistant.SS_ASSISTENT_ID) loop
          locAssistantActionId := createAssistantAction(locSalesSupportAssistantId, locSourceAssistantAction.GS_ACTION_DEF_ID, locSourceAssistantAction.ACTION_NAME, locSourceAssistantAction.ACTION_DESCRIPTION, locSourceAssistantAction.DATA_SOURCE_TYPE, locSourceAssistantAction.SORT_ORDER);
          for locSourceAssistantActionItem in assistantActionItemCursor(locSalesSupportAssistantId, locSourceAssistantAction.SS_ASSISTENT_ACTION_ID) loop
            locAssistantActionItemId := createAssistantActionItem(locAssistantActionId,
              locSourceAssistantActionItem.TOTAL_CAR_MODEL_ID,
              locSourceAssistantActionItem.UPE,
              locSourceAssistantActionItem.UPE_COMMENT,
              locSourceAssistantActionItem.VOLUME_VALUE,
              locSourceAssistantActionItem.VOLUME_VALUE_RATE,
              locSourceAssistantActionItem.PLANNED_VOLUME_VALUE,
              locSourceAssistantActionItem.PLANNED_PRICE_PER_CAR,
              locSourceAssistantActionItem.PLANNED_PRICE_PER_CAR_RATE,
              locSourceAssistantActionItem.PAYED_APPLICATION_COUNT,
              locSourceAssistantActionItem.PAYED_TOTAL_PRICE,
              locSourceAssistantActionItem.APPLICATION_COUNT,
              locSourceAssistantActionItem.INVOICED_APPLICATION_COUNT,
              locSourceAssistantActionItem.ACTIVE);           
          end loop;
        end loop;
      end if;
    end loop;
  end loop;

--  commit;
  rollback;
end;