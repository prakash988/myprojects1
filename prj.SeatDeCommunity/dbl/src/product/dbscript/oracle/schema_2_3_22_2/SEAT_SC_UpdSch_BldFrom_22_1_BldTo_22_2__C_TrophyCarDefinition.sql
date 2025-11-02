/*
  New trophy definition

  (c) 2012 Baader Computer, Jiri Pergl
*/

SET SERVEROUTPUT ON size 1000000;

declare

procedure insertCarTrophy(aTrophyId IN int,  
        aTrophyImageCode IN varchar2,
        aTrophyName IN varchar2,
        aValidCarLineCodes IN varchar2,
        aValidCarModelCodes IN varchar2,
        aValidEquipmentLineNames IN varchar2,
        aValidCustomerCategoryCodes IN varchar2) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_IMAGE_CODE,
      TROPHY_NAME
    )
    values (
      aTrophyId,
      'C',
      aTrophyImageCode,
      aTrophyName
    );
    
    insert into DSC_CAR_TROPHY (
      TROPHY_ID,
      VALID_CAR_LINE_CODES,
      VALID_CAR_MODEL_CODES,
      VALID_EQUIPMENT_LINE_NAMES,
      VALID_CUSTOMER_CATEGORY_CODES
    )
    values (
      aTrophyId,
      aValidCarLineCodes,
      aValidCarModelCodes,
      aValidEquipmentLineNames,
      aValidCustomerCategoryCodes
    );
    
  end; 
  
  procedure insertTrophyStep(aTrophyStepId IN int,
        aTrophyId IN int,  
        aTrophyStepName IN nvarchar2,
        aTrophyTypeImageCode IN nvarchar2,
        aTrophyOverlayImageCode IN nvarchar2,
        aTrophyAwardDescription IN nvarchar2,
        aTrophyLimit IN int,
        aCount IN int,
        aPoints IN int,
        aBonus IN number,
        aBonusType IN char,
        aPresentName IN nvarchar2,
        aLotteryPrizes IN int,
        aLotteryPrizeName IN nvarchar2,
        aSortOrder IN int) is
  begin
    insert into DSC_TROPHY_STEP (
      TROPHY_STEP_ID,
      TROPHY_ID,
      TROPHY_STEP_NAME,
      TROPHY_TYPE_IMAGE_CODE,
      TROPHY_OVERLAY_IMAGE_CODE,
      TROPHY_AWARD_DESCRIPTION,
      TROPHY_LIMIT,
      COUNT,
      POINTS,
      BONUS,
      BONUS_TYPE,
      PRESENT_NAME,
      LOTTERY_PRIZES,
      LOTTERY_PRIZE_NAME,
      SORT_ORDER
    )
    values (
      aTrophyStepId,
      aTrophyId,
      aTrophyStepName,
      aTrophyTypeImageCode,
      aTrophyOverlayImageCode,
      aTrophyAwardDescription,
      aTrophyLimit,
      aCount,
      aPoints,
      aBonus,
      aBonusType,
      aPresentName,
      aLotteryPrizes,
      aLotteryPrizeName,
      aSortOrder
    );
  end; 

  procedure insertTrophySaleEvalGroup(aTrophySaleEvaluationGroupId IN int,
        aTrophyId IN int,  
        aSaleEvaluationGroupId IN int,
        aTrophyGroupNumber IN int,
        aTrophyEvaluationStartDate IN date,
        aTrophyEvaluationEndDate IN date,
        aSaleRegistrationStartDate IN date,
        aSaleRegistrationEndDate IN date,
        aSortOrder IN int) is
  begin
    insert into DSC_TROPHY_SE_GROUP (
      TROPHY_SE_GROUP_ID,
      TROPHY_ID,
      SALE_EVALUATION_GROUP_ID,
      TROPHY_GROUP_NUMBER,
      TROPHY_EVALUATION_START_DATE,
      TROPHY_EVALUATION_END_DATE,
      SALE_REGISTRATION_START_DATE,
      SALE_REGISTRATION_END_DATE,
      SORT_ORDER    
    )
    values (
      aTrophySaleEvaluationGroupId,
      aTrophyId,
      aSaleEvaluationGroupId,
      aTrophyGroupNumber,
      aTrophyEvaluationStartDate,
      aTrophyEvaluationEndDate,
      aSaleRegistrationStartDate,
      aSaleRegistrationEndDate,
      aSortOrder
    );
  end; 
begin
  
  /* The car Trophy: - SEAT Mii */
   
  /* private */
  insertCarTrophy(1000, 'CAR_MII', null, 'KF1', null, null, null);
  
  insertTrophyStep(1011, 1000, '2 MII VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 2, 20, null, null, null, null, null, 1);
  insertTrophyStep(1012, 1000, '4 MII VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 4, 20, null, null, null, null, null, 2);
  insertTrophyStep(1013, 1000, '6 MII VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 6, 20, null, null, null, null, null, 3);
  insertTrophyStep(1014, 1000, '8 MII VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 8, 20, null, null, null, null, null, 4);
  insertTrophyStep(1015, 1000, '10 MII VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 10, 20, null, null, null, null, null, 5);
  insertTrophySaleEvalGroup(800101,
            1000,  
            8001,
            1,
            to_date('2012-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
   /* business */
  insertCarTrophy(1010, 'CAR_MII', null, 'KF1', null, null, null);
  
  insertTrophyStep(1021, 1010, '5 MII VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 5, 20, null, null, null, null, null, 1);
  insertTrophyStep(1022, 1010, '10 MII VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 10, 20, null, null, null, null, null, 2);
  insertTrophyStep(1023, 1010, '15 MII VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 15, 20, null, null, null, null, null, 3);
  insertTrophyStep(1024, 1010, '20 MII VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 20, 20, null, null, null, null, null, 4);
  insertTrophyStep(1025, 1010, '25 MII VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 25, 20, null, null, null, null, null, 5);
  insertTrophySaleEvalGroup(800201,
        1010,  
        8002,
        1,
        to_date('2012-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2012-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2012-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);
  
 /* The car Trophy: - SEAT Alhambra */
    
   /* private */  
  insertCarTrophy(1100, 'CAR_ALHAMBRA', null, '710', null, null, null);
  
  insertTrophyStep(1111, 1100, '2 ALHAMBRA VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 2, 30, null, null, null, null, null, 1);
  insertTrophyStep(1112, 1100, '4 ALHAMBRA VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 4, 30, null, null, null, null, null, 2);
  insertTrophyStep(1113, 1100, '6 ALHAMBRA VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 6, 30, null, null, null, null, null, 3);
  insertTrophyStep(1114, 1100, '8 ALHAMBRA VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 8, 30, null, null, null, null, null, 4);
  insertTrophyStep(1115, 1100, '10 ALHAMBRA VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 10, 30, null, null, null, null, null, 5);

  insertTrophySaleEvalGroup(800102,
          1100,  
          8001,
          2,
          to_date('2012-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
          to_date('2012-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
          to_date('2012-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
          to_date('2012-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
          1);
          
  /* business */
  insertCarTrophy(1110, 'CAR_ALHAMBRA', null, '710', null, null, null);
   
  insertTrophyStep(1121, 1110, '5 ALHAMBRA VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 5, 30, null, null, null, null, null, 1);
  insertTrophyStep(1122, 1110, '10 ALHAMBRA VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 10, 30, null, null, null, null, null, 2);
  insertTrophyStep(1123, 1110, '15 ALHAMBRA VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 15, 30, null, null, null, null, null, 3);
  insertTrophyStep(1124, 1110, '20 ALHAMBRA VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 20, 30, null, null, null, null, null, 4);
  insertTrophyStep(1125, 1110, '25 ALHAMBRA VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 25, 30, null, null, null, null, null, 5);
  
  insertTrophySaleEvalGroup(800202,
            1110,  
            8002,
            2,
            to_date('2012-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
  
  /* The car Trophy: - SEAT Altea */
    
   /* private */  
  insertCarTrophy(1200, 'CAR_ALTEA', null, '5P1;5P5;5P8', null, null, null); 
  
  insertTrophyStep(1211, 1200, '2 ALTEA VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 2, 25, null, null, null, null, null, 1);
  insertTrophyStep(1212, 1200, '4 ALTEA VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 4, 25, null, null, null, null, null, 2);
  insertTrophyStep(1213, 1200, '6 ALTEA VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 6, 25, null, null, null, null, null, 3);
  insertTrophyStep(1214, 1200, '8 ALTEA VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 8, 25, null, null, null, null, null, 4);
  insertTrophyStep(1215, 1200, '10 ALTEA VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 10, 25, null, null, null, null, null, 5);

  insertTrophySaleEvalGroup(800103,
          1200,  
          8001,
          3,
          to_date('2012-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
          to_date('2012-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
          to_date('2012-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
          to_date('2012-09-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
          1);
          
  /* business */
  
  insertCarTrophy(1210, 'CAR_ALTEA', null, '5P1;5P5;5P8', null, null, null); 
  
  insertTrophyStep(1221, 1210, '5 ALTEA VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 5, 25, null, null, null, null, null, 1);
  insertTrophyStep(1222, 1210, '10 ALTEA VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 10, 25, null, null, null, null, null, 2);
  insertTrophyStep(1223, 1210, '15 ALTEA VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 15, 25, null, null, null, null, null, 3);
  insertTrophyStep(1224, 1210, '20 ALTEA VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 20, 25, null, null, null, null, null, 4);
  insertTrophyStep(1225, 1210, '25 ALTEA VERKAUFT', 'TROPHY_TYPE_POINTS', null, null, null, 25, 25, null, null, null, null, null, 5);
  
   insertTrophySaleEvalGroup(800203,
          1210,  
          8002,
          3,
          to_date('2012-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
          to_date('2012-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
          to_date('2012-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
          to_date('2012-09-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
          1);
commit;
--  rollback;
end;

