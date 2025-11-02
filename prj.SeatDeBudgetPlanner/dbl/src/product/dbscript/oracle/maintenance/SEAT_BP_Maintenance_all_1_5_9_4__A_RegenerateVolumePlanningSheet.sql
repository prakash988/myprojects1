/*
  Regenerates the volume planning sheet

  (c) 2012 Baader Computer, Roman Kunovsky
*/

SET SERVEROUTPUT ON size 1000000;

declare

  /*
   * Returns all volume values which are not valid for the customer category structure
   */
  cursor invalidVolumeValueCursor(aPlanningSheetId IN int, aCustomerCategoryStructureId IN int) is
    select psvv.*, vc.VALUE_CONTEXT_TYPE, vl.CUSTOMER_CATEGORY_ID, vl.CAR_MODEL_ID
    from DPL_PS_VOLUME_VALUE psvv
         join LPL_VALUE_CONTEXT vc on (psvv.VALUE_CONTEXT_ID = vc.VALUE_CONTEXT_ID) 
         join LPL_VALUE_LEVEL vl on (vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID) 
    where (psvv.PLANNING_SHEET_ID = aPlanningSheetId) and 
          (vl.CUSTOMER_CATEGORY_ID is not null) and 
          not exists (select 1 from V_CUSTOMER_CATEGORY_STRUCTURE ccs where ccs.CC_STRUCTURE_ID = aCustomerCategoryStructureId and ccs.CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID);

  /*
   * Returns all parent volume values 
   */
  cursor parentVolumeValueCursor(aPlanningSheetId IN int, aCustomerCategoryStructureId IN int) is
    select psvv.*, vc.VALUE_CONTEXT_TYPE, vl.CUSTOMER_CATEGORY_ID, vl.CAR_MODEL_ID
    from DPL_PS_VOLUME_VALUE psvv
         join LPL_VALUE_CONTEXT vc on (psvv.VALUE_CONTEXT_ID = vc.VALUE_CONTEXT_ID) 
         join LPL_VALUE_LEVEL vl on (vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID) 
    where (psvv.PLANNING_SHEET_ID = aPlanningSheetId) and 
          (vl.CAR_MODEL_ID is not null) and
          ((vl.CUSTOMER_CATEGORY_ID is null) or 
          exists (select 1 
                  from DPL_PS_VOLUME_VALUE psvv2
                       join LPL_VALUE_CONTEXT vc2 on (psvv2.VALUE_CONTEXT_ID = vc2.VALUE_CONTEXT_ID) 
                       join LPL_VALUE_LEVEL vl2 on (vc2.VALUE_LEVEL_ID = vl2.VALUE_LEVEL_ID)
                       join V_CUSTOMER_CATEGORY_STRUCTURE ccsi on (ccsi.CC_STRUCTURE_ID = aCustomerCategoryStructureId) and (ccsi.CUSTOMER_CATEGORY_ID = vl2.CUSTOMER_CATEGORY_ID)
                  where (psvv2.PLANNING_SHEET_ID = psvv.PLANNING_SHEET_ID) and
                        ((psvv2.MONTH is null and psvv.MONTH is null) or (psvv2.MONTH = psvv.MONTH)) and
                        ((psvv2.YEAR is null and psvv.YEAR is null) or (psvv2.YEAR = psvv.YEAR)) and
                        (vc2.VALUE_CONTEXT_TYPE = vc.VALUE_CONTEXT_TYPE) and
                        (vl2.CAR_MODEL_ID = vl.CAR_MODEL_ID) and
                        (ccsi.PARENT_CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID)));

  /*
   * Returns all volume values which are the leaves
   */
  cursor leafVolumeValueCursor(aPlanningSheetId IN int, aCustomerCategoryStructureId IN int) is
    select psvv.*, vc.VALUE_CONTEXT_TYPE, vl.CUSTOMER_CATEGORY_ID, vl.CAR_MODEL_ID
    from DPL_PS_VOLUME_VALUE psvv
         join LPL_VALUE_CONTEXT vc on (psvv.VALUE_CONTEXT_ID = vc.VALUE_CONTEXT_ID) 
         join LPL_VALUE_LEVEL vl on (vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID) 
    where (psvv.PLANNING_SHEET_ID = aPlanningSheetId) and 
          (vl.CAR_MODEL_ID is not null) and
          not ((vl.CUSTOMER_CATEGORY_ID is null) or 
          exists (select 1 
                  from DPL_PS_VOLUME_VALUE psvv2
                       join LPL_VALUE_CONTEXT vc2 on (psvv2.VALUE_CONTEXT_ID = vc2.VALUE_CONTEXT_ID) 
                       join LPL_VALUE_LEVEL vl2 on (vc2.VALUE_LEVEL_ID = vl2.VALUE_LEVEL_ID)
                       join V_CUSTOMER_CATEGORY_STRUCTURE ccsi on (ccsi.CC_STRUCTURE_ID = aCustomerCategoryStructureId) and (ccsi.CUSTOMER_CATEGORY_ID = vl2.CUSTOMER_CATEGORY_ID)
                  where (psvv2.PLANNING_SHEET_ID = psvv.PLANNING_SHEET_ID) and
                        ((psvv2.MONTH is null and psvv.MONTH is null) or (psvv2.MONTH = psvv.MONTH)) and
                        ((psvv2.YEAR is null and psvv.YEAR is null) or (psvv2.YEAR = psvv.YEAR)) and
                        (vc2.VALUE_CONTEXT_TYPE = vc.VALUE_CONTEXT_TYPE) and
                        (vl2.CAR_MODEL_ID = vl.CAR_MODEL_ID) and
                        (ccsi.PARENT_CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID)));

  /*
   * Resolves identifier of the customer category structure for the given planning sheet
   */
  function resolveCCStructureId(aPlanningSheetId IN int) return int is
    locCustomerCategoryStructureId int;
  begin
    select CC_STRUCTURE_ID
    into locCustomerCategoryStructureId
    from DPL_PLANNING_SHEET
    where PLANNING_SHEET_ID = aPlanningSheetId;
    
    return locCustomerCategoryStructureId;
  end;

  /*
   * Deletes volume value including history records
   */
  procedure deleteVolumeValue(aVolumeValueId IN int) is
  begin
    delete from DPL_PS_VOLUME_VALUE_HISTORY
    where PS_VOLUME_VALUE_ID = aVolumeValueId;
    
    delete from DPL_PS_VOLUME_VALUE
    where PS_VOLUME_VALUE_ID = aVolumeValueId;
  end;

  function resolveParentValueContextId(aValueContextId IN int, aCustomerCategoryStructureId IN int) return int is
    locValueContextType varchar2(1);
    locCarModelId int;
    locCustomerCategoryId int;
    locParentValueContextId int;
  begin
    select vc.VALUE_CONTEXT_TYPE, vl.CAR_MODEL_ID, vl.CUSTOMER_CATEGORY_ID
    into locValueContextType, locCarModelId, locCustomerCategoryId
    from LPL_VALUE_CONTEXT vc
         join LPL_VALUE_LEVEL vl on (vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID)
    where vc.VALUE_CONTEXT_ID = aValueContextId;     
  
    if (locCustomerCategoryId is null) then
      return null;
    end if;
  
    select ccs.PARENT_CUSTOMER_CATEGORY_ID
    into locCustomerCategoryId
    from V_CUSTOMER_CATEGORY_STRUCTURE ccs
    where ccs.CC_STRUCTURE_ID = aCustomerCategoryStructureId and ccs.CUSTOMER_CATEGORY_ID = locCustomerCategoryId;
    
    select vc.VALUE_CONTEXT_ID
    into locParentValueContextId
    from LPL_VALUE_CONTEXT vc
         join LPL_VALUE_LEVEL vl on (vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID)
    where (vc.VALUE_CONTEXT_TYPE = locValueContextType) and 
          ((locCarModelId is null and vl.CAR_MODEL_ID is null) or (locCarModelId = vl.CAR_MODEL_ID)) and     
          ((locCustomerCategoryId is null and vl.CUSTOMER_CATEGORY_ID is null) or (locCustomerCategoryId = vl.CUSTOMER_CATEGORY_ID));
    
    return locParentValueContextId;
  end;

  function insertVolumeValue(aPlanningSheetId IN int, aValueContextId IN int, aMonth IN varchar2, aYear IN int) return int is
    locVolumeValueId int;
  begin
    select max(PS_VOLUME_VALUE_ID)
    into locVolumeValueId
    from DPL_PS_VOLUME_VALUE
    where PS_VOLUME_VALUE_ID between 1000000 and 2000000;
    
    if (locVolumeValueId is null) then
      locVolumeValueId := 1000000;
    else 
      locVolumeValueId := locVolumeValueId + 1;
    end if ;
    
    insert into DPL_PS_VOLUME_VALUE (
      PS_VOLUME_VALUE_ID,
      PLANNING_SHEET_ID,
      VALUE_CONTEXT_ID,
      MONTH,
      YEAR
    )
    values (
      locVolumeValueId,
      aPlanningSheetId,
      aValueContextId,
      aMonth,
      aYear
    );
    
    return locVolumeValueId;
  end;

  function resolveVolumeValueId(aPlanningSheetId IN int, aValueContextId IN int, aMonth IN varchar2, aYear IN int) return int is
    locVolumeValueId int;
  begin
    select PS_VOLUME_VALUE_ID
    into locVolumeValueId
    from DPL_PS_VOLUME_VALUE
    where PLANNING_SHEET_ID = aPlanningSheetId and VALUE_CONTEXT_ID = aValueContextId and 
      ((aMonth is null) and (MONTH is null) or (MONTH = aMonth)) and
      ((aYear is null) and (YEAR is null) or (YEAR = aYear));
    
    return locVolumeValueId;
    
    exception
      when NO_DATA_FOUND then 
        return insertVolumeValue(aPlanningSheetId, aValueContextId, aMonth, aYear);
  end;
  
  procedure updateVolumeValue(aPlanningSheetId IN int, aValueContextId IN int, aMonth varchar, aYear IN int,
    aValueDelta IN int, aSerialModelPortionDelta IN int, aSpecialModelPortionDelta IN int, aCustomerCategoryStructureId IN int) is
    locVolumeValueId int;
    locParentValueContextId int;
  begin
     locVolumeValueId := resolveVolumeValueId(aPlanningSheetId, aValueContextId, aMonth, aYear);
     
     update DPL_PS_VOLUME_VALUE
     set VALUE = case when aValueDelta is null then VALUE else (coalesce(VALUE, 0) + aValueDelta) end,
      SERIAL_MODEL_PORTION = case when aSerialModelPortionDelta is null then SERIAL_MODEL_PORTION else (coalesce(SERIAL_MODEL_PORTION, 0) + aSerialModelPortionDelta) end,
      SPECIAL_MODEL_PORTION = case when aSpecialModelPortionDelta is null then SPECIAL_MODEL_PORTION else (coalesce(SPECIAL_MODEL_PORTION, 0) + aSpecialModelPortionDelta) end
     where PS_VOLUME_VALUE_ID = locVolumeValueId;
     
     locParentValueContextId := resolveParentValueContextId(aValueContextId, aCustomerCategoryStructureId);
     if (locParentValueContextId is not null) then
       updateVolumeValue(aPlanningSheetId, locParentValueContextId, aMonth, aYear, aValueDelta, aSerialModelPortionDelta, aSpecialModelPortionDelta, aCustomerCategoryStructureId);
     end if;
  end;
  
  
  procedure regenerateVolumePlanningSheet(aPlanningSheetId IN int) is
    locCustomerCategoryStructureId int;
    locParentValueContextId int;
  begin
  
    /* Resolves identifier of the customer category structure */
    locCustomerCategoryStructureId := resolveCCStructureId(aPlanningSheetId);
    
    /* Delete volume values with invalid customer categories */
    for locVolumeValue in invalidVolumeValueCursor(aPlanningSheetId, locCustomerCategoryStructureId) loop
      deleteVolumeValue(locVolumeValue.PS_VOLUME_VALUE_ID);
      
      dbms_output.put_line('Invalid volume value: ' || locVolumeValue.PS_VOLUME_VALUE_ID || ' (month: ' || locVolumeValue.MONTH || ', year: ' || locVolumeValue.YEAR || ', value context: ' || locVolumeValue.VALUE_CONTEXT_TYPE || ', car model: ' || locVolumeValue.CAR_MODEL_ID || ', customer category: ' || locVolumeValue.CUSTOMER_CATEGORY_ID || ')');
    end loop;
    
    /* Clear all parent volume values */
    for locVolumeValue in parentVolumeValueCursor(aPlanningSheetId, locCustomerCategoryStructureId) loop
      update DPL_PS_VOLUME_VALUE
      set VALUE = null, SERIAL_MODEL_PORTION = null, SPECIAL_MODEL_PORTION = null 
      where PS_VOLUME_VALUE_ID = locVolumeValue.PS_VOLUME_VALUE_ID;
      
      dbms_output.put_line('Parent volume value: ' || locVolumeValue.PS_VOLUME_VALUE_ID || ' (month: ' || locVolumeValue.MONTH || ', year: ' || locVolumeValue.YEAR || ', value context: ' || locVolumeValue.VALUE_CONTEXT_TYPE || ', car model: ' || locVolumeValue.CAR_MODEL_ID || ', customer category: ' || locVolumeValue.CUSTOMER_CATEGORY_ID || ')');
    end loop;
    
    /* Iterate through all leaves */
    for locVolumeValue in leafVolumeValueCursor(aPlanningSheetId, locCustomerCategoryStructureId) loop
      locParentValueContextId := resolveParentValueContextId(locVolumeValue.VALUE_CONTEXT_ID, locCustomerCategoryStructureId);
      if (locParentValueContextId is not null) then
        dbms_output.put_line('Leaf volume value: ' || locVolumeValue.PS_VOLUME_VALUE_ID || ' (month: ' || locVolumeValue.MONTH || ', year: ' || locVolumeValue.YEAR || ', value context: ' || locVolumeValue.VALUE_CONTEXT_TYPE || ', car model: ' || locVolumeValue.CAR_MODEL_ID || ', customer category: ' || locVolumeValue.CUSTOMER_CATEGORY_ID || ', parent value context: ' || locParentValueContextId || ')');
        
        updateVolumeValue(locVolumeValue.PLANNING_SHEET_ID, locParentValueContextId, locVolumeValue.MONTH, locVolumeValue.YEAR, 
          locVolumeValue.VALUE, locVolumeValue.SERIAL_MODEL_PORTION, locVolumeValue.SPECIAL_MODEL_PORTION, locCustomerCategoryStructureId);
      else
        dbms_output.put_line('Leaf volume value: ' || locVolumeValue.PS_VOLUME_VALUE_ID || ' (month: ' || locVolumeValue.MONTH || ', year: ' || locVolumeValue.YEAR || ', value context: ' || locVolumeValue.VALUE_CONTEXT_TYPE || ', car model: ' || locVolumeValue.CAR_MODEL_ID || ', customer category: ' || locVolumeValue.CUSTOMER_CATEGORY_ID || ', parent value context: NOT FOUND!)');
      end if;
    end loop;
  
  end;
  
  
begin
  -- Budget AK regenerateVolumePlanningSheet(50084000);
  -- Budget AE regenerateVolumePlanningSheet(50084001);
  -- Budget WS regenerateVolumePlanningSheet(50084002);
  
  -- FC AK regenerateVolumePlanningSheet(50084003);
  -- FC AE regenerateVolumePlanningSheet(50084004);
  -- FC WS 
  regenerateVolumePlanningSheet(50084005);
  -- FC VFW regenerateVolumePlanningSheet(50084006);
end;
/

commit;
