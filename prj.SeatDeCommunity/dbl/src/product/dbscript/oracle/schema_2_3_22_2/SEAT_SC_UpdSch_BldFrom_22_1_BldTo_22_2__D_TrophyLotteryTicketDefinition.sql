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
  
  /* update group number */
  update DSC_TROPHY_SE_GROUP set TROPHY_GROUP_NUMBER = 5 where TROPHY_SE_GROUP_ID = 800103;
  update DSC_TROPHY_SE_GROUP set TROPHY_GROUP_NUMBER = 3 where TROPHY_SE_GROUP_ID = 800102;
  
   
  /* Trophy: "Lottery" */
  insertCarTrophy(1300, null, null, null, null, null, null);
  insertTrophyStep(1301, 1300, '1 FAHRZEUG VERKAUFT', 'TROPHY_TYPE_LOTTERY', 'LOTTERY_TICKET', null, null,
  1, null, null, null, null, 2, 'XXX', 1);
  
  /* private sale eval group */
  insertTrophySaleEvalGroup(800104,
            1300,  
            8001,
            2,
            to_date('2012-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
      
    insertCarTrophy(1400, null, null, null, null, null, null);
    insertTrophyStep(1401, 1400, '1 FAHRZEUG VERKAUFT', 'TROPHY_TYPE_LOTTERY', 'LOTTERY_TICKET', null, null,
    1, null, null, null, null, 2, 'XXX', 1);
    
    /* private sale eval group */
    insertTrophySaleEvalGroup(800105,
              1400,  
              8001,
              4,
              to_date('2012-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
              to_date('2012-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
              to_date('2012-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
              to_date('2012-08-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
              1);
    
    insertCarTrophy(1500, null, null, null, null, null, null);
    insertTrophyStep(1501, 1500, '1 FAHRZEUG VERKAUFT', 'TROPHY_TYPE_LOTTERY', 'LOTTERY_TICKET', null, null,
    1, null, null, null, null, 8, 'XXX', 1);
    
    /* private sale eval group */
    insertTrophySaleEvalGroup(800106,
              1500,  
              8001,
              6,
              to_date('2012-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
              to_date('2012-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
              to_date('2012-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
              to_date('2012-09-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
              1);
    
    insertCarTrophy(1600, null, null, null, null, null, null);
    insertTrophyStep(1601, 1600, '1 FAHRZEUG VERKAUFT', 'TROPHY_TYPE_LOTTERY', 'LOTTERY_TICKET', null, null,
    1, null, null, null, null, 2, 'XXX', 1);
     /* business sale eval group */
    insertTrophySaleEvalGroup(800204,
              1600,  
              8002,
              4,
             to_date('2012-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
             to_date('2012-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
             to_date('2012-08-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
              to_date('2012-09-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
              1);    
commit;
 -- rollback;
end;

