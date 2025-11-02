/*
  Regeneration of plannig year 2009 and FC 6+6 SEAT original data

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
         left outer join LCU_CUSTOMER_CATEGORY cc on (cc.CUSTOMER_CATEGORY_ID = pl.CUSTOMER_CATEGORY_ID)
    where cm.CAR_MODEL_CODE = aCarModelCode and ((cc.CUSTOMER_CATEGORY_CODE = aCustomerCategoryCode) or ((aCustomerCategoryCode = 'null') and (pl.CUSTOMER_CATEGORY_ID is null)));
    
    return locPlanningLevelId;
  end;

begin
  locAEPlanningSheetId := 12;

  delete from DPL_PS_VOLUME_VALUE
  where PLANNING_SHEET_ID = locAEPlanningSheetId;

  locAEVolumeFigureList := VOLUME_FIGURE_LIST_TYPE(
    TEXT_ARRAY('6L1', 'null',357,1126,1538,787,406,374,465,117,0,0,0,0),
    TEXT_ARRAY('6L1', 'CC1000',345,1115,1495,808,404,358,464,117,0,0,0,0),
    TEXT_ARRAY('6L1', 'PRIVAT_1',80,959,1461,702,356,310,296,0,0,0,0,0),
    TEXT_ARRAY('6L1', 'DEMOCAR',265,156,34,106,48,48,168,117,0,0,0,0),
    TEXT_ARRAY('6L1', 'CC2000',10,9,43,-21,1,16,1,0,0,0,0,0),
    TEXT_ARRAY('6L1', 'CC3000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6L1', 'CC5000',1,2,0,0,1,0,0,0,0,0,0,0),
    TEXT_ARRAY('6L1', 'CC4000',1,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6L1', 'CC4100',1,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6J1', 'null',1209,5421,2965,1631,1187,1074,955,1027,1078,1007,888,790),
    TEXT_ARRAY('6J1', 'CC1000',1067,3732,2936,1583,1137,832,802,1005,875,824,798,706),
    TEXT_ARRAY('6J1', 'PRIVAT_1',1001,3622,2914,1559,1068,777,752,955,725,674,650,600),
    TEXT_ARRAY('6J1', 'DEMOCAR',66,110,22,24,69,55,50,50,150,150,148,106),
    TEXT_ARRAY('6J1', 'CC2000',128,247,173,190,118,135,105,110,112,115,52,55),
    TEXT_ARRAY('6J1', 'CC3000',0,1200,-198,-438,-71,-175,0,-318,0,0,0,0),
    TEXT_ARRAY('6J1', 'CC5000',14,17,22,32,3,24,3,10,10,8,2,2),
    TEXT_ARRAY('6J1', 'CC4000',0,225,32,264,0,258,45,220,81,60,36,27),
    TEXT_ARRAY('6J1', 'CC4100',0,225,32,264,0,258,45,220,81,60,36,27),
    TEXT_ARRAY('6J5', 'null',1043,3965,2501,1164,1103,610,826,902,896,765,652,604),
    TEXT_ARRAY('6J5', 'CC1000',830,2768,2211,1175,937,626,597,713,725,615,565,515),
    TEXT_ARRAY('6J5', 'PRIVAT_1',778,2665,2128,1009,680,528,510,680,710,600,550,500),
    TEXT_ARRAY('6J5', 'DEMOCAR',52,103,83,166,257,98,87,33,15,15,15,15),
    TEXT_ARRAY('6J5', 'CC2000',130,262,207,158,128,153,120,135,137,141,80,85),
    TEXT_ARRAY('6J5', 'CC3000',66,915,67,-184,24,-187,102,47,27,4,3,2),
    TEXT_ARRAY('6J5', 'CC5000',17,20,16,15,14,18,7,7,7,5,4,3),
    TEXT_ARRAY('6J5', 'CC4000',0,0,0,0,0,0,0,0,0,0,0,-1),
    TEXT_ARRAY('6J5', 'CC4100',0,0,0,0,0,0,0,0,0,0,0,-1),
    TEXT_ARRAY('6L2', 'null',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6L2', 'CC1000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6L2', 'PRIVAT_1',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6L2', 'DEMOCAR',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6L2', 'CC2000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6L2', 'CC3000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6L2', 'CC5000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6L2', 'CC4000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('6L2', 'CC4100',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('1P1', 'null',477,1255,947,969,870,1049,896,641,555,526,527,566),
    TEXT_ARRAY('1P1', 'CC1000',360,815,832,715,714,790,713,495,470,440,440,470),
    TEXT_ARRAY('1P1', 'PRIVAT_1',213,573,727,454,662,725,663,465,370,350,350,330),
    TEXT_ARRAY('1P1', 'DEMOCAR',147,242,105,261,52,65,50,30,100,90,90,140),
    TEXT_ARRAY('1P1', 'CC2000',44,58,58,90,87,81,53,61,62,64,71,76),
    TEXT_ARRAY('1P1', 'CC3000',40,365,29,129,47,150,100,60,0,2,1,0),
    TEXT_ARRAY('1P1', 'CC5000',33,17,28,35,22,28,30,25,23,20,15,20),
    TEXT_ARRAY('1P1', 'CC4000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('1P1', 'CC4100',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P1', 'null',134,318,383,314,349,294,269,147,186,165,144,193),
    TEXT_ARRAY('5P1', 'CC1000',101,190,325,267,278,256,232,114,153,130,127,174),
    TEXT_ARRAY('5P1', 'PRIVAT_1',84,170,286,192,260,240,220,104,104,90,90,85),
    TEXT_ARRAY('5P1', 'DEMOCAR',17,20,39,75,18,16,12,10,49,40,37,89),
    TEXT_ARRAY('5P1', 'CC2000',30,25,50,38,64,34,35,30,30,32,15,16),
    TEXT_ARRAY('5P1', 'CC3000',0,100,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P1', 'CC5000',3,3,8,9,7,4,2,3,3,3,2,3),
    TEXT_ARRAY('5P1', 'CC4000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P1', 'CC4100',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P2', 'null',0,0,0,0,1,0,0,0,1,0,0,1),
    TEXT_ARRAY('5P2', 'CC1000',0,0,0,0,1,0,0,0,1,0,0,1),
    TEXT_ARRAY('5P2', 'PRIVAT_1',-1,0,0,0,1,0,0,0,1,0,0,1),
    TEXT_ARRAY('5P2', 'DEMOCAR',1,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P2', 'CC2000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P2', 'CC3000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P2', 'CC5000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P2', 'CC4000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P2', 'CC4100',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P5', 'null',243,425,351,425,317,336,293,266,225,208,182,179),
    TEXT_ARRAY('5P5', 'CC1000',111,222,286,314,268,237,220,186,169,152,139,133),
    TEXT_ARRAY('5P5', 'PRIVAT_1',104,189,245,213,249,222,200,146,144,132,116,110),
    TEXT_ARRAY('5P5', 'DEMOCAR',7,33,41,101,19,15,20,40,25,20,23,23),
    TEXT_ARRAY('5P5', 'CC2000',47,44,52,64,47,55,44,50,52,53,38,40),
    TEXT_ARRAY('5P5', 'CC3000',80,150,0,38,0,35,28,29,4,3,2,2),
    TEXT_ARRAY('5P5', 'CC5000',5,9,13,9,2,9,1,1,0,0,3,4),
    TEXT_ARRAY('5P5', 'CC4000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P5', 'CC4100',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P8', 'null',15,7,16,19,7,11,6,9,10,8,17,19),
    TEXT_ARRAY('5P8', 'CC1000',7,6,14,11,3,6,4,5,6,5,8,9),
    TEXT_ARRAY('5P8', 'PRIVAT_1',6,5,9,7,1,3,4,5,6,5,8,9),
    TEXT_ARRAY('5P8', 'DEMOCAR',1,1,5,4,2,3,0,0,0,0,0,0),
    TEXT_ARRAY('5P8', 'CC2000',6,1,2,6,3,1,1,4,3,3,8,9),
    TEXT_ARRAY('5P8', 'CC3000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P8', 'CC5000',2,0,0,2,1,4,1,0,1,0,1,1),
    TEXT_ARRAY('5P8', 'CC4000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('5P8', 'CC4100',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('3R2', 'null',43,298,351,377,176,126,131,119,98,103,76,83),
    TEXT_ARRAY('3R2', 'CC1000',0,46,224,210,126,88,70,39,22,22,28,31),
    TEXT_ARRAY('3R2', 'PRIVAT_1',0,29,71,87,88,65,60,37,21,21,28,31),
    TEXT_ARRAY('3R2', 'DEMOCAR',0,17,153,123,38,23,10,2,1,1,0,0),
    TEXT_ARRAY('3R2', 'CC2000',32,10,20,25,47,24,48,65,68,68,40,42),
    TEXT_ARRAY('3R2', 'CC3000',0,230,75,95,0,0,4,6,0,4,3,3),
    TEXT_ARRAY('3R2', 'CC5000',11,12,32,47,3,14,9,9,8,9,5,7),
    TEXT_ARRAY('3R2', 'CC4000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('3R2', 'CC4100',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('3R5', 'null',0,0,0,22,136,107,364,153,249,315,226,250),
    TEXT_ARRAY('3R5', 'CC1000',0,0,0,15,47,35,330,28,53,53,63,70),
    TEXT_ARRAY('3R5', 'PRIVAT_1',0,0,0,8,27,27,30,28,23,23,43,50),
    TEXT_ARRAY('3R5', 'DEMOCAR',0,0,0,7,20,8,300,0,30,30,20,20),
    TEXT_ARRAY('3R5', 'CC2000',0,0,0,5,45,37,0,87,163,229,143,165),
    TEXT_ARRAY('3R5', 'CC3000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('3R5', 'CC5000',0,0,0,2,44,35,34,38,33,33,20,15),
    TEXT_ARRAY('3R5', 'CC4000',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('3R5', 'CC4100',0,0,0,0,0,0,0,0,0,0,0,0),
    TEXT_ARRAY('7V9', 'null',89,162,146,128,81,102,111,97,116,95,67,70),
    TEXT_ARRAY('7V9', 'CC1000',36,93,75,38,29,25,37,36,36,36,29,31),
    TEXT_ARRAY('7V9', 'PRIVAT_1',29,64,53,36,25,23,33,31,31,30,23,25),
    TEXT_ARRAY('7V9', 'DEMOCAR',7,29,22,2,4,2,4,5,5,6,6,6),
    TEXT_ARRAY('7V9', 'CC2000',40,52,56,64,40,52,36,41,42,43,11,11),
    TEXT_ARRAY('7V9', 'CC3000',1,0,0,0,0,0,2,1,2,1,2,0),
    TEXT_ARRAY('7V9', 'CC5000',6,9,8,8,4,5,6,7,6,5,5,5),
    TEXT_ARRAY('7V9', 'CC4000',6,8,7,18,8,20,30,12,30,10,20,23),
    TEXT_ARRAY('7V9', 'CC4100',6,8,7,18,8,20,30,12,30,10,20,23)
  );

  select max(PS_VOLUME_VALUE_ID) into locNewVolumeValueId from DPL_PS_VOLUME_VALUE where PS_VOLUME_VALUE_ID < 1000000;
  if (locNewVolumeValueId is null) then
    locNewVolumeValueId := 0;
  end if;

  for k in 1..1 loop
    if (k = 1) then
      locVolumeFigureList := locAEVolumeFigureList;
      locPlanningSheetId := locAEPlanningSheetId;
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

-- rollback;
 commit;
end;