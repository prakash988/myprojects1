/*
  Generation of plannig year 2009 and FC 5+7 SEAT original data

  (c) 2009 Baader Computer, Roman Kunovsky
*/
declare
  type TEXT_ARRAY is table of nvarchar2(50);
  type VOLUME_FIGURE_LIST_TYPE is table of TEXT_ARRAY; 
  
  locVolumeFigureList VOLUME_FIGURE_LIST_TYPE;
  locAKVolumeFigureList VOLUME_FIGURE_LIST_TYPE;
  locAEVolumeFigureList VOLUME_FIGURE_LIST_TYPE;
  locWSVolumeFigureList VOLUME_FIGURE_LIST_TYPE;

  locPlanningSheetId int;
  locAKPlanningSheetId int;
  locAEPlanningSheetId int;
  locWSPlanningSheetId int;

  locPlanningLevelId int;
  locNewVolumeValueId int;
  locValue int;

 function findPlanningLevel(
    aCarModelCode IN nvarchar2,
    aCustomerCategoryCode IN nvarchar2) return int is
   locPlanningLevelId int;                
  begin
    select pl.PLANNING_LEVEL_ID into locPlanningLevelId
    from LPL_PLANNING_LEVEL pl
         join LCA_CAR_MODEL cm on (cm.CAR_MODEL_ID = pl.CAR_MODEL_ID)
         join LCU_CUSTOMER_CATEGORY cc on (cc.CUSTOMER_CATEGORY_ID = pl.CUSTOMER_CATEGORY_ID)
    where cm.CAR_MODEL_CODE = aCarModelCode and cc.CUSTOMER_CATEGORY_CODE = aCustomerCategoryCode;
    
    return locPlanningLevelId;
  end;

begin
  /* Insert new planning year 2009 */
  insert into DPL_PLANNING_YEAR (
    PLANNING_YEAR_ID,
    YEAR
  )
  values (
    1,
    2009
  );

  /* Insert new planning instrument - volume forecast for year 2009 */
  insert into DPL_PLANNING_INSTRUMENT (
    PLANNING_INSTRUMENT_ID,
    PLANNING_YEAR_ID,
    PLANNING_INSTRUMENT_TYPE
  )
  values (
    10,
    1,
    'VFC'
  );

  /* Insert new planning instrument - volume forecast 5+7 for year 2009 */
  insert into DPL_FORECAST_PI (
    FORECAST_PI_ID,
    PLANNING_INSTRUMENT_ID,
    FORECAST_PERIOD_TYPE
  )
  values (
    1005,
    10,
    'FC5'
  );


  /* New input for FC 5+7 / 2009 */
  insert into DPL_PI_INPUT (
    PI_INPUT_ID,
    PLANNING_INSTRUMENT_ID,
    INPUT_NAME,
    IS_FINAL
  )
  values (
    100501,
    10,
    'Input 01',
    1
  );

  insert into DPL_FORECAST_PI_INPUT (
    PI_INPUT_ID,
    FORECAST_PI_ID
  )
  values (
    100501,
    1005
  );

  /* New version for the input for FC 5+7 / 2009 */
  insert into DPL_PI_VERSION (
    PI_VERSION_ID,
    PI_INPUT_ID,
    VERSION_NAME,
    IS_FINAL
  )
  values (
    100501,
    100501,
    'Variante 01',
    1
  );

  locAKPlanningSheetId := 1;
  locAEPlanningSheetId := 2;
  locWSPlanningSheetId := 3;

  insert into DPL_PLANNING_SHEET (
    PLANNING_SHEET_ID,
    PI_VERSION_ID,
    STATE,
    DATA_SOURCE_TYPE
  )
  values (
    locAKPlanningSheetId,
    100501,
    'I',
    'AK'
  );

  insert into DPL_PLANNING_SHEET (
    PLANNING_SHEET_ID,
    PI_VERSION_ID,
    STATE,
    DATA_SOURCE_TYPE
  )
  values (
    locAEPlanningSheetId,
    100501,
    'I',
    'AE'
  );

  insert into DPL_PLANNING_SHEET (
    PLANNING_SHEET_ID,
    PI_VERSION_ID,
    STATE,
    DATA_SOURCE_TYPE
  )
  values (
    locWSPlanningSheetId,
    100501,
    'I',
    'WS'
  );
  


 locAKVolumeFigureList := VOLUME_FIGURE_LIST_TYPE(
    TEXT_ARRAY('6L1', 'PRIVAT_1',235,267,1065,758,598,456,222,100,250,350,117,null),
    TEXT_ARRAY('6L1', 'CC2000',8,7,9,8,8,1,null,null,null,null,null,null),
    TEXT_ARRAY('6L1', 'DEMOCAR',241,290,37,102,90,200,168,null,null,null,null,null),
    TEXT_ARRAY('6L1', 'CC3000',null,null,null,null,0,null,null,null,null,null,null,null),
    TEXT_ARRAY('6L1', 'CC5000',1,1,1,1,2,null,null,null,null,null,null,null),
    TEXT_ARRAY('6L1', 'CC4100',5,2,0,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('6J1', 'PRIVAT_1',446,802,730,1709,1888,2133,1792,500,430,350,330,304),
    TEXT_ARRAY('6J1', 'CC2000',132,97,92,161,142,194,79,76,71,78,81,79),
    TEXT_ARRAY('6J1', 'DEMOCAR',39,51,37,55,47,80,93,120,100,100,100,106),
    TEXT_ARRAY('6J1', 'CC3000',null,null,null,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('6J1', 'CC5000',16,8,5,15,24,10,10,3,3,3,3,3),
    TEXT_ARRAY('6J1', 'CC4100',null,31,118,89,151,100,150,100,150,100,110,74),
    TEXT_ARRAY('6J5', 'PRIVAT_1',392,806,735,1177,1404,1056,1015,290,300,290,260,241),
    TEXT_ARRAY('6J5', 'CC2000',156,115,119,126,189,143,129,123,118,126,129,127),
    TEXT_ARRAY('6J5', 'DEMOCAR',43,79,54,164,249,106,87,15,15,15,15,15),
    TEXT_ARRAY('6J5', 'CC3000',10,101,270,75,252,102,120,70,25,102,47,16),
    TEXT_ARRAY('6J5', 'CC5000',42,16,22,17,19,8,8,8,9,8,8,7),
    TEXT_ARRAY('6J5', 'CC4100',91,25,4,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('6L2', 'PRIVAT_1',null,null,null,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('6L2', 'CC2000',null,null,null,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('6L2', 'DEMOCAR',null,null,null,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('6L2', 'CC3000',null,null,null,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('6L2', 'CC5000',null,null,null,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('6L2', 'CC4100',null,null,null,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('1P1', 'PRIVAT_1',135,434,568,381,446,335,430,330,310,322,330,342),
    TEXT_ARRAY('1P1', 'CC2000',47,58,59,66,47,85,93,89,81,94,102,104),
    TEXT_ARRAY('1P1', 'DEMOCAR',150,244,105,260,47,20,20,320,250,255,270,276),
    TEXT_ARRAY('1P1', 'CC3000',2,45,89,3,330,49,141,56,50,101,61,3),
    TEXT_ARRAY('1P1', 'CC5000',19,18,35,13,12,38,20,25,30,28,20,20),
    TEXT_ARRAY('1P1', 'CC4100',null,null,null,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('5P1', 'PRIVAT_1',70,114,201,111,187,185,222,80,95,82,70,62),
    TEXT_ARRAY('5P1', 'CC2000',23,29,41,23,40,45,28,20,20,25,26,25),
    TEXT_ARRAY('5P1', 'DEMOCAR',28,21,28,75,16,8,12,7,66,37,36,89),
    TEXT_ARRAY('5P1', 'CC3000',null,null,0,0,92,8,0,0,0,0,0,0),
    TEXT_ARRAY('5P1', 'CC5000',0,6,5,3,4,5,4,2,2,3,3,3),
    TEXT_ARRAY('5P1', 'CC4100',null,null,null,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('5P2', 'PRIVAT_1',0,0,0,0,1,null,null,0,1,0,0,1),
    TEXT_ARRAY('5P2', 'CC2000',null,null,null,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('5P2', 'DEMOCAR',1,null,null,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('5P2', 'CC3000',null,null,null,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('5P2', 'CC5000',null,null,null,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('5P2', 'CC4100',null,null,null,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('5P5', 'PRIVAT_1',63,127,175,136,200,235,196,160,160,175,166,151),
    TEXT_ARRAY('5P5', 'CC2000',19,35,59,37,45,68,62,54,50,61,65,57),
    TEXT_ARRAY('5P5', 'DEMOCAR',14,32,33,100,19,18,20,85,85,80,75,89),
    TEXT_ARRAY('5P5', 'CC3000',3,0,56,2,153,22,29,3,28,28,29,1),
    TEXT_ARRAY('5P5', 'CC5000',3,2,12,10,9,4,3,2,2,2,1,0),
    TEXT_ARRAY('5P5', 'CC4100',null,null,null,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('5P8', 'PRIVAT_1',5,7,11,8,2,3,3,4,5,5,5,5),
    TEXT_ARRAY('5P8', 'CC2000',3,1,7,4,2,0,1,2,1,4,4,1),
    TEXT_ARRAY('5P8', 'DEMOCAR',null,4,7,4,1,null,null,null,null,null,null,null),
    TEXT_ARRAY('5P8', 'CC3000',1,null,null,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('5P8', 'CC5000',1,1,2,0,0,0,1,1,1,1,1,1),
    TEXT_ARRAY('5P8', 'CC4100',null,null,null,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('3R2', 'PRIVAT_1',null,null,1,17,55,88,94,35,35,30,30,30),
    TEXT_ARRAY('3R2', 'CC2000',null,null,2,21,36,21,45,50,54,62,66,63),
    TEXT_ARRAY('3R2', 'DEMOCAR',null,null,130,129,49,15,10,5,5,5,1,1),
    TEXT_ARRAY('3R2', 'CC3000',null,null,0,65,179,63,74,27,2,4,6,0),
    TEXT_ARRAY('3R2', 'CC5000',null,1,43,23,14,14,11,9,9,9,8,9),
    TEXT_ARRAY('3R2', 'CC4100',null,null,null,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('3R5', 'PRIVAT_1',null,null,null,null,null,null,null,null,null,30,60,30),
    TEXT_ARRAY('3R5', 'CC2000',null,null,null,null,null,null,null,null,null,116,217,267),
    TEXT_ARRAY('3R5', 'DEMOCAR',null,null,null,null,null,null,null,null,330,100,0,0),
    TEXT_ARRAY('3R5', 'CC3000',null,null,null,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('3R5', 'CC5000',null,null,null,null,null,null,null,null,70,54,23,3),
    TEXT_ARRAY('3R5', 'CC4100',null,null,null,null,null,null,null,null,null,null,null,null),
    TEXT_ARRAY('7V9', 'PRIVAT_1',12,42,48,42,18,35,40,38,39,39,36,38),
    TEXT_ARRAY('7V9', 'CC2000',29,47,64,47,24,51,45,45,43,48,53,49),
    TEXT_ARRAY('7V9', 'DEMOCAR',27,29,21,3,4,4,18,24,24,24,25,25),
    TEXT_ARRAY('7V9', 'CC3000',1,0,0,0,0,2,1,2,1,2,3,3),
    TEXT_ARRAY('7V9', 'CC5000',4,4,7,7,4,11,11,9,8,9,9,8),
    TEXT_ARRAY('7V9', 'CC4100',8,6,8,8,13,19,21,24,23,24,23,23)
 );


  select max(PS_VOLUME_VALUE_ID) into locNewVolumeValueId from DPL_PS_VOLUME_VALUE;
  if (locNewVolumeValueId is null) then
    locNewVolumeValueId := 0;
  end if;

  for k in 1..1 loop
    if (k = 1) then
      locVolumeFigureList := locAKVolumeFigureList;
      locPlanningSheetId := locAKPlanningSheetId;
    elsif (k = 2) then
      locVolumeFigureList := locAKVolumeFigureList;
      locPlanningSheetId := locAKPlanningSheetId;
    end if;
  
    for i in locVolumeFigureList.first..locVolumeFigureList.last loop
        locPlanningLevelId := findPlanningLevel(locVolumeFigureList(i)(1), locVolumeFigureList(i)(2));
      
        for j in 3..14 loop
          locValue := locVolumeFigureList(i)(j);
          if (locValue is not null) then
            locNewVolumeValueId := locNewVolumeValueId + 1;
          
            insert into DPL_PS_VOLUME_VALUE (
              PS_VOLUME_VALUE_ID,
              PLANNING_SHEET_ID,
              PLANNING_LEVEL_ID,
              MONTH,
              VALUE
            )
            values (
              locNewVolumeValueId,
              locPlanningSheetId,
              locPlanningLevelId,
              trim(to_char(j-2, '09')),
              locValue
            );
          end if;
        end loop;
    
    end loop;
 end loop;

  commit;
end;