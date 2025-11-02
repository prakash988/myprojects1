
SET SERVEROUTPUT ON size 1000000;


declare
  locPlanningSheetId int;
  locPlanningSheetVolumeValueId int;


cursor missingVolumeValuesCursor is
  select vc.VALUE_CONTEXT_ID, mr.MONTH, null as YEAR, mr.SPECIAL_MODEL_PORTION, mr.SERIAL_MODEL_PORTION, mr.TOTAL_VALUE as VALUE
  from dwh_user.fc_ak_missingrecorde2 mr
       join LCA_CAR_MODEL cm on (mr.CAR_LINE_CODE = cm.CAR_MODEL_CODE)
       join LPL_VALUE_LEVEL vl on (vl.CAR_MODEL_ID = cm.CAR_MODEL_ID and vl.CUSTOMER_CATEGORY_ID = mr.CUSTOMER_CATEGORY_ID)
       join LPL_VALUE_CONTEXT vc on (vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID and vc.VALUE_CONTEXT_TYPE = 'P');


begin
  locPlanningSheetId := 50087033;

  /* Changing of the planning levels */
  insert into DPL_PS_CC_CONTEXT (
    PS_CC_CONTEXT_ID,
    PLANNING_SHEET_ID,
    CUSTOMER_CATEGORY_ID,
    ACTIVE,
    PLANNING_CUSTOMER_CATEGORY
  )
  values (
    1000169,
    locPlanningSheetId,
    35,
    1,
    1
  );

  insert into DPL_PS_CC_CONTEXT (
    PS_CC_CONTEXT_ID,
    PLANNING_SHEET_ID,
    CUSTOMER_CATEGORY_ID,
    ACTIVE,
    PLANNING_CUSTOMER_CATEGORY
  )
  values (
    1000170,
    locPlanningSheetId,
    36,
    1,
    1
  );

  insert into DPL_PS_CC_CONTEXT (
    PS_CC_CONTEXT_ID,
    PLANNING_SHEET_ID,
    CUSTOMER_CATEGORY_ID,
    ACTIVE,
    PLANNING_CUSTOMER_CATEGORY
  )
  values (
    1000171,
    locPlanningSheetId,
    37,
    1,
    1
  );

  update DPL_PS_CC_CONTEXT
  set PLANNING_CUSTOMER_CATEGORY = 0
  where PLANNING_SHEET_ID = locPlanningSheetId and CUSTOMER_CATEGORY_ID = 34;


  /* Insert of missing volume values */
  select max(PS_VOLUME_VALUE_ID) into locPlanningSheetVolumeValueId from DPL_PS_VOLUME_VALUE where PS_VOLUME_VALUE_ID between 1000000 and 2000000;
  if (locPlanningSheetVolumeValueId is null) then
    locPlanningSheetVolumeValueId := 1000000;
  end if;
  
  for locPlanningSheetVolumeValue in missingVolumeValuesCursor loop
    
    locPlanningSheetVolumeValueId := locPlanningSheetVolumeValueId + 1;
    
    delete from DPL_PS_VOLUME_VALUE
    where DPL_PS_VOLUME_VALUE.PLANNING_SHEET_ID = locPlanningSheetId and DPL_PS_VOLUME_VALUE.VALUE_CONTEXT_ID = locPlanningSheetVolumeValue.VALUE_CONTEXT_ID and trim(DPL_PS_VOLUME_VALUE.MONTH) = trim(locPlanningSheetVolumeValue.MONTH);
     
    dbms_output.put_line('Insert volume value: ' || locPlanningSheetVolumeValueId || ' (month: ' || locPlanningSheetVolumeValue.MONTH || ', year: ' || locPlanningSheetVolumeValue.YEAR || ', value context: ' || locPlanningSheetVolumeValue.VALUE_CONTEXT_ID || ')');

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
      locPlanningSheetId,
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