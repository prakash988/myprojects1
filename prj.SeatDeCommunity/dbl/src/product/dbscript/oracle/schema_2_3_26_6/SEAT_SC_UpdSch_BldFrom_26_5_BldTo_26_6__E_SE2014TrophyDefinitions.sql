/*
  New trophy definition

  (c) 2014 Baader Computer, Jiri Pergl
*/



SET SERVEROUTPUT ON size 1000000;

declare

-- car trophy
  procedure insertCarTrophy(aTrophyId IN int,  
        aTrophyImageCode IN varchar2,
        aTrophyName IN varchar2,
        aTrophyCode IN varchar2) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_IMAGE_CODE,
      TROPHY_NAME,
      TROPHY_CODE
    )
    values (
      aTrophyId,
      'C',
      aTrophyImageCode,
      aTrophyName,
      aTrophyCode
    );
    
    insert into DSC_CAR_TROPHY (
      TROPHY_ID
    )
    values (
      aTrophyId
    );
    
  end; 
  
-- multiplier trophy
  procedure insertMultiplierTrophy(aTrophyId IN int,  
        aTrophyImageCode IN varchar2,
        aTrophyName IN varchar2,
        aTrophyCode IN varchar2,
        aMultiplier IN number,
        aMultiplyPoints IN int,
        aMultiplyLotteryTickets IN int) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_IMAGE_CODE,
      TROPHY_NAME,
      TROPHY_CODE
    )
    values (
      aTrophyId,
      'M',
      aTrophyImageCode,
      aTrophyName,
      aTrophyCode
    );
    
    insert into DSC_MULTIPLIER_TROPHY (
      TROPHY_ID,
      MULTIPLIER,
      MULTIPLY_POINTS,
      MULTIPLY_LOTTERY_TICKETS
    )
    values (
      aTrophyId,
      aMultiplier,
      aMultiplyPoints,
      aMultiplyLotteryTickets
    );
    
  end; 
 -- comparative trophy 
  procedure insertComparativeTrophy(aTrophyId IN int,  
        aTrophyImageCode IN varchar2,
        aTrophyName IN varchar2,
        aTrophyCode IN varchar2,
        aTrophyComparisonType IN char) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_IMAGE_CODE,
      TROPHY_NAME,
      TROPHY_CODE
    )
    values (
      aTrophyId,
      '0',
      aTrophyImageCode,
      aTrophyName,
      aTrophyCode
    );
    
    insert into DSC_COMPARATIVE_TROPHY (
      TROPHY_ID,
      TROPHY_COMPARISON_TYPE
    )
    values (
      aTrophyId,
      aTrophyComparisonType
    );
    
  end; 
  
 -- custom trophy 
  procedure insertCustomTrophy(aTrophyId IN int,  
        aTrophyImageCode IN varchar2,
        aTrophyName IN varchar2,
        aTrophyCode IN varchar2,
        aCustomTrophyCode IN varchar2) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_IMAGE_CODE,
      TROPHY_NAME,
      TROPHY_CODE
    )
    values (
      aTrophyId,
      'U',
      aTrophyImageCode,
      aTrophyName,
      aTrophyCode
    );
    
    insert into DSC_CUSTOM_TROPHY (
      TROPHY_ID,
      CUSTOM_TROPHY_CODE
    )
    values (
      aTrophyId,
      aCustomTrophyCode
    );
    
  end; 

-- trophy condition
  procedure insertTrophyCondition(aTrophyConditionId IN int,
        aTrophyId IN int,
        aTrophyConditionType IN char,
        aStringValue IN nvarchar2,
        aIntegerValue IN int,
        aLogicalValue IN int,
        aAllowed IN int) is
  begin
    insert into DSC_TROPHY_CONDITION (
      TROPHY_CONDITION_ID,
      TROPHY_ID,
      TROPHY_CONDITION_TYPE,
      STRING_VALUE,
      INTEGER_VALUE,
      LOGICAL_VALUE,
      ALLOWED
    )
    values (
      aTrophyConditionId,
      aTrophyId,
      aTrophyConditionType,
      aStringValue,
      aIntegerValue,
      aLogicalValue,
      aAllowed 
    );
  end;
 
 -- trophy step
  procedure insertTrophyStep(aTrophyStepId IN int,
        aTrophyId IN int,  
        aTrophyStepName IN nvarchar2,
        aTrophyTypeImageCode IN nvarchar2,
        aTrophyOverlayImageCode IN nvarchar2,
        aTrophyAwardDescription IN nvarchar2,
        aTrophyLimit IN int,
        aCount IN int,
        aPercentage IN number,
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
      PERCENTAGE,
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
      aPercentage,
      aPoints,
      aBonus,
      aBonusType,
      aPresentName,
      aLotteryPrizes,
      aLotteryPrizeName,
      aSortOrder
    );
  end; 

-- trophy sale evaluation group
  procedure insertTrophySaleEvalGroup(aTrophySaleEvaluationGroupId IN int,
        aTrophyId IN int,  
        aSaleEvaluationGroupId IN int,
        aSalesmanGroupDefinitionId IN int,
        aLotterySaleEvaluationGroupId IN int,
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
      SALESMAN_GROUP_DEF_ID,
      LOTTERY_SE_GROUP_ID,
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
      aSalesmanGroupDefinitionId,
      aLotterySaleEvaluationGroupId,
      aTrophyGroupNumber,
      aTrophyEvaluationStartDate,
      aTrophyEvaluationEndDate,
      aSaleRegistrationStartDate,
      aSaleRegistrationEndDate,
      aSortOrder
    );
  end; 
  
begin
  
  -- trophy 1
  insertCustomTrophy(3600, null, null, null, 'SE2014_TOP_1');
  insertTrophyStep(3601, 3600, 'EINMAL SPITZENREITER', 'TROPHY_TYPE_TOP_1', 'TOP_1', 
                   'Wow! Spitzenreiter. Das können nicht viele von sich behaupten. Das feiern wir mit einem zusätzlichen Freispiel.', null,
                   1, null, null, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(2000101,
            3600,  
            20001,
            null,
            2001,
            1,
            to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);

   insertTrophySaleEvalGroup(2000201,
          3600,  
          20002,
          null,
          2002,
          1,
          to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
          to_date('2014-07-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
          to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
          to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
          1);
 
 -- trophy 2
  insertCustomTrophy(3700, null, null, null, 'SE2014_TOP_10');
  insertTrophyStep(3701, 3700, 'EINMAL TOP TEN', 'TROPHY_TYPE_TOP_10', 'TOP_10', 
                   '„Ich war noch niemals in den Top Ten….“ – diese Zeiten sind jetzt vorbei. Zum Glück für Sie gibt´s auch noch ein Freispiel obendrauf.', null,
                   1, null, null, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(2000102,
            3700,  
            20001,
            null,
            2001,
            2,
            to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);

   insertTrophySaleEvalGroup(2000202,
          3700,  
          20002,
          null,
          2002,
          2,
          to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
          to_date('2014-07-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
          to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
          to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
          1);
 
  /* Trophy: "SEAT MII - 3x points" */
  insertMultiplierTrophy(3800, 'CAR_MII', null, null, 2, 1, 0);
  insertTrophyCondition(380001, 3800, 'CL', 'KF1', null, null, 1);
  
  insertTrophyStep(3801, 3800, '3-FACHE PUNKTZAHL SEAT MII', 'TROPHY_TYPE_TREBLE_POINTS', 'TREBLE_POINTS', 'Das lohnt sich für Sie: Für jeden verkauften Mii erhalten Sie die 3-fache Punktzahl.', null,
                   null, null, null, null, null, null, null, null, 1);
  
  insertTrophySaleEvalGroup(2000103,
            3800,  
            20001,
            null,
            null,
            3,
            to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
  
  insertTrophySaleEvalGroup(2000203,
            3800,  
            20002,
            null,
            null,
            3,
            to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
            
   /* Trophy: "Ibiza SC - 3x points" */
  insertMultiplierTrophy(3900, 'CAR_IBIZA_SC', null, null, 2, 1, 0);
  insertTrophyCondition(390001, 3900, 'CL', '6J1', null, null, 1);
  
  insertTrophyStep(3901, 3900, '3-FACHE PUNKTZAHL IBIZA SC', 'TROPHY_TYPE_TREBLE_POINTS', 'TREBLE_POINTS', 'Das lohnt sich für Sie: Für jeden verkauften Ibiza SC erhalten Sie die 3-fache Punktzahl.', null,
                   null, null, null, null, null, null, null, null, 1);
  
  insertTrophySaleEvalGroup(2000104,
            3900,  
            20001,
            null,
            null,
            3,
            to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            2);
  
  insertTrophySaleEvalGroup(2000204,
            3900,  
            20002,
            null,
            null,
            3,
            to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            2);
            
    /* Trophy: "Leon SC - 3x points" */
  insertMultiplierTrophy(4000, 'CAR_LEON_SC', null, null, 2, 1, 0);
  insertTrophyCondition(400001, 4000, 'CL', '5F5', null, null, 1);
  
  insertTrophyStep(4001, 4000, '3-FACHE PUNKTZAHL LEON SC', 'TROPHY_TYPE_TREBLE_POINTS', 'TREBLE_POINTS', 'Das lohnt sich für Sie: Für jeden verkauften Leon SC erhalten Sie die 3-fache Punktzahl.', null,
                   null, null, null, null, null, null, null, null, 1);
  
  insertTrophySaleEvalGroup(2000105,
            4000,  
            20001,
            null,
            null,
            3,
            to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            3);
  
  insertTrophySaleEvalGroup(2000205,
            4000,  
            20002,
            null,
            null,
            3,
            to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            3);
          
   /* Trophy: "Toledo SC - 3x points" */
  insertMultiplierTrophy(4100, 'CAR_TOLEDO_SC', null, null, 2, 1, 0);
  insertTrophyCondition(410001, 4100, 'CL', 'KG3', null, null, 1);
  
  insertTrophyStep(4101, 4100, '3-FACHE PUNKTZAHL TOLEDO SC', 'TROPHY_TYPE_TREBLE_POINTS', 'TREBLE_POINTS', 'Das lohnt sich für Sie: Für jeden verkauften Toledo erhalten Sie die 3-fache Punktzahl.', null,
                   null, null, null, null, null, null, null, null, 1);
  
  insertTrophySaleEvalGroup(2000106,
            4100,  
            20001,
            null,
            null,
            3,
            to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            4);
  
  insertTrophySaleEvalGroup(2000206,
            4100,  
            20002,
            null,
            null,
            3,
            to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            4);
  
  /* Trophy: "SEAT MII - 3x lottery tickets" */
  insertMultiplierTrophy(4200, 'CAR_MII', null, null, 2, 0, 1);
  insertTrophyCondition(420001, 4200, 'CL', 'KF1', null, null, 1);
  
  insertTrophyStep(4201, 4200, '3-FACHE LOSE SEAT MII', 'TROPHY_TYPE_TREBLE_LOTTERY_TICKETS', 'TREBLE_LOTTERY_TICKETS', 'Mit jedem verkauften Mii erhalten Sie sofort 3 Lose und können direkt an der Slot Machine spielen.', null,
                   null, null, null, null, null, null, null, null, 1);
  
  insertTrophySaleEvalGroup(2000107,
            4200,  
            20001,
            null,
            2001,
            4,
            to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
  
  insertTrophySaleEvalGroup(2000207,
            4200,  
            20002,
            null,
            2002,
            4,
            to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
        
  /* Trophy: "IBIZA SC - 3x lottery tickets" */
  insertMultiplierTrophy(4300, 'CAR_IBIZA_SC', null, null, 2, 0, 1);
  insertTrophyCondition(430001, 4300, 'CL', '6J1', null, null, 1);
  
  insertTrophyStep(4301, 4300, '3-FACHE LOSE IBIZA SC', 'TROPHY_TYPE_TREBLE_LOTTERY_TICKETS', 'TREBLE_LOTTERY_TICKETS', 'Mit jedem verkauften Ibiza SC erhalten Sie sofort 3 Lose und können direkt an der Slot Machine spielen', null,
                   null, null, null, null, null, null, null, null, 1);
  
  /* private sale eval group */
  insertTrophySaleEvalGroup(2000108,
            4300,  
            20001,
            null,
            2001,
            4,
            to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            2);
  
  /* business sale eval group */
  insertTrophySaleEvalGroup(2000208,
            4300,  
            20002,
            null,
            2002,
            4,
            to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            2);
  
  /* Trophy: "LEON SC - 3x lottery tickets" */
  insertMultiplierTrophy(4400, 'CAR_LEON_SC', null, null, 2, 0, 1);
  insertTrophyCondition(440001, 4400, 'CL', '5F5', null, null, 1);
  
  insertTrophyStep(4401, 4400, '3-FACHE LOSE LEON SC', 'TROPHY_TYPE_TREBLE_LOTTERY_TICKETS', 'TREBLE_LOTTERY_TICKETS', 'Mit jedem verkauften Leon SC erhalten Sie sofort 3 Lose und können direkt an der Slot Machine spielen.', null,
                   null, null, null, null, null, null, null, null, 1);
  
  insertTrophySaleEvalGroup(2000109,
            4400,  
            20001,
            null,
            2001,
            4,
            to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            3);
  
  insertTrophySaleEvalGroup(2000209,
            4400,  
            20002,
            null,
            2002,
            4,
            to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            3);
            
  /* Trophy: "TOLEDO SC - 3x lottery tickets" */
  insertMultiplierTrophy(4500, 'CAR_TOLEDO_SC', null, null, 2, 0, 1);
  insertTrophyCondition(450001, 4500, 'CL', 'KG3', null, null, 1);
   
  insertTrophyStep(4501, 4500, '3-FACHE LOSE TOLEDO SC', 'TROPHY_TYPE_TREBLE_LOTTERY_TICKETS', 'TREBLE_LOTTERY_TICKETS', 'Mit jedem verkauften Toledo erhalten Sie sofort 3 Lose und können direkt an der Slot Machine spielen.', null,
                   null, null, null, null, null, null, null, null, 1);
  
  insertTrophySaleEvalGroup(2000110,
            4500,  
            20001,
            null,
            2001,
            4,
            to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            4);
  
  insertTrophySaleEvalGroup(2000210,
            4500,  
            20002,
            null,
            2002,
            4,
            to_date('2014-04-15 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-05 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            4);         

  commit;
end;




