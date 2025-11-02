/*
  Inserts a car models

  (c) 2009 Baader Computer, Roman Kunovsky
*/

declare
  type TEXT_ARRAY is table of varchar2(250);
  type CAR_MODEL_LIST_TYPE is table of TEXT_ARRAY; 
  
  locCarModelList CAR_MODEL_LIST_TYPE;

  locCarModelId int;
  locCarModelSortOrder int;


 procedure insertCarModel(
                aCarModelId IN int,
                aCarModelName IN nvarchar2,
                aCarModelCode IN nvarchar2,
                aSortOrder IN int) is
  begin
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
        1,
        aSortOrder
      );
  end;

begin
  delete from LCA_CAR_MODEL;

-- details (car model name, car model code)
  locCarModelList := CAR_MODEL_LIST_TYPE(
    TEXT_ARRAY('Ibiza SE240','6L1'),
    TEXT_ARRAY('Ibiza SC SE254 3D','6J1'),
    TEXT_ARRAY('Ibiza SE250 5D','6J5'),
    TEXT_ARRAY('Cordoba','6L2'),
    TEXT_ARRAY('Leon 1P1','1P1'),
    TEXT_ARRAY('Altea','5P1'),
    TEXT_ARRAY('Toledo','5P2'),
    TEXT_ARRAY('Altea XL','5P5'),
    TEXT_ARRAY('Altea Freetrack','5P8'),
    TEXT_ARRAY('Exeo','3R2'),
    TEXT_ARRAY('Exeo ST','3R5'),
    TEXT_ARRAY('Alhambra','7V9')
  );

  locCarModelId := 1;
  locCarModelSortOrder := 1000;

  for i in locCarModelList.first..locCarModelList.last loop
    insertCarModel(
        locCarModelId,
        locCarModelList(i)(1),
        locCarModelList(i)(2),
        locCarModelSortOrder);
  
     locCarModelId := locCarModelId + 1;
     locCarModelSortOrder := locCarModelSortOrder + 1000;
  end loop;

  commit;
end;
/