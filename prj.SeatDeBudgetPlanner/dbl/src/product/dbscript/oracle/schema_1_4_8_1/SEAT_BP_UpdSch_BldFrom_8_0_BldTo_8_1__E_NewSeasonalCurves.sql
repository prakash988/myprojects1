/*
  Inserts new seasonal curves

  (c) 2011 Baader Computer, Roman Kunovsky
*/
declare
  type TEXT_ARRAY is table of nvarchar2(50);
  type SEASONAL_CURVE_LIST_TYPE is table of TEXT_ARRAY; 
  
  locSeasonalCurveList SEASONAL_CURVE_LIST_TYPE;
  locLastSeasonalCurveId int; 
  
begin
  select max(SEASONAL_CURVE_ID)
  into locLastSeasonalCurveId
  from LPL_SEASONAL_CURVE;

  
  locSeasonalCurveList := SEASONAL_CURVE_LIST_TYPE (
    TEXT_ARRAY(7.11, 7.01, 9.14, 8.55, 8.63, 9.24, 8.84, 6.74, 7.91, 9.00, 9.14, 8.69, 'Saisonverlauf Gesamtmarkt 2001-2010'),
    TEXT_ARRAY(6.30, 6.51, 10.11, 9.54, 9.55, 9.88, 9.13, 7.32, 8.02, 8.56, 8.02, 7.06, 'Saisonverlauf Privatmarkt'),
    TEXT_ARRAY(6.74, 6.77, 10.11, 9.03, 9.13, 9.56, 8.30, 7.21, 8.44, 8.59, 8.45, 7.67, 'Saisonverlauf Gewerblicher Markt')
  );
  
  for i in locSeasonalCurveList.first..locSeasonalCurveList.last loop
  
    insert into LPL_SEASONAL_CURVE (
      SEASONAL_CURVE_ID,
      SEASONAL_CURVE_NAME,
      ACTIVE
    )
    values (
      locLastSeasonalCurveId + i,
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
        100*(locLastSeasonalCurveId + i) + j,
        locLastSeasonalCurveId + i,
        trim(to_char(j, '09')),
        locSeasonalCurveList(i)(j)
      );
    
    end loop;
  end loop;

  commit;
end;
/

