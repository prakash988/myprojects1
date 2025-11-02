/**
 * Updating of planning sheet history
 * (c) 2010 Baader Computer, Roman Kunovsky
 */

declare
  locPlanningSheetStateHistoryId int;
 
  cursor planningSheetCursor is
    select * from DPL_PLANNING_SHEET 
    where PLANNING_SHEET_ID >= 1000000 and CREATE_USER_ID is not null and 
      (STATE = 'D' or CHANGE_USER_ID is not null);

begin
  for locPlanningSheet in planningSheetCursor loop
  
    select S_DPL_PS_STATE_HISTORY.nextval into locPlanningSheetStateHistoryId from dual;
    
    insert into DPL_PS_STATE_HISTORY (
        PS_STATE_HISTORY_ID,
        PLANNING_SHEET_ID,
        STATE,
        CREATE_DATE,
        CREATE_USER_ID,
        CHANGE_DATE,
        CHANGE_USER_ID
    )
    values (
        locPlanningSheetStateHistoryId,
        locPlanningSheet.PLANNING_SHEET_ID,
        'D',
        locPlanningSheet.CREATE_DATE,
        locPlanningSheet.CREATE_USER_ID,
        locPlanningSheet.CREATE_DATE,
        locPlanningSheet.CREATE_USER_ID
    );
  
    if (locPlanningSheet.STATE <> 'D') then
      select S_DPL_PS_STATE_HISTORY.nextval into locPlanningSheetStateHistoryId from dual;
      
      insert into DPL_PS_STATE_HISTORY (
          PS_STATE_HISTORY_ID,
          PLANNING_SHEET_ID,
          STATE,
          CREATE_DATE,
          CREATE_USER_ID,
          CHANGE_DATE,
          CHANGE_USER_ID
      )
      values (
          locPlanningSheetStateHistoryId,
          locPlanningSheet.PLANNING_SHEET_ID,
          locPlanningSheet.STATE,
          locPlanningSheet.CHANGE_DATE,
          locPlanningSheet.CHANGE_USER_ID,
          locPlanningSheet.CHANGE_DATE,
          locPlanningSheet.CHANGE_USER_ID
      );
    
    end if;
  end loop;

  commit;
end;

