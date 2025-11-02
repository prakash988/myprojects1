/*
  Regeneration of the Budget from plannig year 2010 - SEAT original data

  (c) 2010 Baader Computer, Roman Kunovsky
*/
declare
  type TEXT_ARRAY is table of nvarchar2(50);
  type VOLUME_FIGURE_LIST_TYPE is table of TEXT_ARRAY; 
  
  locVolumeFigureList VOLUME_FIGURE_LIST_TYPE;
  locAKVolumeFigureList VOLUME_FIGURE_LIST_TYPE;
  locAEVolumeFigureList VOLUME_FIGURE_LIST_TYPE;
  locWSVolumeFigureList VOLUME_FIGURE_LIST_TYPE;

--  locPlanningInstrumentVersionId int;

  locPlanningSheetId int;
  locAKPlanningSheetId int;
  locAEPlanningSheetId int;
  locWSPlanningSheetId int;

  locValueContextId int;
  locNewVolumeValueId int;
  locValue int;

 function findValueContext(
    aCarModelCode IN nvarchar2,
    aCustomerCategoryCode IN nvarchar2) return int is
   locValueContextId int;                
  begin
    select vc.VALUE_CONTEXT_ID into locValueContextId
    from LPL_VALUE_CONTEXT vc
         join LPL_VALUE_LEVEL vl on (vl.VALUE_LEVEL_ID = vc.VALUE_LEVEL_ID and vc.VALUE_CONTEXT_TYPE = 'P')
         join LCA_CAR_MODEL cm on (cm.CAR_MODEL_ID = vl.CAR_MODEL_ID)
         left outer join LCU_CUSTOMER_CATEGORY cc on (cc.CUSTOMER_CATEGORY_ID = vl.CUSTOMER_CATEGORY_ID)
    where cm.CAR_MODEL_CODE = aCarModelCode and ((cc.CUSTOMER_CATEGORY_CODE = aCustomerCategoryCode) or ((aCustomerCategoryCode = 'null') and (vl.CUSTOMER_CATEGORY_ID is null)));
    
    return locValueContextId;
  end;

begin
--  locPlanningInstrumentVersionId := 220011;
  locAKPlanningSheetId := 50019003;
/*  locAEPlanningSheetId := ?;
  locWSPlanningSheetId := ?;*/

/* Delete already inserted data */
  
/* delete from DPL_PLANNING_SHEET_RELATION
  where COMPARED_PLANNING_SHEET_ID in (select ps.PLANNING_SHEET_ID from DPL_PLANNING_SHEET ps where ps.PI_VERSION_ID = locPlanningInstrumentVersionId);
*/  
--  delete from DPL_PS_VOLUME_VALUE where PLANNING_SHEET_ID in (select ps.PLANNING_SHEET_ID from DPL_PLANNING_SHEET ps where ps.PI_VERSION_ID = locPlanningInstrumentVersionId);
--  delete from DPL_PLANNING_SHEET where PI_VERSION_ID = locPlanningInstrumentVersionId;


  delete from DPL_PS_VOLUME_VALUE where PLANNING_SHEET_ID = locAKPlanningSheetId;
--  delete from DPL_PLANNING_SHEET where PLANNING_SHEET_ID = locAKPlanningSheetId;

--  delete from DPL_PS_VOLUME_VALUE where PLANNING_SHEET_ID = locAEPlanningSheetId;
--  delete from DPL_PLANNING_SHEET where PLANNING_SHEET_ID = locAEPlanningSheetId;

--  delete from DPL_PS_VOLUME_VALUE where PLANNING_SHEET_ID = locWSPlanningSheetId;
--  delete from DPL_PLANNING_SHEET where PLANNING_SHEET_ID = locWSPlanningSheetId;

/*  insert into DPL_PLANNING_SHEET (
    PLANNING_SHEET_ID,
    PI_VERSION_ID,
    STATE,
    DATA_SOURCE_TYPE
  )
  values (
    locAKPlanningSheetId,
    locPlanningInstrumentVersionId,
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
    locPlanningInstrumentVersionId,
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
    locPlanningInstrumentVersionId,
    'I',
    'WS'
  );
*/

  locAKVolumeFigureList := VOLUME_FIGURE_LIST_TYPE(
    TEXT_ARRAY('6L1', 'null',60,16,16,7,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6L1', 'CC1000',51,15,13,7,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6L1', 'PRIVAT_1',32,14,11,7,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6L1', 'DEMOCAR',19,1,2,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6L1', 'HDL TZ',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6L1', 'CC2000',9,1,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6L1', 'CC3000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6L1', 'CC5000',0,0,3,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6L1', 'CC4000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6L1', 'CC4100',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6J1', 'null',670,1015,795,984,1044,949,931,929,866,987,904,927),
    TEXT_ARRAY('6J1', 'CC1000',532,830,588,774,852,770,780,787,735,821,758,789),
    TEXT_ARRAY('6J1', 'PRIVAT_1',418,767,497,685,764,695,712,718,674,748,684,713),
    TEXT_ARRAY('6J1', 'DEMOCAR',114,63,91,89,88,75,68,69,61,73,74,76),
    TEXT_ARRAY('6J1', 'HDL TZ',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6J1', 'CC2000',122,145,117,118,109,96,74,65,59,84,80,76),
    TEXT_ARRAY('6J1', 'CC3000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6J1', 'CC5000',13,12,10,8,8,8,7,7,7,7,6,5),
    TEXT_ARRAY('6J1', 'CC4000',3,28,80,84,75,75,70,70,65,75,60,57),
    TEXT_ARRAY('6J1', 'CC4100',3,28,80,84,75,75,70,70,65,75,60,57),
    TEXT_ARRAY('6J5', 'null',353,559,647,341,296,381,307,262,335,410,326,334),
    TEXT_ARRAY('6J5', 'CC1000',268,405,334,130,116,171,134,153,151,232,175,188),
    TEXT_ARRAY('6J5', 'PRIVAT_1',226,370,300,97,83,139,115,134,134,201,148,159),
    TEXT_ARRAY('6J5', 'DEMOCAR',42,35,34,33,33,32,19,19,17,31,27,29),
    TEXT_ARRAY('6J5', 'HDL TZ',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6J5', 'CC2000',75,130,125,156,141,124,102,86,83,102,107,104),
    TEXT_ARRAY('6J5', 'CC3000',0,0,173,55,39,86,71,23,101,76,44,42),
    TEXT_ARRAY('6J5', 'CC5000',10,24,15,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6J5', 'CC4000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6J5', 'CC4100',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6J8', 'null',0,0,0,0,0,453,649,551,648,697,647,605),
    TEXT_ARRAY('6J8', 'CC1000',0,0,0,0,0,350,540,345,385,405,385,365),
    TEXT_ARRAY('6J8', 'PRIVAT_1',0,0,0,0,0,0,515,320,360,380,360,340),
    TEXT_ARRAY('6J8', 'DEMOCAR',0,0,0,0,0,350,25,25,25,25,25,25),
    TEXT_ARRAY('6J8', 'HDL TZ',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6J8', 'CC2000',0,0,0,0,0,43,94,100,127,168,235,233),
    TEXT_ARRAY('6J8', 'CC3000',0,0,0,0,0,30,10,102,132,121,25,5),
    TEXT_ARRAY('6J8', 'CC5000',0,0,0,0,0,30,5,4,4,3,2,2),
    TEXT_ARRAY('6J8', 'CC4000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6J8', 'CC4100',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('1P1', 'null',772,568,1028,1096,916,1016,739,573,584,566,413,429),
    TEXT_ARRAY('1P1', 'CC1000',663,426,478,559,465,400,436,435,457,403,254,278),
    TEXT_ARRAY('1P1', 'PRIVAT_1',393,356,276,381,273,214,265,263,294,222,99,109),
    TEXT_ARRAY('1P1', 'DEMOCAR',270,70,67,46,40,40,35,35,30,27,20,20),
    TEXT_ARRAY('1P1', 'HDL TZ',0,0,135,132,152,146,136,137,133,154,135,149),
    TEXT_ARRAY('1P1', 'CC2000',75,72,96,180,169,153,132,112,103,135,133,125),
    TEXT_ARRAY('1P1', 'CC3000',1,50,428,332,257,439,146,1,1,2,2,1),
    TEXT_ARRAY('1P1', 'CC5000',33,20,26,25,25,24,25,25,23,26,24,25),
    TEXT_ARRAY('1P1', 'CC4000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('1P1', 'CC4100',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P1', 'null',130,201,163,249,266,174,162,158,164,174,154,155),
    TEXT_ARRAY('5P1', 'CC1000',97,159,122,177,121,116,114,116,109,123,100,106),
    TEXT_ARRAY('5P1', 'PRIVAT_1',73,132,90,146,90,86,87,88,84,99,76,79),
    TEXT_ARRAY('5P1', 'DEMOCAR',24,27,32,31,31,30,27,28,25,24,24,27),
    TEXT_ARRAY('5P1', 'HDL TZ',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P1', 'CC2000',24,39,33,69,62,55,46,40,37,48,51,46),
    TEXT_ARRAY('5P1', 'CC3000',0,0,5,0,80,0,0,0,15,0,0,0),
    TEXT_ARRAY('5P1', 'CC5000',9,3,3,3,3,3,2,2,3,3,3,3),
    TEXT_ARRAY('5P1', 'CC4000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P1', 'CC4100',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P2', 'null',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P2', 'CC1000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P2', 'PRIVAT_1',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P2', 'DEMOCAR',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P2', 'HDL TZ',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P2', 'CC2000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P2', 'CC3000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P2', 'CC5000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P2', 'CC4000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P2', 'CC4100',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P5', 'null',166,202,475,349,385,427,244,208,183,226,219,217),
    TEXT_ARRAY('5P5', 'CC1000',125,133,167,185,169,157,148,150,131,151,142,148),
    TEXT_ARRAY('5P5', 'PRIVAT_1',89,109,138,157,146,135,128,130,118,135,128,134),
    TEXT_ARRAY('5P5', 'DEMOCAR',36,24,29,28,23,22,20,20,13,16,14,14),
    TEXT_ARRAY('5P5', 'HDL TZ',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P5', 'CC2000',37,63,69,84,80,79,66,53,47,70,72,65),
    TEXT_ARRAY('5P5', 'CC3000',0,0,234,75,131,186,26,1,1,2,2,2),
    TEXT_ARRAY('5P5', 'CC5000',4,6,5,5,5,5,4,4,4,3,3,2),
    TEXT_ARRAY('5P5', 'CC4000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P5', 'CC4100',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P8', 'null',7,8,9,14,12,10,11,10,10,13,12,14),
    TEXT_ARRAY('5P8', 'CC1000',3,2,3,6,7,6,7,7,7,8,6,7),
    TEXT_ARRAY('5P8', 'PRIVAT_1',2,2,3,6,7,6,7,7,7,8,6,7),
    TEXT_ARRAY('5P8', 'DEMOCAR',1,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P8', 'HDL TZ',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P8', 'CC2000',4,5,6,8,5,4,4,3,3,5,6,7),
    TEXT_ARRAY('5P8', 'CC3000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P8', 'CC5000',0,1,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P8', 'CC4000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P8', 'CC4100',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('3R2', 'null',59,45,36,50,60,75,80,80,70,80,85,80),
    TEXT_ARRAY('3R2', 'CC1000',46,25,27,15,20,17,31,36,30,28,32,31),
    TEXT_ARRAY('3R2', 'PRIVAT_1',12,14,14,2,7,4,21,29,24,21,26,24),
    TEXT_ARRAY('3R2', 'DEMOCAR',34,11,13,13,13,13,10,7,6,7,6,7),
    TEXT_ARRAY('3R2', 'HDL TZ',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('3R2', 'CC2000',12,19,7,32,36,54,45,41,37,48,49,45),
    TEXT_ARRAY('3R2', 'CC3000',0,0,0,1,2,2,2,1,1,2,2,2),
    TEXT_ARRAY('3R2', 'CC5000',1,1,2,2,2,2,2,2,2,2,2,2),
    TEXT_ARRAY('3R2', 'CC4000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('3R2', 'CC4100',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('3R5', 'null',244,325,555,548,547,557,456,443,475,653,640,607),
    TEXT_ARRAY('3R5', 'CC1000',96,63,94,147,208,224,237,252,228,352,410,394),
    TEXT_ARRAY('3R5', 'PRIVAT_1',15,32,44,78,134,132,149,163,149,266,312,311),
    TEXT_ARRAY('3R5', 'DEMOCAR',81,31,50,49,44,42,38,39,29,36,48,33),
    TEXT_ARRAY('3R5', 'HDL TZ',0,0,0,20,30,50,50,50,50,50,50,50),
    TEXT_ARRAY('3R5', 'CC2000',123,135,199,251,238,223,185,167,154,205,206,199),
    TEXT_ARRAY('3R5', 'CC3000',1,115,250,139,90,99,24,14,84,86,15,3),
    TEXT_ARRAY('3R5', 'CC5000',24,12,12,11,11,11,10,10,9,10,9,11),
    TEXT_ARRAY('3R5', 'CC4000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('3R5', 'CC4100',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('7V9', 'null',99,212,226,124,111,104,111,95,60,0,0,0),
    TEXT_ARRAY('7V9', 'CC1000',43,100,161,105,95,95,103,95,60,0,0,0),
    TEXT_ARRAY('7V9', 'PRIVAT_1',39,96,151,95,85,85,101,95,60,0,0,0),
    TEXT_ARRAY('7V9', 'DEMOCAR',4,4,10,10,10,10,2,0,0,0,0,0),
    TEXT_ARRAY('7V9', 'HDL TZ',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('7V9', 'CC2000',52,101,65,19,16,9,8,0,0,0,0,0),
    TEXT_ARRAY('7V9', 'CC3000',1,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('7V9', 'CC5000',2,4,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('7V9', 'CC4000',1,7,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('7V9', 'CC4100',1,7,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('710', 'null',0,0,0,0,0,0,0,0,360,98,182,310),
    TEXT_ARRAY('710', 'CC1000',0,0,0,0,0,0,0,0,330,60,63,95),
    TEXT_ARRAY('710', 'PRIVAT_1',0,0,0,0,0,0,0,0,30,45,43,80),
    TEXT_ARRAY('710', 'DEMOCAR',0,0,0,0,0,0,0,0,300,15,20,15),
    TEXT_ARRAY('710', 'HDL TZ',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('710', 'CC2000',0,0,0,0,0,0,0,0,0,28,67,105),
    TEXT_ARRAY('710', 'CC3000',0,0,0,0,0,0,0,0,0,0,50,108),
    TEXT_ARRAY('710', 'CC5000',0,0,0,0,0,0,0,0,30,10,2,2),
    TEXT_ARRAY('710', 'CC4000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('710', 'CC4100',0,0,0,0,0,0,0,0,0,0,0,0)
  );


  locAEVolumeFigureList := VOLUME_FIGURE_LIST_TYPE(
  );

  locWSVolumeFigureList := VOLUME_FIGURE_LIST_TYPE(
  );

  select max(PS_VOLUME_VALUE_ID) into locNewVolumeValueId from DPL_PS_VOLUME_VALUE where PS_VOLUME_VALUE_ID < 1000000;
  if (locNewVolumeValueId is null) then
    locNewVolumeValueId := 0;
  end if;

  for k in 1..1 loop
    if (k = 1) then
      locVolumeFigureList := locAKVolumeFigureList;
      locPlanningSheetId := locAKPlanningSheetId;
    elsif (k = 2) then
      locVolumeFigureList := locAEVolumeFigureList;
      locPlanningSheetId := locAEPlanningSheetId;
    elsif (k = 3) then
      locVolumeFigureList := locWSVolumeFigureList;
      locPlanningSheetId := locWSPlanningSheetId;
    end if;
  
    for i in locVolumeFigureList.first..locVolumeFigureList.last loop
        locValueContextId := findValueContext(locVolumeFigureList(i)(1), locVolumeFigureList(i)(2));
      
        for j in 3..14 loop
          locValue := locVolumeFigureList(i)(j);
          if (locValue is not null) then
            locNewVolumeValueId := locNewVolumeValueId + 1;
          
            insert into DPL_PS_VOLUME_VALUE (
              PS_VOLUME_VALUE_ID,
              PLANNING_SHEET_ID,
              VALUE_CONTEXT_ID,
              MONTH,
              VALUE
            )
            values (
              locNewVolumeValueId,
              locPlanningSheetId,
              locValueContextId,
              trim(to_char(j-2, '09')),
              locValue
            );
          end if;
        end loop;
    
    end loop;
  end loop;

  commit;
--  rollback;
end;