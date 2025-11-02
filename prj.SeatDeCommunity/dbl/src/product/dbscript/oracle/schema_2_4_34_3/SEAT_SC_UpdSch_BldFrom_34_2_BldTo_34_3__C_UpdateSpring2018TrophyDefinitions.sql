/*
  Updates trophy definition

  (c) 2018 Baader Computer, Simon Kohout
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

delete from dsc_trophy_condition where trophy_condition_id=602001;
delete from dsc_trophy_condition where trophy_condition_id=603001;
delete from dsc_trophy_condition where trophy_condition_id=604001;

/* Cupra */

insertTrophyCondition(602001,6020, 'CM', '5F16CX', null, null, 1);
insertTrophyCondition(602002,6020, 'CM', '5F86GX', null, null, 1);
insertTrophyCondition(602003,6020, 'CM', '5F86GY', null, null, 1);
insertTrophyCondition(602004,6020, 'CM', '5F86GT', null, null, 1);
insertTrophyCondition(602005,6020, 'CM', '5F16GX', null, null, 1);
insertTrophyCondition(602006,6020, 'CM', '5F16GY', null, null, 1);
insertTrophyCondition(602007,6020, 'CM', '5F56GX', null, null, 1);
insertTrophyCondition(602008,6020, 'CM', '5F56GY', null, null, 1);


/* Diesel */

insertTrophyCondition(603001,6030, 'CM', 'KH71MX', null, null, 1);
insertTrophyCondition(603002,6030, 'CM', 'KH72MX', null, null, 1);
insertTrophyCondition(603003,6030, 'CM', 'KH72PU', null, null, 1);
insertTrophyCondition(603004,6030, 'CM', 'KH74PU', null, null, 1);
insertTrophyCondition(603005,6030, 'CM', 'KH74RS', null, null, 1);
insertTrophyCondition(603006,6030, 'CM', 'KH75PU', null, null, 1);
insertTrophyCondition(603007,6030, 'CM', 'KH75RS', null, null, 1);
insertTrophyCondition(603008,6030, 'CM', '71115X', null, null, 1);
insertTrophyCondition(603009,6030, 'CM', '71115Y', null, null, 1);
insertTrophyCondition(603010,6030, 'CM', '71125X', null, null, 1);
insertTrophyCondition(603011,6030, 'CM', '71125Y', null, null, 1);
insertTrophyCondition(603012,6030, 'CM', '71125U', null, null, 1);
insertTrophyCondition(603013,6030, 'CM', '71127X', null, null, 1);
insertTrophyCondition(603014,6030, 'CM', '71127Y', null, null, 1);
insertTrophyCondition(603015,6030, 'CM', '71127T', null, null, 1);
insertTrophyCondition(603016,6030, 'CM', '71145X', null, null, 1);
insertTrophyCondition(603017,6030, 'CM', '71145Y', null, null, 1);
insertTrophyCondition(603018,6030, 'CM', '71145U', null, null, 1);
insertTrophyCondition(603019,6030, 'CM', '71147X', null, null, 1);
insertTrophyCondition(603020,6030, 'CM', '71147Y', null, null, 1);
insertTrophyCondition(603021,6030, 'CM', '71147T', null, null, 1);
insertTrophyCondition(603022,6030, 'CM', 'KJ11QV', null, null, 1);
insertTrophyCondition(603023,6030, 'CM', 'KJ12QV', null, null, 1);
insertTrophyCondition(603024,6030, 'CM', 'KJ12GV', null, null, 1);
insertTrophyCondition(603025,6030, 'CM', 'KJ12GZ', null, null, 1);
insertTrophyCondition(603026,6030, 'CM', 'KJ12HX', null, null, 1);
insertTrophyCondition(603027,6030, 'CM', 'KJ14QV', null, null, 1);
insertTrophyCondition(603028,6030, 'CM', 'KJ14GV', null, null, 1);
insertTrophyCondition(603029,6030, 'CM', 'KJ14GZ', null, null, 1);
insertTrophyCondition(603030,6030, 'CM', 'KJ14HX', null, null, 1);
insertTrophyCondition(603031,6030, 'CM', 'KJ15GV', null, null, 1);
insertTrophyCondition(603032,6030, 'CM', 'KJ15GZ', null, null, 1);
insertTrophyCondition(603033,6030, 'CM', 'KJ15HX', null, null, 1);
insertTrophyCondition(603034,6030, 'CM', 'KJ71GV', null, null, 1);
insertTrophyCondition(603035,6030, 'CM', 'KJ72GV', null, null, 1);
insertTrophyCondition(603036,6030, 'CM', 'KJ72GZ', null, null, 1);
insertTrophyCondition(603037,6030, 'CM', 'KJ72HX', null, null, 1);
insertTrophyCondition(603038,6030, 'CM', 'KJ74GV', null, null, 1);
insertTrophyCondition(603039,6030, 'CM', 'KJ74GZ', null, null, 1);
insertTrophyCondition(603040,6030, 'CM', 'KJ74HX', null, null, 1);
insertTrophyCondition(603041,6030, 'CM', 'KJ75HX', null, null, 1);
insertTrophyCondition(603042,6030, 'CM', '5F119V', null, null, 1);
insertTrophyCondition(603043,6030, 'CM', '5F129V', null, null, 1);
insertTrophyCondition(603044,6030, 'CM', '5F129Z', null, null, 1);
insertTrophyCondition(603045,6030, 'CM', '5F12PX', null, null, 1);
insertTrophyCondition(603046,6030, 'CM', '5F14PX', null, null, 1);
insertTrophyCondition(603047,6030, 'CM', '5F14PY', null, null, 1);
insertTrophyCondition(603048,6030, 'CM', '5F14TX', null, null, 1);
insertTrophyCondition(603049,6030, 'CM', '5F14TY', null, null, 1);
insertTrophyCondition(603050,6030, 'CM', '5F15PX', null, null, 1);
insertTrophyCondition(603051,6030, 'CM', '5F15PY', null, null, 1);
insertTrophyCondition(603052,6030, 'CM', '5F15TX', null, null, 1);
insertTrophyCondition(603053,6030, 'CM', '5F15TY', null, null, 1);
insertTrophyCondition(603054,6030, 'CM', '5F529V', null, null, 1);
insertTrophyCondition(603055,6030, 'CM', '5F55PX', null, null, 1);
insertTrophyCondition(603056,6030, 'CM', '5F55PY', null, null, 1);
insertTrophyCondition(603057,6030, 'CM', '5F55TX', null, null, 1);
insertTrophyCondition(603058,6030, 'CM', '5F55TY', null, null, 1);
insertTrophyCondition(603059,6030, 'CM', '5F819V', null, null, 1);
insertTrophyCondition(603060,6030, 'CM', '5F829V', null, null, 1);
insertTrophyCondition(603061,6030, 'CM', '5F829Z', null, null, 1);
insertTrophyCondition(603062,6030, 'CM', '5F822X', null, null, 1);
insertTrophyCondition(603063,6030, 'CM', '5F822U', null, null, 1);
insertTrophyCondition(603064,6030, 'CM', '5F822S', null, null, 1);
insertTrophyCondition(603065,6030, 'CM', '5F842X', null, null, 1);
insertTrophyCondition(603066,6030, 'CM', '5F842Y', null, null, 1);
insertTrophyCondition(603067,6030, 'CM', '5F842U', null, null, 1);
insertTrophyCondition(603068,6030, 'CM', '5F842S', null, null, 1);
insertTrophyCondition(603069,6030, 'CM', '5F84TX', null, null, 1);
insertTrophyCondition(603070,6030, 'CM', '5F84TY', null, null, 1);
insertTrophyCondition(603071,6030, 'CM', '5F852X', null, null, 1);
insertTrophyCondition(603072,6030, 'CM', '5F852Y', null, null, 1);
insertTrophyCondition(603073,6030, 'CM', '5F85TX', null, null, 1);
insertTrophyCondition(603074,6030, 'CM', '5F85TY', null, null, 1);
insertTrophyCondition(603075,6030, 'CM', '5F889V', null, null, 1);
insertTrophyCondition(603076,6030, 'CM', '5F882U', null, null, 1);
insertTrophyCondition(603077,6030, 'CM', '5F882S', null, null, 1);
insertTrophyCondition(603078,6030, 'CM', '5F88TT', null, null, 1);
insertTrophyCondition(603079,6030, 'CM', 'KG329V', null, null, 1);
insertTrophyCondition(603080,6030, 'CM', 'KG349V', null, null, 1);


/* CNG */

insertTrophyCondition(604001,6040, 'CM', 'KJ11MV', null, null, 1);
insertTrophyCondition(604002,6040, 'CM', 'KJ12MV', null, null, 1);
insertTrophyCondition(604003,6040, 'CM', 'KJ14MV', null, null, 1);
insertTrophyCondition(604004,6040, 'CM', 'KJ15MV', null, null, 1);
insertTrophyCondition(604005,6040, 'CM', '5F12MX', null, null, 1);
insertTrophyCondition(604006,6040, 'CM', '5F12MZ', null, null, 1);
insertTrophyCondition(604007,6040, 'CM', '5F82MX', null, null, 1);
insertTrophyCondition(604008,6040, 'CM', '5F82MZ', null, null, 1);
insertTrophyCondition(604009,6040, 'CM', 'KF11CV', null, null, 1);
insertTrophyCondition(604010,6040, 'CM', 'KF12CV', null, null, 1);
insertTrophyCondition(604011,6040, 'CM', 'KF14CV', null, null, 1);

commit;
end;