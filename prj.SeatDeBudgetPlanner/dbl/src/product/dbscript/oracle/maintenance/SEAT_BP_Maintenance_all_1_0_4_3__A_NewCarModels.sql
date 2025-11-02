/*
  Inserts new car models

  (c) 2009 Baader Computer, Roman Kunovsky
*/

declare
  type TEXT_ARRAY is table of varchar2(250);
  type CAR_MODEL_LIST_TYPE is table of TEXT_ARRAY; 
  
  locCarModelList CAR_MODEL_LIST_TYPE;

 function carModelExists(
    aCarModelId IN int) return int is
   locCarModelId int;                
  begin
    select cm.CAR_MODEL_ID into locCarModelId
    from LCA_CAR_MODEL cm
    where cm.CAR_MODEL_ID = aCarModelId;
    
    return 1;
    
    exception
      when NO_DATA_FOUND then return 0;
  end;

 procedure insertCarModel(
                aCarModelId IN int,
                aCarModelName IN nvarchar2,
                aCarModelCode IN nvarchar2,
                aSortOrder IN int) is
  begin
    if (carModelExists(aCarModelId) > 0) then
      update LCA_CAR_MODEL
      set CAR_MODEL_NAME = aCarModelName, CAR_MODEL_CODE = aCarModelCode, SORT_ORDER = aSortOrder
      where CAR_MODEL_ID = aCarModelId;
    else
      insert into LCA_CAR_MODEL (
          CAR_MODEL_ID,
          CAR_MODEL_NAME,
          CAR_MODEL_CODE,
          ACTIVE,
          SORT_ORDER
        )
        values (
          aCarModelId,
          aCarModelName,
          aCarModelCode,
          0,
          aSortOrder
        );
    end if;  
  end;

begin
-- details (car model name, car model code)
  locCarModelList := CAR_MODEL_LIST_TYPE(
    TEXT_ARRAY('7', 'Toledo', '5P2', '91'),
    TEXT_ARRAY('15', 'SE120 3-Türer', 'X15', '5'),
    TEXT_ARRAY('16', 'SE120 5-Türer', 'X16', '6'),
    TEXT_ARRAY('17', 'Ibiza SE260 5D', 'X17', '36'),
    TEXT_ARRAY('18', 'Cordoba NF SE251', 'X18', '41'),
    TEXT_ARRAY('19', 'Leon NF SE374 3D', 'X19', '51'),
    TEXT_ARRAY('20', 'Leon NF SE370 5D', 'X20', '52'),
    TEXT_ARRAY('21', 'Leon NF ST SE373', 'X21', '53'),
    TEXT_ARRAY('22', 'SE316', 'X22', '95'),
    TEXT_ARRAY('23', 'Exeo NF SE421', 'X23', '111'),
    TEXT_ARRAY('24', 'Exeo NF SE422', 'X24', '112')
  );

  for i in locCarModelList.first..locCarModelList.last loop
    insertCarModel(
        to_number(locCarModelList(i)(1), 99), 
        locCarModelList(i)(2),
        locCarModelList(i)(3),
        to_number(locCarModelList(i)(4), 99999));
  end loop;

--  rollback;
  commit;
end;
/