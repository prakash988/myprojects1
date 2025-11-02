/*
  Inserts new car models

  (c) 2009 Baader Computer, Roman Kunovsky
*/

declare
  type TEXT_ARRAY is table of varchar2(250);
  type CAR_MODEL_LIST_TYPE is table of TEXT_ARRAY; 
  
  locCarModelList CAR_MODEL_LIST_TYPE;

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
        0,
        aSortOrder
      );
  end;

begin
-- details (car model name, car model code)
  locCarModelList := CAR_MODEL_LIST_TYPE(
    TEXT_ARRAY('13', 'Ibiza ST SE253', '6JX', '3500'),
    TEXT_ARRAY('14', 'Alhambra SE428', '7VX', '12500')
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