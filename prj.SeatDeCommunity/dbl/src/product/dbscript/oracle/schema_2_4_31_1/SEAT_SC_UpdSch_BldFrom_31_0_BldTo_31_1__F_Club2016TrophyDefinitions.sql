/*
  New trophy definition

  (c) 2016 Baader Computer, Jiri Pergl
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
  
  
-- increment trophy 
  procedure insertIncrementTrophy(aTrophyId IN int,  
        aTrophyImageCode IN varchar2,
        aTrophyName IN varchar2,
        aTrophyCode IN varchar2,
        aIncrementValue IN int,
        aIncrementPoints IN int,
        aIncrementLotteryTickets IN int) is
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
      'I',
      aTrophyImageCode,
      aTrophyName,
      aTrophyCode
    );
    
    insert into DSC_INCREMENT_TROPHY (
      TROPHY_ID,
      INCREMENT_VALUE,
      INCREMENT_POINTS,
      INCREMENT_LOTTERY_TICKETS
    )
    values (
      aTrophyId,
      aIncrementValue,
      aIncrementPoints,
      aIncrementLotteryTickets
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
  
  update DSC_TROPHY_SE_GROUP
  set TROPHY_GROUP_NUMBER = 2
  where TROPHY_ID in (5400, 5410);
  

  insertIncrementTrophy(5500, 'DESY_LOGO', null, null, 4, 1, 0);  
  insertTrophyCondition(550001, 5500, 'RT', 'D', null, null, 1);
  
  insertTrophyStep(5501, 5500, 'DESY-BESTELLUNG', 'TROPHY_TYPE_POINTS', null, 'Für jede in DeSy zugeordnete Bestellung erhalten Sie 4 Punkte zusätzlich', null,
                   null, null, null, null, null, null, null, null, 1);
                   
  insertTrophySaleEvalGroup(3900102,
            5500,  
            39001,
            null,
            null,
            1,
            to_date('2016-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2016-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2016-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2016-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            1);

  insertIncrementTrophy(5510, 'DESY_LOGO', null, null, 4, 1, 0);  
  insertTrophyCondition(551001, 5510, 'RT', 'D', null, null, 1);
  
  insertTrophyStep(5511, 5510, 'DESY-BESTELLUNG', 'TROPHY_TYPE_POINTS', null, 'Für jede in DeSy zugeordnete Bestellung erhalten Sie 4 Punkte zusätzlich', null,
                   null, null, null, null, null, null, null, null, 1);
                   
  insertTrophySaleEvalGroup(3900202,
            5510,  
            39002,
            null,
            null,
            1,
            to_date('2016-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2016-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2016-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2016-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            1);


  insertMultiplierTrophy(5600, 'CAR_ATECA', null, null, 1, 1, 0);  
  insertTrophyCondition(560001, 5600, 'IP', null, null, 1, 1);
  
  insertTrophyStep(5601, 5600, 'ATECA-VORVERKAUF', 'TROPHY_TYPE_DOUBLE_POINTS', null, 'Sie erhalten die doppelte Punktzahl für diesen Verkauf', null,
                   null, null, null, null, null, null, null, null, 1);
                   
  insertTrophySaleEvalGroup(3900103,
            5600,  
            39001,
            null,
            null,
            1,
            to_date('2016-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2016-05-15 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2016-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2016-05-19 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            2);

  insertMultiplierTrophy(5610, 'CAR_ATECA', null, null, 1, 1, 0);  
  insertTrophyCondition(561001, 5610, 'IP', null, null, 1, 1);
  
  insertTrophyStep(5611, 5610, 'ATECA-VORVERKAUF', 'TROPHY_TYPE_DOUBLE_POINTS', null, 'Sie erhalten die doppelte Punktzahl für diesen Verkauf', null,
                   null, null, null, null, null, null, null, null, 1);
                   
  insertTrophySaleEvalGroup(3900203,
            5610,  
            39002,
            null,
            null,
            1,
            to_date('2016-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2016-05-15 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2016-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2016-05-19 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            2);

  commit;
end;




