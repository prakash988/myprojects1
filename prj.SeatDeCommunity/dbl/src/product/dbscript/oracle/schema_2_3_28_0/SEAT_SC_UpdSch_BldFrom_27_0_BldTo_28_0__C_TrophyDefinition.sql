/*
  This script creates new trophies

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
        aOnlyWonTrophyVisible IN int,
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
      ONLY_WON_TROPHY_VISIBLE,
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
      aOnlyWonTrophyVisible,
      aSortOrder
    );
  end; 
  
begin

 insertMultiplierTrophy(4700, 'CAR_IBIZA_30Y', null, null, 2, 1, 0);
 insertTrophyCondition(470001, 4700, 'CM', '6J13E4', null, null, 1);
 insertTrophyCondition(470002, 4700, 'CM', '6J13J4', null, null, 1);
 insertTrophyCondition(470003, 4700, 'PR', 'P23', null, null, 1);
  
 insertTrophyStep(4701, 4700, '3-FACHE PUNKTZAHL IBIZA 30 YEARS', 'TROPHY_TYPE_TREBLE_POINTS', 'TREBLE_POINTS', 'Das lohnt sich für Sie: Für jedes verkaufte Sondermodell Ibiza 30 Years erhalten Sie die 3-fache Punktzahl.', null,
                   null, null, null, null, null, null, null, null, 1);
                   
 insertTrophySaleEvalGroup(2000111,
            4700,  
            20001,
            null,
            null,
            3,
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            5);
  
  insertTrophySaleEvalGroup(2000211,
            4700,  
            20002,
            null,
            null,
            3,
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            5);
            
  insertMultiplierTrophy(4800, 'CAR_IBIZA_30Y', null, null, 2, 0, 1);
  insertTrophyCondition(480001, 4800, 'CM', '6J13E4', null, null, 1);
  insertTrophyCondition(480002, 4800, 'CM', '6J13J4', null, null, 1);
  insertTrophyCondition(480003, 4800, 'PR', 'P23', null, null, 1);
   
  insertTrophyStep(4801, 4800, '3-FACHE LOSE IBIZA 30 YEARS', 'TROPHY_TYPE_TREBLE_LOTTERY_TICKETS', 'TREBLE_LOTTERY_TICKETS', 'Mit jedem verkauften Sondermodell Ibiza 30 Years erhalten Sie sofort 3 Lose und können direkt an der Slot Machine spielen.', null,
                   null, null, null, null, null, null, null, null, 1);
  
  insertTrophySaleEvalGroup(2000112,
            4800,  
            20001,
            null,
            2001,
            4,
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            5);
  
  insertTrophySaleEvalGroup(2000212,
            4800,  
            20002,
            null,
            2002,
            4,
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            5);         

commit;
end;