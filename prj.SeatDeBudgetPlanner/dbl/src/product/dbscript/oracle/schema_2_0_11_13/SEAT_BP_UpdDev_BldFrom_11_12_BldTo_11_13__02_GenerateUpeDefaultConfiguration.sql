/*
  Generation of UPEs

  (c) 2015 Baader Computer, Roman Kunovsky
*/

declare
  type TEXT_ARRAY is table of nvarchar2(50);
  type UPE_FIGURE_LIST_TYPE is table of TEXT_ARRAY; 

  locUpeFigureList UPE_FIGURE_LIST_TYPE;
  locCarModeCodes TEXT_ARRAY;
  

  function findCarModelId(aCarModelCode IN varchar2) return int is
    locCarModelId int;      
    
  begin
    select cm.CAR_MODEL_ID 
    into locCarModelId
    from LCA_CAR_MODEL cm
    where (cm.CAR_MODEL_CODE = aCarModelCode and cm.CAR_BRAND = 'S');
    
    return locCarModelId;
  end;

  procedure createUpe(aUpeId IN int, aYear IN int, aUpeCustomerCategoryContextId IN int, aPlanningInstrumentType IN varchar2, aUpeFigureList IN UPE_FIGURE_LIST_TYPE) is
    
    locNewUpeItemId int;
    locCarModelId int;
    locValue number(20,2);
    locUpeFiguresSize int;
    locCount int;
    
  begin
    ---> REMOVING POSSIBLE EXISTING DATA BEFORE INSERTING NEW UPE CONFIGUEATION
    
    delete from LPL_UPE_ITEM_HISTORY
    where exists (select 1 from LPL_UPE_ITEM where LPL_UPE_ITEM.UPE_ITEM_ID = LPL_UPE_ITEM_HISTORY.UPE_ITEM_ID and LPL_UPE_ITEM.UPE_ID = aUpeId);
    
    delete from LPL_UPE_ITEM
    where UPE_ID = aUpeId;
    
    delete from LPL_UPE
    where UPE_ID = aUpeId;
    
    ---> INSERTING THE NEW UPE DATA
    insert into LPL_UPE (
      UPE_ID, 
      YEAR,
      UPE_CC_CONTEXT_ID,
      PLANNING_INSTRUMENT_TYPE) 
    values (
      aUpeId, 
      aYear, 
      aUpeCustomerCategoryContextId, 
      aPlanningInstrumentType
    );
    
      
    select max(UPE_ITEM_ID) into locNewUpeItemId from LPL_UPE_ITEM where UPE_ITEM_ID < 1000000;
    if (locNewUpeItemId is null) then
      locNewUpeItemId := 0;
    end if;

    if (aPlanningInstrumentType = 'TRIPR') then
      locUpeFiguresSize := 6;
    else
      locUpeFiguresSize := 13;
    end if;
    
    /* Insert of volume figures */
    for i in aUpeFigureList.first..aUpeFigureList.last loop
        locCarModelId := findCarModelId(aUpeFigureList(i)(1));
        for j in 2..locUpeFiguresSize loop
          locValue := aUpeFigureList(i)(j);
          if (locValue is not null) then
            locNewUpeItemId := locNewUpeItemId + 1;
            if (aPlanningInstrumentType = 'TRIPR') then
              insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, YEAR, UPE)
              values (locNewUpeItemId, aUpeId, locCarModelId, aYear + j - 2, locValue);
            elsif (aPlanningInstrumentType = 'TRIB') then
              insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE)
              values (locNewUpeItemId, aUpeId, locCarModelId, trim(to_char(j-1, '09')), locValue);
            elsif (aPlanningInstrumentType = 'TRIFC') then
              insert into LPL_UPE_ITEM (UPE_ITEM_ID, UPE_ID, CAR_MODEL_ID, MONTH, UPE)
              values (locNewUpeItemId, aUpeId, locCarModelId, trim(to_char(j-1, '09')), locValue);
            end if;
          end if;
        end loop;
    end loop;
        
  end;

  function generateUpeFigures(aCarModelCodes IN TEXT_ARRAY, aSize IN int, aSeed IN int) return UPE_FIGURE_LIST_TYPE is
    locUpeFigures UPE_FIGURE_LIST_TYPE;
    locUpeArray TEXT_ARRAY;
  begin
    locUpeFigures := UPE_FIGURE_LIST_TYPE();
    locUpeFigures.extend(aCarModelCodes.count);
  
    for i in aCarModelCodes.first..aCarModelCodes.last loop
        locUpeArray := TEXT_ARRAY();
        locUpeArray.extend(1+aSize);
        locUpeArray(1) := aCarModelCodes(i);
        for k in 2..(aSize+1) loop
          locUpeArray(k) := ((10000+i)+(i mod 3)*5000) + aSeed + ((k-3)*(k mod 2));
        end loop;
      
        locUpeFigures(i) := locUpeArray;
    end loop;
  
    return locUpeFigures;
  end;


begin
  /* Basic data */
  locCarModeCodes := TEXT_ARRAY('KF1', '6J1', '6J5', '6J8', '5F1', '1P1', '5P1', '5P5', '5P8', '3R2', '3R5', '710');

  locUpeFigureList := generateUpeFigures(locCarModeCodes, 5, 300);
  createUpe(202116, 2021, 13012, 'TRIPR', locUpeFigureList);
  createUpe(202016, 2020, 13012, 'TRIPR', locUpeFigureList);
  createUpe(201916, 2019, 13012, 'TRIPR', locUpeFigureList);

  locUpeFigureList := generateUpeFigures(locCarModeCodes, 12, 400);
  createUpe(202126, 2021, 13012, 'TRIB', locUpeFigureList);
  createUpe(202026, 2020, 13012, 'TRIB', locUpeFigureList);
  createUpe(201926, 2019, 13012, 'TRIB', locUpeFigureList);

  locUpeFigureList := generateUpeFigures(locCarModeCodes, 12, 500);
  createUpe(202136, 2021, 13012, 'TRIFC', locUpeFigureList);
  createUpe(202036, 2020, 13012, 'TRIFC', locUpeFigureList);
  createUpe(201936, 2019, 13012, 'TRIFC', locUpeFigureList);

  commit;
    
end;
/
