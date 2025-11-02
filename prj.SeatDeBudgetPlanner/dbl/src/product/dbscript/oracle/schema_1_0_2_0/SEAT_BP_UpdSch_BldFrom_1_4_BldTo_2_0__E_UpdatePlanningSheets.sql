/**
 * Update of planning sheet volume values
 * (c) 2010 Baader Computer, Roman Kunovsky
 */
declare
  cursor plannigSheetVolumeValueCursor is
    select psvv.PLANNING_SHEET_ID, pvc.VALUE_CONTEXT_ID as PARENT_VALUE_CONTEXT_ID, psvv.VALUE, psvv.MONTH, psvv.YEAR 
    from DPL_PS_VOLUME_VALUE psvv
         join LPL_VALUE_CONTEXT vc on (vc.VALUE_CONTEXT_ID = psvv.VALUE_CONTEXT_ID)
         join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID)
         join LCU_CUSTOMER_CATEGORY cc on (cc.CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID)
         left outer join LPL_VALUE_LEVEL pvl on (pvl.CUSTOMER_CATEGORY_ID = cc.PARENT_CUSTOMER_CATEGORY_ID and pvl.CAR_MODEL_ID = vl.CAR_MODEL_ID)
         left outer join LPL_VALUE_CONTEXT pvc on (pvc.VALUE_LEVEL_ID = pvl.VALUE_LEVEL_ID and pvc.VALUE_CONTEXT_TYPE = vc.VALUE_CONTEXT_TYPE)
    where (cc.PARENT_CUSTOMER_CATEGORY_ID in (51, 52));

  function findPlanningSheetVolumeValue(aPlanningSheetId IN int, aValueContextId IN int, aMonth IN varchar2, aYear IN int) return int is
    locPlanningSheetVolumeValueId int;                
  begin
    if ((aMonth is not null) and (aYear is null)) then
      select psvv.PS_VOLUME_VALUE_ID 
      into locPlanningSheetVolumeValueId
      from DPL_PS_VOLUME_VALUE psvv
      where (psvv.PLANNING_SHEET_ID = aPlanningSheetId) and
            (psvv.VALUE_CONTEXT_ID = aValueContextId) and
            (psvv.MONTH = aMonth) and
            (psvv.YEAR is null);
    elsif ((aMonth is null) and (aYear is not null)) then
      select psvv.PS_VOLUME_VALUE_ID 
      into locPlanningSheetVolumeValueId
      from DPL_PS_VOLUME_VALUE psvv
      where (psvv.PLANNING_SHEET_ID = aPlanningSheetId) and
            (psvv.VALUE_CONTEXT_ID = aValueContextId) and
            (psvv.MONTH is null) and
            (psvv.YEAR = aYear);
    else 
      raise_application_error(-20002, 'Invalid month and year combination!');
    end if;
    
    return locPlanningSheetVolumeValueId;
    
    exception
      when NO_DATA_FOUND then return null;
  end;

  procedure updatePlanningSheetVolumeValue(aPlanningSheetId IN int, aValueContextId IN int, aValue IN int, aMonth IN varchar2, aYear IN int) is
    locPlanningSheetVolumeValueId int;                
  begin
    locPlanningSheetVolumeValueId := findPlanningSheetVolumeValue(aPlanningSheetId, aValueContextId, aMonth, aYear);
    if (locPlanningSheetVolumeValueId is null) then
      select S_DPL_PS_VOLUME_VALUE.nextval into locPlanningSheetVolumeValueId from dual;
    
      insert into DPL_PS_VOLUME_VALUE
      (PS_VOLUME_VALUE_ID,
       PLANNING_SHEET_ID,
       VALUE_CONTEXT_ID,
       VALUE,
       MONTH,
       YEAR)
      values (
        locPlanningSheetVolumeValueId,
        aPlanningSheetId,
        aValueContextId,
        aValue,
        aMonth,
        aYear
      );
    else
      update DPL_PS_VOLUME_VALUE
      set VALUE = aValue + VALUE
      where (PS_VOLUME_VALUE_ID = locPlanningSheetVolumeValueId) and (VALUE is not null);

      update DPL_PS_VOLUME_VALUE
      set VALUE = aValue
      where (PS_VOLUME_VALUE_ID = locPlanningSheetVolumeValueId) and (VALUE is null);
    end if;  
  end;

begin
  for locPlannigSheetVolumeValue in plannigSheetVolumeValueCursor loop
    if (locPlannigSheetVolumeValue.PARENT_VALUE_CONTEXT_ID is null) then
      raise_application_error(-20001, 'Parent value context was not found!');
    end if;
  
    updatePlanningSheetVolumeValue(locPlannigSheetVolumeValue.PLANNING_SHEET_ID, locPlannigSheetVolumeValue.PARENT_VALUE_CONTEXT_ID, locPlannigSheetVolumeValue.VALUE, locPlannigSheetVolumeValue.MONTH, locPlannigSheetVolumeValue.YEAR);
  end loop;

  commit;
end;