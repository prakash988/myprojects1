
declare
  locPlanningSheetId int;
  locNewVolumeValueId int;
  locValueContextId int;

  cursor planningSheetVolumeValueCursor(aPlanningSheetId IN int) is
    select vc.VALUE_CONTEXT_TYPE, vl.CAR_MODEL_ID, 
           psvv.MONTH, sum(psvv.VALUE) as VALUE, 
           sum(psvv.SERIAL_MODEL_PORTION) as SERIAL_MODEL_PORTION, 
           sum(psvv.SPECIAL_MODEL_PORTION) as SPECIAL_MODEL_PORTION 
    from DPL_PS_VOLUME_VALUE psvv
         join LPL_VALUE_CONTEXT vc on (psvv.VALUE_CONTEXT_ID = vc.VALUE_CONTEXT_ID)
         join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID)
    where psvv.PLANNING_SHEET_ID = aPlanningSheetId and vl.CUSTOMER_CATEGORY_ID  in (2, 64, 21, 15, 19, 53) group by vc.VALUE_CONTEXT_TYPE, vl.CAR_MODEL_ID, psvv.MONTH;

  cursor planningSheetVolumeValueCur2(aPlanningSheetId IN int) is
    select vc.VALUE_CONTEXT_TYPE, vl.CAR_MODEL_ID, 
           psvv.MONTH, sum(psvv.VALUE) as VALUE, 
           sum(psvv.SERIAL_MODEL_PORTION) as SERIAL_MODEL_PORTION, 
           sum(psvv.SPECIAL_MODEL_PORTION) as SPECIAL_MODEL_PORTION 
    from DPL_PS_VOLUME_VALUE psvv
         join LPL_VALUE_CONTEXT vc on (psvv.VALUE_CONTEXT_ID = vc.VALUE_CONTEXT_ID)
         join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID)
    where psvv.PLANNING_SHEET_ID = aPlanningSheetId and vl.CUSTOMER_CATEGORY_ID = 5 and MONTH in ('11','12') group by vc.VALUE_CONTEXT_TYPE, vl.CAR_MODEL_ID, psvv.MONTH;


begin
  locPlanningSheetId := 50079012;

  delete from DPL_PS_VOLUME_VALUE
  where PLANNING_SHEET_ID = locPlanningSheetId and  PS_VOLUME_VALUE_ID between 1000000 and 2000000;
  
  
  select max(PS_VOLUME_VALUE_ID)
  into locNewVolumeValueId
  from DPL_PS_VOLUME_VALUE
  where PS_VOLUME_VALUE_ID between 1000000 and 2000000;
  
  for locPlanningSheetVolumeValue in planningSheetVolumeValueCursor(locPlanningSheetId) loop
    locNewVolumeValueId := locNewVolumeValueId + 1;
    
    select vc.VALUE_CONTEXT_ID
    into locValueContextId
    from LPL_VALUE_CONTEXT vc
         join LPL_VALUE_LEVEL vl on (vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID) 
    where vc.VALUE_CONTEXT_TYPE = locPlanningSheetVolumeValue.VALUE_CONTEXT_TYPE and vl.CAR_MODEL_ID = locPlanningSheetVolumeValue.CAR_MODEL_ID and vl.CUSTOMER_CATEGORY_ID = 65;
    
    insert into DPL_PS_VOLUME_VALUE (
      PS_VOLUME_VALUE_ID,
      PLANNING_SHEET_ID,
      VALUE_CONTEXT_ID,
      MONTH,
      VALUE,
      SERIAL_MODEL_PORTION,
      SPECIAL_MODEL_PORTION
    )
    values (
      locNewVolumeValueId,
      locPlanningSheetId,
      locValueContextId,
      locPlanningSheetVolumeValue.MONTH,
      locPlanningSheetVolumeValue.VALUE,
      locPlanningSheetVolumeValue.SERIAL_MODEL_PORTION,
      locPlanningSheetVolumeValue.SPECIAL_MODEL_PORTION
    );
  
  end loop;

  for locPlanningSheetVolumeValue in planningSheetVolumeValueCur2(locPlanningSheetId) loop
    locNewVolumeValueId := locNewVolumeValueId + 1;
    
    select vc.VALUE_CONTEXT_ID
    into locValueContextId
    from LPL_VALUE_CONTEXT vc
         join LPL_VALUE_LEVEL vl on (vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID) 
    where vc.VALUE_CONTEXT_TYPE = locPlanningSheetVolumeValue.VALUE_CONTEXT_TYPE and vl.CAR_MODEL_ID = locPlanningSheetVolumeValue.CAR_MODEL_ID and vl.CUSTOMER_CATEGORY_ID = 51;

  delete from DPL_PS_VOLUME_VALUE_HISTORY
  where PS_VOLUME_VALUE_ID in (
    select PS_VOLUME_VALUE_ID 
    from DPL_PS_VOLUME_VALUE
    where PLANNING_SHEET_ID = locPlanningSheetId and VALUE_CONTEXT_ID = locValueContextId);

    
    delete from DPL_PS_VOLUME_VALUE 
    where PLANNING_SHEET_ID = locPlanningSheetId and VALUE_CONTEXT_ID = locValueContextId;
    
    insert into DPL_PS_VOLUME_VALUE (
      PS_VOLUME_VALUE_ID,
      PLANNING_SHEET_ID,
      VALUE_CONTEXT_ID,
      MONTH,
      VALUE,
      SERIAL_MODEL_PORTION,
      SPECIAL_MODEL_PORTION
    )
    values (
      locNewVolumeValueId,
      locPlanningSheetId,
      locValueContextId,
      locPlanningSheetVolumeValue.MONTH,
      locPlanningSheetVolumeValue.VALUE,
      locPlanningSheetVolumeValue.SERIAL_MODEL_PORTION,
      locPlanningSheetVolumeValue.SPECIAL_MODEL_PORTION
    );
  
  end loop;


  delete from DPL_PS_VOLUME_VALUE_HISTORY
  where PS_VOLUME_VALUE_ID in (
    select PS_VOLUME_VALUE_ID 
    from DPL_PS_VOLUME_VALUE
    where PLANNING_SHEET_ID = locPlanningSheetId and VALUE_CONTEXT_ID in (select vc.VALUE_CONTEXT_ID
        from LPL_VALUE_CONTEXT vc
             join LPL_VALUE_LEVEL vl on (vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID) 
        where vl.CUSTOMER_CATEGORY_ID = 5));



  delete from DPL_PS_VOLUME_VALUE
  where PLANNING_SHEET_ID = locPlanningSheetId and VALUE_CONTEXT_ID in (select vc.VALUE_CONTEXT_ID
    from LPL_VALUE_CONTEXT vc
         join LPL_VALUE_LEVEL vl on (vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID) 
    where vl.CUSTOMER_CATEGORY_ID = 5);

  delete from DPL_PLANNING_SHEET_RELATION
  where PLANNING_SHEET_ID = locPlanningSheetId;

  update DPL_PLANNING_SHEET
  set CC_STRUCTURE_ID = 4000
  where PLANNING_SHEET_ID = locPlanningSheetId;
  
  commit;
  --rollback;
end;
