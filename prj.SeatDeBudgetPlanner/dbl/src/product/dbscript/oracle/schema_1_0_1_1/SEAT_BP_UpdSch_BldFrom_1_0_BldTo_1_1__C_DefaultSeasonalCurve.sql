/*
  Inserts a default seasonal curve

  (c) 2009 Baader Computer, Roman Kunovsky
*/
declare
  type TEXT_ARRAY is table of nvarchar2(50);
  type SEASONAL_CURVE_LIST_TYPE is table of TEXT_ARRAY; 
  
  locSeasonalCurveList SEASONAL_CURVE_LIST_TYPE;
  
begin
  delete from LPL_SEASONAL_CURVE_ITEM;
  delete from LPL_SEASONAL_CURVE;
  
  locSeasonalCurveList := SEASONAL_CURVE_LIST_TYPE (
    TEXT_ARRAY(6.47, 6.58, 10.08, 9.07,	9.09, 9.68, 8.14, 7.16, 8.49, 8.63, 8.60, 8.03, 'Saisonverlauf Gesamtmarkt'),
    TEXT_ARRAY(6.51, 6.74, 10.57, 9.07,	8.87, 9.88, 7.97, 7.52,	8.28, 8.30, 8.23, 8.05, 'Saisonverlauf Importeursmarkt'),
    TEXT_ARRAY(6.18, 7.21,  9.63, 9.43,	9.39, 9.02, 8.31, 8.37,	7.59, 8.79, 7.83, 8.24, 'Saisonverlauf SEAT')
  );
  
  for i in locSeasonalCurveList.first..locSeasonalCurveList.last loop
  
    insert into LPL_SEASONAL_CURVE (
      SEASONAL_CURVE_ID,
      SEASONAL_CURVE_NAME,
      ACTIVE
    )
    values (
      i,
      locSeasonalCurveList(i)(13),
      1
    );

    for j in 1..12 loop
      insert into LPL_SEASONAL_CURVE_ITEM (
        SEASONAL_CURVE_ITEM_ID,
        SEASONAL_CURVE_ID,
        MONTH,
        VALUE
      )
      values (
        100*i + j,
        i,
        trim(to_char(j, '09')),
        locSeasonalCurveList(i)(j)
      );
    
    end loop;
  end loop;

  commit;
end;
/

