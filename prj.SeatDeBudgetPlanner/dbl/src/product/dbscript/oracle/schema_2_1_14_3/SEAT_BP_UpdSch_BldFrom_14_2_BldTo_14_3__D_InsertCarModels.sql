/*
  Alter objects

  (c) 2022 Baader Computer, Vojtech Foret
*/
declare
    procedure insertCarModel(
        carModelId IN int,
        code IN varchar,
        name IN varchar,
        sortOrder IN varchar) is
        carCount int;
    begin
        select count(*) into carCount from LCA_CAR_MODEL where CAR_MODEL_ID = carModelId or (CAR_MODEL_CODE = code and CAR_BRAND = 'C');
        if (carCount > 0) then
            return;
        end if;

        insert into LCA_CAR_MODEL(CAR_MODEL_ID,
                                  CAR_MODEL_CODE,
                                  ACTIVE,
                                  SORT_ORDER,
                                  CAR_BRAND,
                                  CAR_MODEL_NAME)
        values (carModelId,
                code,
                1,
                sortOrder,
                'C',
                name);
        return;

    end;

begin
    insertCarModel(71, 'KU1', 'CUPRA Leon NF (KU1)', 71);
    insertCarModel(72, 'KU8', 'CUPRA Leon ST NF (KU8)', 72);
    insertCarModel(73, 'KBP', 'CUPRA ATECA PA (KBP)', 73);

    commit;
end;



