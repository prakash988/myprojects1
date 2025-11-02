/**
 * Copies volume planning sheet
 * (c) 2012 Baader Computer, Roman Kunovsky
 */

declare
  locSourcePlanningSheetId int;
  locTargetPlanningSheetId int;
  locPlanningSheetVolumeValueId int;
  locPlanningSheetCCContextId int;
  locCount int;
  
  cursor planningSheetVolumeValueCursor(aPlanningSheetId IN int) is
    select *
    from DPL_PS_VOLUME_VALUE psvv
    where psvv.PLANNING_SHEET_ID = aPlanningSheetId;

  cursor planningSheetCCContextCursor(aPlanningSheetId IN int) is
    select *
    from DPL_PS_CC_CONTEXT psccc
    where psccc.PLANNING_SHEET_ID = aPlanningSheetId;

begin
  locSourcePlanningSheetId := ?;
  locTargetPlanningSheetId := ?;

  select count(*)
  into locCount
  from DPL_PS_VOLUME_VALUE
  where PLANNING_SHEET_ID = locTargetPlanningSheetId;
  
  if (locCount is null) then
    raise_application_error(-20001, 'Planning sheet ' || locTargetPlanningSheetId || ' does not exists!'); 
  end if;

  if (locCount > 0) then
    raise_application_error(-20001, 'There already exists volume values for the planning sheet ' || locTargetPlanningSheetId || '!'); 
  end if;


  select count(*)
  into locCount
  from DPL_PS_CC_CONTEXT
  where PLANNING_SHEET_ID = locTargetPlanningSheetId;
  
  if (locCount > 0) then
    raise_application_error(-20001, 'There already exists definition of planning levels for the planning sheet ' || locTargetPlanningSheetId || '!'); 
  end if;


  /* Copying of planning levels */
  
  select max(PS_CC_CONTEXT_ID) into locPlanningSheetCCContextId from DPL_PS_CC_CONTEXT where PS_CC_CONTEXT_ID between 1000000 and 2000000;
  if (locPlanningSheetCCContextId is null) then
    locPlanningSheetCCContextId := 1000000;
  end if;

  for locPlanningSheetCCContext in planningSheetCCContextCursor(locSourcePlanningSheetId) loop
    locPlanningSheetCCContextId := locPlanningSheetCCContextId + 1;
    
    insert into DPL_PS_CC_CONTEXT (
      PS_CC_CONTEXT_ID,
      PLANNING_SHEET_ID,
      CUSTOMER_CATEGORY_ID,
      ACTIVE,
      PLANNING_CUSTOMER_CATEGORY
    )
    values (
      locPlanningSheetCCContextId,
      locTargetPlanningSheetId,
      locPlanningSheetCCContext.CUSTOMER_CATEGORY_ID,
      locPlanningSheetCCContext.ACTIVE,
      locPlanningSheetCCContext.PLANNING_CUSTOMER_CATEGORY
    );
  
  end loop;


  /* Copying of volume values */

  select max(PS_VOLUME_VALUE_ID) into locPlanningSheetVolumeValueId from DPL_PS_VOLUME_VALUE where PS_VOLUME_VALUE_ID between 1000000 and 2000000;
  if (locPlanningSheetVolumeValueId is null) then
    locPlanningSheetVolumeValueId := 1000000;
  end if;
  
  for locPlanningSheetVolumeValue in planningSheetVolumeValueCursor(locSourcePlanningSheetId) loop
    locPlanningSheetVolumeValueId := locPlanningSheetVolumeValueId + 1;
    
    insert into DPL_PS_VOLUME_VALUE (
      PS_VOLUME_VALUE_ID,
      PLANNING_SHEET_ID,
      VALUE_CONTEXT_ID,
      MONTH,
      YEAR,
      VALUE,
      SERIAL_MODEL_PORTION,
      SPECIAL_MODEL_PORTION
    )
    values (
      locPlanningSheetVolumeValueId,
      locTargetPlanningSheetId,
      locPlanningSheetVolumeValue.VALUE_CONTEXT_ID,
      locPlanningSheetVolumeValue.MONTH,
      locPlanningSheetVolumeValue.YEAR,
      locPlanningSheetVolumeValue.VALUE,
      locPlanningSheetVolumeValue.SERIAL_MODEL_PORTION,
      locPlanningSheetVolumeValue.SPECIAL_MODEL_PORTION
    );
  
  end loop;
end;
/

commit;
