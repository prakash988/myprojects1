/* 
  Inserts new customer category "Unbekant"
*/

declare
  locPlanningLevelId int;
  locCarModelId int;
  locCustomerCategoryId int;
  locNewPlanningLevelId int;

  cursor carModelCursor is
    select * from LCA_CAR_MODEL;

 function findPlanningLevel(
    aCarModelId IN int,
    aCustomerCategoryId IN int) return int is
   locPlanningLevelId int;                
  begin
    if (aCustomerCategoryId is null) then
      select pl.PLANNING_LEVEL_ID into locPlanningLevelId
      from LPL_PLANNING_LEVEL pl
      where pl.CAR_MODEL_ID = aCarModelId and pl.CUSTOMER_CATEGORY_ID is null;
    else
      select pl.PLANNING_LEVEL_ID into locPlanningLevelId
      from LPL_PLANNING_LEVEL pl
      where pl.CAR_MODEL_ID = aCarModelId and pl.CUSTOMER_CATEGORY_ID = aCustomerCategoryId;
    end if;
    
    return locPlanningLevelId;
    
    exception
      when NO_DATA_FOUND then return null;
  end;

begin
  locCustomerCategoryId := 50;

  insert into LCU_CUSTOMER_CATEGORY (
    CUSTOMER_CATEGORY_ID,
    PARENT_CUSTOMER_CATEGORY_ID,
    CUSTOMER_CATEGORY_NAME,
    CUSTOMER_CATEGORY_CODE,
    ACTIVE,
    SORT_ORDER
  )
  values (
    locCustomerCategoryId,
    null,
    'Unbekant',
    'CC_UNKNOWN',
    0,
    50000
  );

  select max(PLANNING_LEVEL_ID) into locNewPlanningLevelId from LPL_PLANNING_LEVEL;
  if (locNewPlanningLevelId is null) then
    locNewPlanningLevelId := 0;
  end if;

  for locCarModel in carModelCursor loop
    locCarModelId := locCarModel.CAR_MODEL_ID;
    
    locPlanningLevelId := findPlanningLevel(locCarModelId, locCustomerCategoryId);
    if (locPlanningLevelId is null) then
      locNewPlanningLevelId := locNewPlanningLevelId + 1;
    
      insert into LPL_PLANNING_LEVEL (
        PLANNING_LEVEL_ID,
        CAR_MODEL_ID,
        CUSTOMER_CATEGORY_ID
      )
      values (
        locNewPlanningLevelId,
        locCarModelId,
        locCustomerCategoryId
      );
      
    end if;
  end loop;

  commit;
end;
