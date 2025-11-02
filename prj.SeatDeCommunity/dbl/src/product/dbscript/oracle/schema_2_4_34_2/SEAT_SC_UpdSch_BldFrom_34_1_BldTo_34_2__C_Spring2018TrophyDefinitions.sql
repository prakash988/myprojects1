/*
  New trophy definition

  (c) 2018 Baader Computer, Roman Kunovsky
*/


SET SERVEROUTPUT ON size 1000000;

declare

-- car trophy
  procedure insertCarTrophy(aTrophyId IN int,  
        aTrophyImageCode IN varchar2,
        aTrophyName IN varchar2,
        aTrophyCode IN varchar2,
        aTrophyConditionMode in char) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_IMAGE_CODE,
      TROPHY_NAME,
      TROPHY_CODE,
      TROPHY_CONDITION_MODE
    )
    values (
      aTrophyId,
      'C',
      aTrophyImageCode,
      aTrophyName,
      aTrophyCode,
      aTrophyConditionMode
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
        aTrophyConditionMode IN char,
        aMultiplier IN number,
        aMultiplyPoints IN int,
        aMultiplyCoins IN int,
        aMultiplyLotteryTickets IN int) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_IMAGE_CODE,
      TROPHY_NAME,
      TROPHY_CODE,
      TROPHY_CONDITION_MODE
    )
    values (
      aTrophyId,
      'M',
      aTrophyImageCode,
      aTrophyName,
      aTrophyCode,
      aTrophyConditionMode
    );
    
    insert into DSC_MULTIPLIER_TROPHY (
      TROPHY_ID,
      MULTIPLIER,
      MULTIPLY_POINTS,
      MULTIPLY_COINS,
      MULTIPLY_LOTTERY_TICKETS
    )
    values (
      aTrophyId,
      aMultiplier,
      aMultiplyPoints,
      aMultiplyCoins,
      aMultiplyLotteryTickets
    );
    
  end; 
  
  
-- increment trophy 
  procedure insertIncrementTrophy(aTrophyId IN int,  
        aTrophyImageCode IN varchar2,
        aTrophyName IN varchar2,
        aTrophyCode IN varchar2,
        aTrophyConditionMode IN char,
        aIncrementValue IN int,
        aIncrementPoints IN int,
        aIncrementCoins IN int,
        aIncrementLotteryTickets IN int) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_IMAGE_CODE,
      TROPHY_NAME,
      TROPHY_CODE,
      TROPHY_CONDITION_MODE
    )
    values (
      aTrophyId,
      'I',
      aTrophyImageCode,
      aTrophyName,
      aTrophyCode,
      aTrophyConditionMode
    );
    
    insert into DSC_INCREMENT_TROPHY (
      TROPHY_ID,
      INCREMENT_VALUE,
      INCREMENT_POINTS,
      INCREMENT_COINS,
      INCREMENT_LOTTERY_TICKETS
    )
    values (
      aTrophyId,
      aIncrementValue,
      aIncrementPoints,
      aIncrementCoins,
      aIncrementLotteryTickets
    );
  
  end; 

 -- comparative trophy 
  procedure insertComparativeTrophy(aTrophyId IN int,  
        aTrophyImageCode IN varchar2,
        aTrophyName IN varchar2,
        aTrophyCode IN varchar2,
        aTrophyConditionMode IN char,
        aTrophyComparisonType IN char) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_IMAGE_CODE,
      TROPHY_NAME,
      TROPHY_CODE,
      TROPHY_CONDITION_MODE
    )
    values (
      aTrophyId,
      '0',
      aTrophyImageCode,
      aTrophyName,
      aTrophyCode,
      aTrophyConditionMode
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
  
 -- agreement trophy 
  procedure insertAgreementTrophy(aTrophyId IN int,  
        aTrophyImageCode IN varchar2,
        aTrophyName IN varchar2,
        aTrophyCode IN varchar2,
        aAgreementId IN int,
        aAgreementDate IN date) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_IMAGE_CODE,
      TROPHY_NAME,
      TROPHY_CODE,
      TROPHY_CONDITION_MODE
    )
    values (
      aTrophyId,
      'A',
      aTrophyImageCode,
      aTrophyName,
      aTrophyCode,
      'A'
    );
    
    insert into DSC_AGREEMENT_TROPHY (
      TROPHY_ID,
      AGREEMENT_ID,
      AGREEMENT_DATE
    )
    values (
      aTrophyId,
      aAgreementId,
      aAgreementDate
    );
    
  end;   

 -- replica trophy
 
  procedure insertReplicaTrophy(aTrophyId IN int,  
        aTrophyImageCode IN varchar2,
        aTrophyName IN varchar2,
        aTrophyCode IN varchar2,
        replicatePoins IN int,
        replicateCoins IN int) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_IMAGE_CODE,
      TROPHY_NAME,
      TROPHY_CODE,
      TROPHY_CONDITION_MODE
    )
    values (
      aTrophyId,
      'R',
      aTrophyImageCode,
      aTrophyName,
      aTrophyCode,
      'A'
    );
    
    insert into DSC_REPLICA_TROPHY (
      TROPHY_ID,
      REPLICATE_POINTS,
      REPLICATE_COINS
    )
    values (
      aTrophyId,
      replicatePoins,
      replicateCoins
    );
    
  end; 
  
 -- custom trophy 
  procedure insertCustomTrophy(aTrophyId IN int,  
        aTrophyImageCode IN varchar2,
        aTrophyName IN varchar2,
        aTrophyCode IN varchar2,
        aTrophyConditionMode IN char,
        aCustomTrophyCode IN varchar2) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_IMAGE_CODE,
      TROPHY_NAME,
      TROPHY_CODE,
      TROPHY_CONDITION_MODE
    )
    values (
      aTrophyId,
      'U',
      aTrophyImageCode,
      aTrophyName,
      aTrophyCode,
      aTrophyConditionMode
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
        aTrophyStepAward IN nvarchar2,
        aTrophyLimit IN int,
        aCount IN int,
        aPercentage IN number,
        aPoints IN int,
        aCoins IN int,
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
      TROPHY_STEP_AWARD,
      TROPHY_LIMIT,
      COUNT,
      PERCENTAGE,
      POINTS,
      COINS,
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
      aTrophyStepAward,
      aTrophyLimit,
      aCount,
      aPercentage,
      aPoints,
      aCoins,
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
  insertMultiplierTrophy(6020, 'SEAT_LOGO', null, null, 'A', 1, 1, 1, 0);  
  insertTrophyCondition(602001, 6020, 'EL', '*CUPRA*', null, null, 1);
  
  insertTrophyStep(6021, 6020, 'CUPRA BOOST', 'TROPHY_TYPE_DOUBLE_POINTS_AND_COINS', 'CUPRA_BOOST', 'Doppelte Punkte ' || '&' || ' Doppelte Coins', null, null,
                   null, null, null, null, null, null, null, null, null, 1);                 
  
  insertTrophySaleEvalGroup(5200101,
            6020,  
            52001,
            null,
            7001,
            1,
            to_date('2018-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2018-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2018-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2018-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            1);       
  insertTrophySaleEvalGroup(5200201,
            6020,  
            52002,
            null,
            7002,
            1,
            to_date('2018-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2018-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2018-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2018-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            1);


  insertMultiplierTrophy(6030, 'SEAT_LOGO', null, null, 'A', 1, 1, 1, 0);  
  insertTrophyCondition(603001, 6030, 'CF', 'D', null, null, 1);
  
  insertTrophyStep(6031, 6030, 'DIESEL BOOST', 'TROPHY_TYPE_DOUBLE_POINTS_AND_COINS', 'DIESEL_BOOST', 'Doppelte Punkte ' || '&' || ' Doppelte Coins', null, null,
                   null, null, null, null, null, null, null, null, null, 1);                 
  
  insertTrophySaleEvalGroup(5200102,
            6030,  
            52001,
            null,
            7001,
            1,
            to_date('2018-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2018-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2018-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2018-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            2);       
  insertTrophySaleEvalGroup(5200202,
            6030,  
            52002,
            null,
            7002,
            1,
            to_date('2018-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2018-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2018-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2018-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            2);


  insertMultiplierTrophy(6040, 'SEAT_LOGO', null, null, 'A', 1, 1, 1, 0);  
  insertTrophyCondition(604001, 6040, 'CF', 'G', null, null, 1);
  
  insertTrophyStep(6041, 6040, 'CNG BOOST', 'TROPHY_TYPE_DOUBLE_POINTS_AND_COINS', 'CNG_BOOST', 'Doppelte Punkte ' || '&' || ' Doppelte Coins', null, null,
                   null, null, null, null, null, null, null, null, null, 1);                 
  
  insertTrophySaleEvalGroup(5200103,
            6040,  
            52001,
            null,
            7001,
            1,
            to_date('2018-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2018-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2018-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2018-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            3);       
  insertTrophySaleEvalGroup(5200203,
            6040,  
            52002,
            null,
            7002,
            1,
            to_date('2018-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2018-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2018-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2018-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            3);

commit;
end;




