/**
 * Copies volume planning sheet
 * (c) 2012 Baader Computer, Roman Kunovsky
 */

declare
  type ID_ARRAY is table of int;
  type ID_ARRAY_LIST_TYPE is table of ID_ARRAY; 

  type VALUE_CONTEXT_TYPE_ARRAY is table of varchar2(1);


  cursor planningSheetVolumeValueCursor(aPlanningSheetId IN int) is
    select psvv.*, vc.VALUE_CONTEXT_TYPE
    from DPL_PS_VOLUME_VALUE psvv
         join LPL_VALUE_CONTEXT vc on (psvv.VALUE_CONTEXT_ID = vc.VALUE_CONTEXT_ID) 
    where (psvv.PLANNING_SHEET_ID = aPlanningSheetId) and (psvv.VALUE is not null);

  cursor planningSheetCCContextCursor(aPlanningSheetId IN int) is
    select *
    from DPL_PS_CC_CONTEXT psccc
    where psccc.PLANNING_SHEET_ID = aPlanningSheetId;

  function resolveMappedCustomerCategory(aCustomerCategoryId IN int, aCustomerCategoryMappingTable IN ID_ARRAY_LIST_TYPE) return int is
  begin
    if (aCustomerCategoryMappingTable.count = 0) then
      return aCustomerCategoryId;
    end if;
  
    for i in aCustomerCategoryMappingTable.first..aCustomerCategoryMappingTable.last loop
      if (aCustomerCategoryMappingTable(i)(1) = aCustomerCategoryId) then
        return aCustomerCategoryMappingTable(i)(2);
      end if;
    end loop;
    
    return aCustomerCategoryId;
  end;

  function isMappedCustomerCategory(aCustomerCategoryId IN int, aCustomerCategoryMappingTable IN ID_ARRAY_LIST_TYPE) return int is
  begin
    if (aCustomerCategoryMappingTable.count = 0) then
      return 0;
    end if;
  
    for i in aCustomerCategoryMappingTable.first..aCustomerCategoryMappingTable.last loop
      if (aCustomerCategoryMappingTable(i)(2) = aCustomerCategoryId) then
        return 1;
      end if;
    end loop;
    
    return 0;
  end;


  function resolveMappedValueContext(aValueContextId IN int, aCustomerCategoryMappingTable IN ID_ARRAY_LIST_TYPE) return int is
    locValueContextType varchar2(1);
    locCarModelId int;
    locCustomerCategoryId int;
    locMappedCustomerCategoryId int;
    locMappedValueContextId int;
  begin
    select vc.VALUE_CONTEXT_TYPE, vl.CAR_MODEL_ID, vl.CUSTOMER_CATEGORY_ID
    into locValueContextType, locCarModelId, locCustomerCategoryId
    from LPL_VALUE_CONTEXT vc
         join LPL_VALUE_LEVEL vl on (vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID)
    where vc.VALUE_CONTEXT_ID = aValueContextId;     
  
    if (isMappedCustomerCategory(locCustomerCategoryId, aCustomerCategoryMappingTable) = 1) then
      return null;
    end if;
  
    locMappedCustomerCategoryId := resolveMappedCustomerCategory(locCustomerCategoryId, aCustomerCategoryMappingTable);
  
    if (locMappedCustomerCategoryId = locCustomerCategoryId) then
      return aValueContextId;
    end if;
  
    
    select vc.VALUE_CONTEXT_ID
    into locMappedValueContextId
    from LPL_VALUE_CONTEXT vc
         join LPL_VALUE_LEVEL vl on (vc.VALUE_LEVEL_ID = vl.VALUE_LEVEL_ID)
    where (vc.VALUE_CONTEXT_TYPE = locValueContextType) and 
          ((locCarModelId is null and vl.CAR_MODEL_ID is null) or (locCarModelId = vl.CAR_MODEL_ID)) and     
          ((locCustomerCategoryId is null and vl.CUSTOMER_CATEGORY_ID is null) or (locMappedCustomerCategoryId = vl.CUSTOMER_CATEGORY_ID));
    
    return locMappedValueContextId;
  end;

  function isValueContextTypeSupported(aValueContextType IN varchar2, aSupportedValueContextTypes IN VALUE_CONTEXT_TYPE_ARRAY) return int is
  begin
    if (aSupportedValueContextTypes.count = 0) then
      return 1;
    end if;
    
    for i in aSupportedValueContextTypes.first..aSupportedValueContextTypes.last loop
      if (aSupportedValueContextTypes(i) = aValueContextType) then
        return 1;
      end if;
    end loop;
    
    return 0;
  end;

  procedure copyVolumePlanningSheet(aSourcePlanningSheetId IN int, aTargetPlanningSheetId IN int, aDeleteVolumeValues IN int, 
    aCustomerCategoryMappingTable IN ID_ARRAY_LIST_TYPE, aSupportedValueContextTypes IN VALUE_CONTEXT_TYPE_ARRAY) is
    
    locPlanningSheetVolumeValueId int;
    locPlanningSheetCCContextId int;
    locCount int;
    locMappedCustomerCategoryId int;
    locMappedValueContextId int;
    locValueContextTypeSupported int;
    
  begin
    select count(*)
    into locCount
    from DPL_PS_VOLUME_VALUE
    where PLANNING_SHEET_ID = aTargetPlanningSheetId;
    
    if (locCount is null) then
      raise_application_error(-20001, 'Planning sheet ' || aTargetPlanningSheetId || ' does not exists!'); 
    end if;
  
    if (locCount > 0) then
      if (aDeleteVolumeValues <> 1) then
        raise_application_error(-20001, 'There already exist volume values for the planning sheet ' || aTargetPlanningSheetId || '!'); 
      end if;

      delete from DPL_PS_VOLUME_VALUE_HISTORY psvvh
      where exists (select 1 from DPL_PS_VOLUME_VALUE psvv where psvv.PLANNING_SHEET_ID = aTargetPlanningSheetId and psvv.PS_VOLUME_VALUE_ID = psvvh.PS_VOLUME_VALUE_ID);
      
      delete from DPL_PS_VOLUME_VALUE
      where PLANNING_SHEET_ID = aTargetPlanningSheetId;
    end if;
  
  
    select count(*)
    into locCount
    from DPL_PS_CC_CONTEXT
    where PLANNING_SHEET_ID = aTargetPlanningSheetId;
    
    if (locCount > 0) then
      if (aDeleteVolumeValues <> 1) then
        raise_application_error(-20001, 'There already exists definition of planning levels for the planning sheet ' || aTargetPlanningSheetId || '!'); 
      end if;
      
      delete from DPL_PS_CC_CONTEXT
      where PLANNING_SHEET_ID = aTargetPlanningSheetId;
    end if;
  
  
    /* Copying of planning levels */
    
    select max(PS_CC_CONTEXT_ID) into locPlanningSheetCCContextId from DPL_PS_CC_CONTEXT where PS_CC_CONTEXT_ID between 1000000 and 2000000;
    if (locPlanningSheetCCContextId is null) then
      locPlanningSheetCCContextId := 1000000;
    end if;
  
    for locPlanningSheetCCContext in planningSheetCCContextCursor(aSourcePlanningSheetId) loop
      locPlanningSheetCCContextId := locPlanningSheetCCContextId + 1;
      
      locMappedCustomerCategoryId := resolveMappedCustomerCategory(locPlanningSheetCCContext.CUSTOMER_CATEGORY_ID, aCustomerCategoryMappingTable);
      
      insert into DPL_PS_CC_CONTEXT (
        PS_CC_CONTEXT_ID,
        PLANNING_SHEET_ID,
        CUSTOMER_CATEGORY_ID,
        ACTIVE,
        PLANNING_CUSTOMER_CATEGORY
      )
      values (
        locPlanningSheetCCContextId,
        aTargetPlanningSheetId,
        locMappedCustomerCategoryId,
        locPlanningSheetCCContext.ACTIVE,
        locPlanningSheetCCContext.PLANNING_CUSTOMER_CATEGORY
      );
    
    end loop;
  
  
    /* Copying of volume values */
  
    select max(PS_VOLUME_VALUE_ID) into locPlanningSheetVolumeValueId from DPL_PS_VOLUME_VALUE where PS_VOLUME_VALUE_ID between 1000000 and 2000000;
    if (locPlanningSheetVolumeValueId is null) then
      locPlanningSheetVolumeValueId := 1000000;
    end if;
    
    for locPlanningSheetVolumeValue in planningSheetVolumeValueCursor(aSourcePlanningSheetId) loop
      locPlanningSheetVolumeValueId := locPlanningSheetVolumeValueId + 1;

      locValueContextTypeSupported := isValueContextTypeSupported(locPlanningSheetVolumeValue.VALUE_CONTEXT_TYPE, aSupportedValueContextTypes);

      if (locValueContextTypeSupported = 1) then
        locMappedValueContextId := resolveMappedValueContext(locPlanningSheetVolumeValue.VALUE_CONTEXT_ID, aCustomerCategoryMappingTable);
        if (locMappedValueContextId is not null) then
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
            aTargetPlanningSheetId,
            locMappedValueContextId,
            locPlanningSheetVolumeValue.MONTH,
            locPlanningSheetVolumeValue.YEAR,
            locPlanningSheetVolumeValue.VALUE,
            locPlanningSheetVolumeValue.SERIAL_MODEL_PORTION,
            locPlanningSheetVolumeValue.SPECIAL_MODEL_PORTION
          );
        else 
          if (locPlanningSheetVolumeValue.VALUE is not null) then
            raise_application_error(-20001, 'Mapped customer category contains the volume values!'); 
          end if;
        end if;  
      end if;
    
    end loop;
  
  end;

begin
   --ID_ARRAY_LIST_TYPE(ID_ARRAY(58, 3), ID_ARRAY(5, 51))

-- Budget AK  copyVolumePlanningSheet(50083000, 50084000, 0, ID_ARRAY_LIST_TYPE(), VALUE_CONTEXT_TYPE_ARRAY());
-- Budget AE  copyVolumePlanningSheet(50083001, 50084001, 0, ID_ARRAY_LIST_TYPE(), VALUE_CONTEXT_TYPE_ARRAY());
-- Budget WS  copyVolumePlanningSheet(50083002, 50084002, 1, ID_ARRAY_LIST_TYPE(ID_ARRAY(58, 3)), VALUE_CONTEXT_TYPE_ARRAY());
  
-- FC AK copyVolumePlanningSheet(50083009, 50084003, 0, ID_ARRAY_LIST_TYPE(), VALUE_CONTEXT_TYPE_ARRAY());
-- FC AE copyVolumePlanningSheet(50083010, 50084004, 0, ID_ARRAY_LIST_TYPE(), VALUE_CONTEXT_TYPE_ARRAY());
-- FC WS copyVolumePlanningSheet(50083012, 50084005, 1, ID_ARRAY_LIST_TYPE(ID_ARRAY(58, 3)), VALUE_CONTEXT_TYPE_ARRAY());
-- FC VFW copyVolumePlanningSheet(50083011, 50084006, 0, ID_ARRAY_LIST_TYPE(), VALUE_CONTEXT_TYPE_ARRAY());
  
end;
/

commit;
