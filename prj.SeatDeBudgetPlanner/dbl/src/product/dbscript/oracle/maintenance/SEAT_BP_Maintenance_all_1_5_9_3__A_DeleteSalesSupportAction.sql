
declare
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
      
      delete from DPL_SS_ASSISTANT_TOTAL_ITEM
      where SS_ASSISTANT_ID = aSalesSupportAssistantId;
      
    end loop;
    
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

begin
  deleteSalesSupportAction(50004050);
end;
/

commit;