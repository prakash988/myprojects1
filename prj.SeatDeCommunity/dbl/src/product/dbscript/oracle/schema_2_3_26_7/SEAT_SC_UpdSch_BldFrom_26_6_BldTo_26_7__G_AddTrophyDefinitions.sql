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
  delete from  DSC_TROPHY_EVALUATION where TROPHY_STEP_ID in (select TROPHY_STEP_ID from DSC_TROPHY_STEP where TROPHY_ID in (3900, 4100, 4300, 4500));
  delete from  DSC_TROPHY_SALE_EVALUATION where TROPHY_SE_GROUP_ID in (select TROPHY_SE_GROUP_ID from DSC_TROPHY_SE_GROUP where TROPHY_ID in (3900, 4100, 4300, 4500));
  delete from  DSC_TROPHY_SE_GROUP where TROPHY_ID in (3900, 4100, 4300, 4500);
  delete from  DSC_TROPHY_CONDITION where TROPHY_ID in (3900, 4100, 4300, 4500);
  delete from  DSC_TROPHY_STEP where TROPHY_ID in (3900, 4100, 4300, 4500);
  delete from  DSC_MULTIPLIER_TROPHY where TROPHY_ID in (3900, 4100, 4300, 4500);
  delete from  DSC_TROPHY where TROPHY_ID in (3900, 4100, 4300, 4500);
  

 /* Trophy: "Leon - 3x points" */
  insertMultiplierTrophy(4100, 'CAR_LEON', null, null, 2, 1, 0);
  insertTrophyCondition(410001, 4100, 'CL', '5F1', null, null, 1);
  
  insertTrophyStep(4101, 4100, '3-FACHE PUNKTZAHL LEON 5-TÜRER', 'TROPHY_TYPE_TREBLE_POINTS', 'TREBLE_POINTS', 'Das lohnt sich für Sie: Für jeden verkauften Leon 5-Türer erhalten Sie die 3-fache Punktzahl.', null,
                   null, null, null, null, null, null, null, null, 1);
  
  insertTrophySaleEvalGroup(2000106,
            4100,  
            20001,
            null,
            null,
            3,
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            4);
  
  insertTrophySaleEvalGroup(2000206,
            4100,  
            20002,
            null,
            null,
            3,
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            4);


 /* Trophy: "LEON - 3x lottery tickets" */
  insertMultiplierTrophy(4500, 'CAR_LEON', null, null, 2, 0, 1);
  insertTrophyCondition(450001, 4500, 'CL', '5F1', null, null, 1);
   
  insertTrophyStep(4501, 4500, '3-FACHE LOSE LEON 5-TÜRER', 'TROPHY_TYPE_TREBLE_LOTTERY_TICKETS', 'TREBLE_LOTTERY_TICKETS', 'Mit jedem verkauften Leon 5-Türer  erhalten Sie sofort 3 Lose und können direkt an der Slot Machine spielen.', null,
                   null, null, null, null, null, null, null, null, 1);
  
  insertTrophySaleEvalGroup(2000110,
            4500,  
            20001,
            null,
            2001,
            4,
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            4);
  
  insertTrophySaleEvalGroup(2000210,
            4500,  
            20002,
            null,
            2002,
            4,
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2014-07-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            4);         


  
  update DSC_TROPHY_STEP set TROPHY_STEP_NAME_FORMATTED='3-FACHE PUNKTZAHL<br />LEON 5-TÜRER' where TROPHY_STEP_ID =4101;
 
  commit;
end;




