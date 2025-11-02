/*
  Updates trophy definition

  (c) 2019 Baader Computer, Simon Kohout
*/


SET SERVEROUTPUT ON size 1000000;

declare

-- car trophy
  procedure insertCarTrophy(
        aTrophyId IN int,  
        aTrophyName IN varchar2,
        aTrophyCode IN varchar2,
        aTrophyConditionMode in char) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_NAME,
      TROPHY_CODE,
      TROPHY_CONDITION_MODE
    )
    values (
      aTrophyId,
      'C',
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
      TROPHY_NAME,
      TROPHY_CODE,
      TROPHY_CONDITION_MODE
    )
    values (
      aTrophyId,
      'M',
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
      TROPHY_NAME,
      TROPHY_CODE,
      TROPHY_CONDITION_MODE
    )
    values (
      aTrophyId,
      'I',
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
        aTrophyName IN varchar2,
        aTrophyCode IN varchar2,
        aTrophyConditionMode IN char,
        aTrophyComparisonType IN char) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_NAME,
      TROPHY_CODE,
      TROPHY_CONDITION_MODE
    )
    values (
      aTrophyId,
      '0',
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
        aTrophyName IN varchar2,
        aTrophyCode IN varchar2,
        aAgreementId IN int,
        aAgreementDate IN date) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_NAME,
      TROPHY_CODE,
      TROPHY_CONDITION_MODE
    )
    values (
      aTrophyId,
      'A',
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
        aTrophyName IN varchar2,
        aTrophyCode IN varchar2,
        replicatePoins IN int,
        replicateCoins IN int) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_NAME,
      TROPHY_CODE,
      TROPHY_CONDITION_MODE
    )
    values (
      aTrophyId,
      'R',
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
        aTrophyName IN varchar2,
        aTrophyCode IN varchar2,
        aTrophyConditionMode IN char,
        aCustomTrophyCode IN varchar2) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_NAME,
      TROPHY_CODE,
      TROPHY_CONDITION_MODE
    )
    values (
      aTrophyId,
      'U',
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
  procedure insertTrophyStep(
        aTrophyStepId IN int,
        aTrophyId IN int,  
        aTrophyImageId IN int, 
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
      TROPHY_IMAGE_ID,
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
      aTrophyImageId,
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
        aFirstRegistrationStartDate IN date,
        aFirstRegistrationEndDate IN date,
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
      FIRST_REGISTRATION_START_DATE,
      FIRST_REGISTRATION_END_DATE,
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
      aFirstRegistrationStartDate,
      aFirstRegistrationEndDate,
      aOnlyWonTrophyVisible,
      aSortOrder
    );
  end; 
  
  -- prize definition
  
  procedure insertPrizeDefintion(
        aPrizeDefinitionId IN int,
        aTrophySaleEvaluationGroupId IN int,
        aYear IN int,
        aPrizeName IN varchar2,
        aPrizeCode in varchar2,
        aPrice in number,
        aPrizeAvailableAt in date,
        aPrizeRefusalDeadlineType in char,
        aRefusalDeadline in date,
        aRefusalDeadlinePeriod in number) is
  begin
     insert into DSC_PRIZE_DEFINITION(
        prize_definition_id,
        trophy_se_group_id,
        year,
        prize_name,
        prize_code,
        prize_type,
        price,
        prize_count,
        is_prize_split_possible,
        prize_available_at,
        prize_refusal_deadline_type,
        refusal_decision_period,
        refusal_deadline)
    values(
        aPrizeDefinitionId,
        aTrophySaleEvaluationGroupId,
        aYear,
        aPrizeName,
        aPrizeCode,
        'T',
        aPrice,
        1,
        0,
        aPrizeAvailableAt,
        aPrizeRefusalDeadlineType,
        aRefusalDeadlinePeriod,
        aRefusalDeadline);
  end;   

-- image
  
procedure insertImage(aImageId Number, aFileName VarChar2, aResourceDataId Number, aResponsiveImageId Number, aImageWidth Integer, aImageHeight Integer) IS
begin
  insert into DRE_IMAGE (
    IMAGE_ID,
    FILE_NAME,
    TEMPORAL
  )
  values (
    aImageId,
    aFileName,
    0
  );
  
  insert into DRE_RESOURCE_DATA (
    RESOURCE_DATA_ID,
    RESOURCE_DATA_FORMAT_TYPE,
    DATA_SIZE,
    STORED_DATA_SIZE
  )
  values (
    aResourceDataId,
    'B',
    0,
    0
  );
  
  insert into DRE_RESPONSIVE_IMAGE (
    RESPONSIVE_IMAGE_ID,
    IMAGE_ID,
    RESOURCE_DATA_ID,
    IMAGE_TYPE,
    WIDTH,
    HEIGHT
  )
  values (
    aResponsiveImageId,
    aImageId,
    aResourceDataId,
    'O',
    aImageWidth,
    aImageHeight
  );

  return;
end;

begin

  insertCarTrophy(6100, null, null, 'A');  
   
  insertTrophyCondition(610001, 6100, 'CC', 'PRIVAT', null, null, 1);
  insertTrophyCondition(610002, 6100, 'CC', 'GK9000', null, null, 1);
  insertTrophyCondition(610003, 6100, 'CC', 'SA3000', null, null, 1);
  insertTrophyCondition(610004, 6100, 'CC', 'SA7000', null, null, 1);
  insertTrophyCondition(610005, 6100, 'CC', 'SA8100', null, null, 1);
  
  insertTrophyCondition(610006, 6100, 'CL', 'KN2', null, null, 1);
  
  insertImage(61010,'KUNDENAUFTRÄGE JUNI',61010,61010,222,380);
  insertTrophyStep(6101, 6100,61010, 'KUNDENAUFTRÄGE JUNI', 'TROPHY_TYPE_BONUS', null, 'Verkäuferprovision zählt einmalig bei Erreichen der Trophäe', null, null,
                   1, null, null, null, 100, 'C', null, null, null, 1);                 
  
  insertTrophySaleEvalGroup(
            5400101,
            6100,  
            54001,
            null,
            null,
            1,
            to_date('2019-06-11 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2019-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            null,
            null,
            to_date('2019-06-11 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2019-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            1);
  insertPrizeDefintion(1000,5400101,2019,'100 € Einkaufsgutschein','T_2019_KUNDENAUFTRAGEJUNI100_1',100,to_date('2020-01-07 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),'D',null,7);
       
      
  insertCarTrophy(6110, null, null, 'A');  
  insertTrophyCondition(611001, 6110, 'CC', 'GK9000', null, null, 1);

  insertTrophyCondition(611002, 6110, 'CN', 'Fleetpool GmbH', null, null, 0);
  insertTrophyCondition(611003, 6110, 'CN', 'PS-Leasing GmbH', null, null, 0);
  
  insertTrophyCondition(611004, 6110, 'CL', 'KN2', null, null, 1);

  insertImage(61110,'KUNDENAUFTRÄGE JUNI',61110,61110,222,380);
  insertTrophyStep(6111, 6110,61110, 'KUNDENAUFTRÄGE JUNI', 'TROPHY_TYPE_BONUS', null, 'Verkäuferprovision zählt einmalig bei Erreichen der Trophäe', null, null,
                   1, null, null, null, 100, 'C', null, null, null, 1);                 
          
            
  insertTrophySaleEvalGroup(
            5400201,
            6110,  
            54002,
            null,
            null,
            1,
            to_date('2019-06-11 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2019-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            null,
            null,
            to_date('2019-06-11 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2019-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            1);
            
  insertPrizeDefintion(1001,5400201,2019,'100 € Einkaufsgutschein','T_2019_KUNDENAUFTRAGEJUNI100_2',100,to_date('2020-01-07 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),'D',null,7);            

commit;

end;