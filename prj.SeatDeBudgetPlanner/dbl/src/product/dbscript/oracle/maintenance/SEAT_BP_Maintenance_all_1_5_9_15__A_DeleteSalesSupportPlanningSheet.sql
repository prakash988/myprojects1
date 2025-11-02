/**
 * Deletion of the sales support planning sheet
 * (c) 2012 Baader Computer, Roman Kunovsky
 */

declare
  cursor salesSupportActionCursor(aSalesSupportPlanningSheetId IN int) is
  select ssa.PS_SS_ACTION_ID
  from DPL_PS_SS_ACTION ssa
  where ssa.PLANNING_SHEET_ID = aSalesSupportPlanningSheetId;

  cursor salesSupportVCAssistantCursor(aSalesSupportPlanningSheetId IN int) is
  select vca.SS_ASSISTANT_ID
  from DPL_SS_VC_ASSISTANT vca
  where vca.PLANNING_SHEET_ID = aSalesSupportPlanningSheetId;

  cursor assistantActionRelationCursor(aSalesSupportAssistantId IN int) is
  select  SS_ASSISTANT_ACTION_REL_ID, SS_ASSISTANT_ACTION_ID
  from DPL_SS_ASSISTANT_ACTION_REL
  where SS_ASSISTANT_ID = aSalesSupportAssistantId;

  function findSalesSupportAssistant(aSalesSupportActionId IN int) return int is
    locSalesSupportAssistantId int;
  begin
    select SS_ASSISTANT_ID
    into locSalesSupportAssistantId
    from DPL_SS_ACTION_ASSISTANT
    where PS_SS_ACTION_ID = aSalesSupportActionId;
    
    return locSalesSupportAssistantId;
    
    exception
      when NO_DATA_FOUND then return null;
  end;
  
  procedure deleteSalesSupportAssistant(aSalesSupportAssistantId IN int) is
  begin
    for locAssistantActionRelation in assistantActionRelationCursor(aSalesSupportAssistantId) loop
      
      delete from DPL_SS_AA_ITEM_HISTORY h
      where exists (select 1 from DPL_SS_ASSISTANT_ACTION_ITEM item where item.SS_ASSISTANT_ACTION_ITEM_ID = h.SS_ASSISTANT_ACTION_ITEM_ID and item.SS_ASSISTANT_ACTION_ID = locAssistantActionRelation.SS_ASSISTANT_ACTION_ID);

      delete from DPL_SS_ASSISTANT_ACTION_ITEM
      where SS_ASSISTANT_ACTION_ID = locAssistantActionRelation.SS_ASSISTANT_ACTION_ID;
    
      delete from DPL_SS_ASSISTANT_ACTION_REL
      where SS_ASSISTANT_ACTION_ID = locAssistantActionRelation.SS_ASSISTANT_ACTION_ID;
    
      delete from DPL_SS_ASSISTANT_ACTION
      where SS_ASSISTANT_ACTION_ID = locAssistantActionRelation.SS_ASSISTANT_ACTION_ID;
      
      
    end loop;

    delete from DPL_SS_ASSISTANT_TOTAL_ITEM
    where SS_ASSISTANT_ID = aSalesSupportAssistantId;

    delete from DPL_SS_VC_ASSISTANT
    where SS_ASSISTANT_ID = aSalesSupportAssistantId;
    
    delete from DPL_SS_ACTION_ASSISTANT
    where SS_ASSISTANT_ID = aSalesSupportAssistantId;
    
    delete from DPL_SS_ASSISTANT
    where SS_ASSISTANT_ID = aSalesSupportAssistantId;
  end;


  procedure deleteSalesSupportAction(aSalesSupportActionId IN int) is
    locSalesSupportAssistantId int;
  begin
     locSalesSupportAssistantId := findSalesSupportAssistant(aSalesSupportActionId);
     if (locSalesSupportAssistantId is not null) then
       deleteSalesSupportAssistant(locSalesSupportAssistantId);
     end if;

    delete from DPL_PS_SS_ACTION_CC_CONTEXT
    where PS_SS_ACTION_ID = aSalesSupportActionId;
  
    delete from DPL_PS_SS_ACTION
    where PS_SS_ACTION_ID = aSalesSupportActionId;
  end;


  procedure deleteSSPlanningSheet(aSalesSupportPlanningSheetId IN int) is
  begin
    for locSalesSupportAction in salesSupportActionCursor(aSalesSupportPlanningSheetId) loop
      deleteSalesSupportAction(locSalesSupportAction.PS_SS_ACTION_ID);
    end loop;

    for locValueContextAssistant in salesSupportVCAssistantCursor(aSalesSupportPlanningSheetId) loop
      deleteSalesSupportAssistant(locValueContextAssistant.SS_ASSISTANT_ID);
    end loop;

    delete from DPL_PS_SS_VALUE
    where PLANNING_SHEET_ID = aSalesSupportPlanningSheetId ;

    delete from DPL_PS_CC_CONTEXT
    where PLANNING_SHEET_ID = aSalesSupportPlanningSheetId ;

    delete from DPL_PS_CM_CONTEXT
    where PLANNING_SHEET_ID = aSalesSupportPlanningSheetId ;

    delete from DPL_PS_COMMENT
    where PLANNING_SHEET_ID = aSalesSupportPlanningSheetId ;

    delete from DPL_PS_STATE_HISTORY
    where PLANNING_SHEET_ID = aSalesSupportPlanningSheetId ;

    delete from DPL_PS_USER_RELATION
    where PLANNING_SHEET_ID = aSalesSupportPlanningSheetId ;
  
    delete from DPL_PLANNING_SHEET_RELATION
    where PLANNING_SHEET_ID = aSalesSupportPlanningSheetId ;

    delete from DPL_SS_PLANNING_SHEET
    where PLANNING_SHEET_ID = aSalesSupportPlanningSheetId ;
  
    delete from DPL_PLANNING_SHEET
    where PLANNING_SHEET_ID = aSalesSupportPlanningSheetId ;
  end;

begin
  deleteSSPlanningSheet(50138000);
end;
/

commit
