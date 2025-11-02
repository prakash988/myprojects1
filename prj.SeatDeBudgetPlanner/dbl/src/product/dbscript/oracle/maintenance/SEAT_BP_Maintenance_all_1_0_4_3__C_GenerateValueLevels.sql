/*
  Generation of value levels for customer categories

  (c) 2010 Baader Computer, Roman Kunovsky
*/
declare
  locValueLevelId int;
  locCarModelId int;
  locCustomerCategoryId int;
  locNewValueLevelId int;

  cursor customerCategoryCursor is
    select * from LCU_CUSTOMER_CATEGORY;

  cursor carModelCursor is
    select * from LCA_CAR_MODEL;

 function findValueLevel(
    aCarModelId IN int,
    aCustomerCategoryId IN int) return int is
   locValueLevelId int;                
  begin
    if (aCustomerCategoryId is null) then
      select pl.VALUE_LEVEL_ID into locValueLevelId
      from LPL_VALUE_LEVEL pl
      where pl.CAR_MODEL_ID = aCarModelId and pl.CUSTOMER_CATEGORY_ID is null;
    elsif (aCarModelId is null) then
      select pl.VALUE_LEVEL_ID into locValueLevelId
      from LPL_VALUE_LEVEL pl
      where pl.CAR_MODEL_ID is null and pl.CUSTOMER_CATEGORY_ID = aCustomerCategoryId;
    else
      select pl.VALUE_LEVEL_ID into locValueLevelId
      from LPL_VALUE_LEVEL pl
      where pl.CAR_MODEL_ID = aCarModelId and pl.CUSTOMER_CATEGORY_ID = aCustomerCategoryId;
    end if;
    
    return locValueLevelId;
    
    exception
      when NO_DATA_FOUND then return null;
  end;

begin
  select max(VALUE_LEVEL_ID) into locNewValueLevelId from LPL_VALUE_LEVEL where VALUE_LEVEL_ID < 9999;
  if (locNewValueLevelId is null) then
    locNewValueLevelId := 0;
  end if;

  locCustomerCategoryId := null;
  for locCarModel in carModelCursor loop
    locCarModelId := locCarModel.CAR_MODEL_ID;
    
    locValueLevelId := findValueLevel(locCarModelId, locCustomerCategoryId);
    if (locValueLevelId is null) then
      locNewValueLevelId := locNewValueLevelId + 1;
    
      insert into LPL_VALUE_LEVEL (
        VALUE_LEVEL_ID,
        CAR_MODEL_ID,
        CUSTOMER_CATEGORY_ID
      )
      values (
        locNewValueLevelId,
        locCarModelId,
        locCustomerCategoryId
      );
      
    end if;
  end loop;

  for locCarModel in carModelCursor loop
    locCarModelId := locCarModel.CAR_MODEL_ID;
    for locCustomerCategory in customerCategoryCursor loop
      locCustomerCategoryId := locCustomerCategory.CUSTOMER_CATEGORY_ID;
      
      locValueLevelId := findValueLevel(locCarModelId, locCustomerCategoryId);
      if (locValueLevelId is null) then
        locNewValueLevelId := locNewValueLevelId + 1;
      
        insert into LPL_VALUE_LEVEL (
          VALUE_LEVEL_ID,
          CAR_MODEL_ID,
          CUSTOMER_CATEGORY_ID
        )
        values (
          locNewValueLevelId,
          locCarModelId,
          locCustomerCategoryId
        );
        
      end if;
    
    end loop;
  end loop;

  locCarModelId := null;
  locCustomerCategoryId := null;
  for locCustomerCategory in customerCategoryCursor loop
    locCustomerCategoryId := locCustomerCategory.CUSTOMER_CATEGORY_ID;
    
    locValueLevelId := findValueLevel(locCarModelId, locCustomerCategoryId);
    if (locValueLevelId is null) then
      locNewValueLevelId := locNewValueLevelId + 1;
    
      insert into LPL_VALUE_LEVEL (
        VALUE_LEVEL_ID,
        CAR_MODEL_ID,
        CUSTOMER_CATEGORY_ID
      )
      values (
        locNewValueLevelId,
        locCarModelId,
        locCustomerCategoryId
      );
      
    end if;
  end loop;

--  rollback;
  commit;
end;