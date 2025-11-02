/*
  New trophy definition

  (c) 2013 Baader Computer, Roman Kunovsky
*/

SET SERVEROUTPUT ON size 1000000;

declare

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

  delete from  DSC_TROPHY_SE_GROUP where TROPHY_ID >= 2100;
  delete from DSC_TROPHY_CONDITION where TROPHY_ID >= 2100;
  delete from DSC_TROPHY_STEP where TROPHY_ID >= 2100;
  delete from DSC_CAR_TROPHY where TROPHY_ID >= 2100;
  delete from DSC_COMPARATIVE_TROPHY where TROPHY_ID >= 2100;
  delete from DSC_TROPHY where TROPHY_ID >= 2100;
   
  /* Private: 2 Small-Fleet verkauft */ 
   
  insertCarTrophy(2100, null, null, null);
  insertTrophyCondition(210001, 2100, 'CC', 'GK9000', null, null, 1);
  insertTrophyStep(2101, 2100, '2 SMALL-FLEET VERKAUFT IN MÄRZ', null, null, null, null,
                   2, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100101,
            2100,  
            11001,
            null,
            null,
            1,
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
   
  insertCarTrophy(2110, null, null, null);
  insertTrophyCondition(211001, 2110, 'CC', 'GK9000', null, null, 1);
  insertTrophyStep(2111, 2110, '2 SMALL-FLEET VERKAUFT IN APRIL', null, null, null, null,
                   2, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100102,
            2110,  
            11001,
            null,
            null,
            1,
            to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            2);
   
  insertCarTrophy(2120, null, null, null);
  insertTrophyCondition(212001, 2120, 'CC', 'GK9000', null, null, 1);
  insertTrophyStep(2121, 2120, '2 SMALL-FLEET VERKAUFT IN MAI', null, null, null, null,
                   2, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100103,
            2120,  
            11001,
            null,
            null,
            1,
            to_date('2013-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            3);
   
  insertCarTrophy(2130, null, null, null);
  insertTrophyCondition(213001, 2130, 'CC', 'GK9000', null, null, 1);
  insertTrophyStep(2131, 2130, '2 SMALL-FLEET VERKAUFT IN JUNI', null, null, null, null,
                   2, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100104,
            2130,  
            11001,
            null,
            null,
            1,
            to_date('2013-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            4);
  
  insertCarTrophy(2140, null, null, null);
  insertTrophyCondition(214001, 2140, 'CC', 'GK9000', null, null, 1);
  insertTrophyStep(2141, 2140, '2 SMALL-FLEET VERKAUFT IN JULI', null, null, null, null,
                   2, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100105,
            2140,  
            11001,
            null,
            null,
            1,
            to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            5);
  
  /* Private: 3 Ibiza verkauft (Group #1) */
  
  insertCarTrophy(2200, null, null, null);
  insertTrophyCondition(220001, 2200, 'CL', '6J1', null, null, 1);
  insertTrophyCondition(220002, 2200, 'CL', '6J5', null, null, 1);
  insertTrophyCondition(220003, 2200, 'CL', '6J8', null, null, 1);
  insertTrophyStep(2201, 2200, '3 IBIZA VERKAUFT IN MÄRZ', null, null, null, null,
                   3, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100106,
            2200,  
            11001,
            110011,
            null,
            2,
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
     
  insertCarTrophy(2210, null, null, null);
  insertTrophyCondition(221001, 2210, 'CL', '6J1', null, null, 1);
  insertTrophyCondition(221002, 2210, 'CL', '6J5', null, null, 1);
  insertTrophyCondition(221003, 2210, 'CL', '6J8', null, null, 1);
  insertTrophyStep(2211, 2210, '3 IBIZA VERKAUFT IN APRIL', null, null, null, null,
                   3, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100107,
            2210,  
            11001,
            110011,
            null,
            2,
            to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            2);

  insertCarTrophy(2220, null, null, null);
  insertTrophyCondition(222001, 2220, 'CL', '6J1', null, null, 1);
  insertTrophyCondition(222002, 2220, 'CL', '6J5', null, null, 1);
  insertTrophyCondition(222003, 2220, 'CL', '6J8', null, null, 1);
  insertTrophyStep(2221, 2220, '3 IBIZA VERKAUFT IN MAI', null, null, null, null,
                   3, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100108,
            2220,  
            11001,
            110011,
            null,
            2,
            to_date('2013-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            3);
  
  insertCarTrophy(2230, null, null, null);
  insertTrophyCondition(223001, 2230, 'CL', '6J1', null, null, 1);
  insertTrophyCondition(223002, 2230, 'CL', '6J5', null, null, 1);
  insertTrophyCondition(223003, 2230, 'CL', '6J8', null, null, 1);
  insertTrophyStep(2231, 2230, '3 IBIZA VERKAUFT IN JUNI', null, null, null, null,
                   3, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100109,
            2230,  
            11001,
            110011,
            null,
            2,
            to_date('2013-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            4);

  insertCarTrophy(2240, null, null, null);
  insertTrophyCondition(224001, 2240, 'CL', '6J1', null, null, 1);
  insertTrophyCondition(224002, 2240, 'CL', '6J5', null, null, 1);
  insertTrophyCondition(224003, 2240, 'CL', '6J8', null, null, 1);
  insertTrophyStep(2241, 2240, '3 IBIZA VERKAUFT IN JULI', null, null, null, null,
                   3, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100110,
            2240,  
            11001,
            110011,
            null,
            2,
            to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            5);


  /* Private: 4 Ibiza verkauft (Group #2) */
  
  insertCarTrophy(2300, null, null, null);
  insertTrophyCondition(230001, 2300, 'CL', '6J1', null, null, 1);
  insertTrophyCondition(230002, 2300, 'CL', '6J5', null, null, 1);
  insertTrophyCondition(230003, 2300, 'CL', '6J8', null, null, 1);
  insertTrophyStep(2301, 2300, '4 IBIZA VERKAUFT IN MÄRZ', null, null, null, null,
                   4, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100111,
            2300,  
            11001,
            110012,
            null,
            3,
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
     
  insertCarTrophy(2310, null, null, null);
  insertTrophyCondition(231001, 2310, 'CL', '6J1', null, null, 1);
  insertTrophyCondition(231002, 2310, 'CL', '6J5', null, null, 1);
  insertTrophyCondition(231003, 2310, 'CL', '6J8', null, null, 1);
  insertTrophyStep(2311, 2310, '4 IBIZA VERKAUFT IN APRIL', null, null, null, null,
                   4, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100112,
            2310,  
            11001,
            110012,
            null,
            3,
            to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            2);

  insertCarTrophy(2320, null, null, null);
  insertTrophyCondition(232001, 2320, 'CL', '6J1', null, null, 1);
  insertTrophyCondition(232002, 2320, 'CL', '6J5', null, null, 1);
  insertTrophyCondition(232003, 2320, 'CL', '6J8', null, null, 1);
  insertTrophyStep(2321, 2320, '4 IBIZA VERKAUFT IN MAI', null, null, null, null,
                   4, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100113,
            2320,  
            11001,
            110012,
            null,
            3,
            to_date('2013-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            3);
  
  insertCarTrophy(2330, null, null, null);
  insertTrophyCondition(233001, 2330, 'CL', '6J1', null, null, 1);
  insertTrophyCondition(233002, 2330, 'CL', '6J5', null, null, 1);
  insertTrophyCondition(233003, 2330, 'CL', '6J8', null, null, 1);
  insertTrophyStep(2331, 2330, '4 IBIZA VERKAUFT IN JUNI', null, null, null, null,
                   4, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100114,
            2330,  
            11001,
            110012,
            null,
            3,
            to_date('2013-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            4);

  insertCarTrophy(2340, null, null, null);
  insertTrophyCondition(234001, 2340, 'CL', '6J1', null, null, 1);
  insertTrophyCondition(234002, 2340, 'CL', '6J5', null, null, 1);
  insertTrophyCondition(234003, 2340, 'CL', '6J8', null, null, 1);
  insertTrophyStep(2341, 2340, '4 IBIZA VERKAUFT IN JULI', null, null, null, null,
                   4, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100115,
            2340,  
            11001,
            110012,
            null,
            3,
            to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            5);


  /* Private: 5 Ibiza verkauft (Group #3) */
  
  insertCarTrophy(2400, null, null, null);
  insertTrophyCondition(240001, 2400, 'CL', '6J1', null, null, 1);
  insertTrophyCondition(240002, 2400, 'CL', '6J5', null, null, 1);
  insertTrophyCondition(240003, 2400, 'CL', '6J8', null, null, 1);
  insertTrophyStep(2401, 2400, '5 IBIZA VERKAUFT IN MÄRZ', null, null, null, null,
                   5, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100116,
            2400,  
            11001,
            110013,
            null,
            4,
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
     
  insertCarTrophy(2410, null, null, null);
  insertTrophyCondition(241001, 2410, 'CL', '6J1', null, null, 1);
  insertTrophyCondition(241002, 2410, 'CL', '6J5', null, null, 1);
  insertTrophyCondition(241003, 2410, 'CL', '6J8', null, null, 1);
  insertTrophyStep(2411, 2410, '5 IBIZA VERKAUFT IN APRIL', null, null, null, null,
                   5, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100117,
            2410,  
            11001,
            110013,
            null,
            4,
            to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            2);

  insertCarTrophy(2420, null, null, null);
  insertTrophyCondition(242001, 2420, 'CL', '6J1', null, null, 1);
  insertTrophyCondition(242002, 2420, 'CL', '6J5', null, null, 1);
  insertTrophyCondition(242003, 2420, 'CL', '6J8', null, null, 1);
  insertTrophyStep(2421, 2420, '5 IBIZA VERKAUFT IN MAI', null, null, null, null,
                   5, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100118,
            2420,  
            11001,
            110013,
            null,
            4,
            to_date('2013-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            3);
  
  insertCarTrophy(2430, null, null, null);
  insertTrophyCondition(243001, 2430, 'CL', '6J1', null, null, 1);
  insertTrophyCondition(243002, 2430, 'CL', '6J5', null, null, 1);
  insertTrophyCondition(243003, 2430, 'CL', '6J8', null, null, 1);
  insertTrophyStep(2431, 2430, '5 IBIZA VERKAUFT IN JUNI', null, null, null, null,
                   5, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100119,
            2430,  
            11001,
            110013,
            null,
            4,
            to_date('2013-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            4);

  insertCarTrophy(2440, null, null, null);
  insertTrophyCondition(244001, 2440, 'CL', '6J1', null, null, 1);
  insertTrophyCondition(244002, 2440, 'CL', '6J5', null, null, 1);
  insertTrophyCondition(244003, 2440, 'CL', '6J8', null, null, 1);
  insertTrophyStep(2441, 2440, '5 IBIZA VERKAUFT IN JULI', null, null, null, null,
                   5, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100120,
            2440,  
            11001,
            110013,
            null,
            4,
            to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            5);

  /* Private: 6 Ibiza verkauft (Group #4) */
  
  insertCarTrophy(2500, null, null, null);
  insertTrophyCondition(250001, 2500, 'CL', '6J1', null, null, 1);
  insertTrophyCondition(250002, 2500, 'CL', '6J5', null, null, 1);
  insertTrophyCondition(250003, 2500, 'CL', '6J8', null, null, 1);
  insertTrophyStep(2501, 2500, '6 IBIZA VERKAUFT IN MÄRZ', null, null, null, null,
                   6, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100121,
            2500,  
            11001,
            110014,
            null,
            5,
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
     
  insertCarTrophy(2510, null, null, null);
  insertTrophyCondition(251001, 2510, 'CL', '6J1', null, null, 1);
  insertTrophyCondition(251002, 2510, 'CL', '6J5', null, null, 1);
  insertTrophyCondition(251003, 2510, 'CL', '6J8', null, null, 1);
  insertTrophyStep(2511, 2510, '6 IBIZA VERKAUFT IN APRIL', null, null, null, null,
                   6, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100122,
            2510,  
            11001,
            110014,
            null,
            5,
            to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            2);

  insertCarTrophy(2520, null, null, null);
  insertTrophyCondition(252001, 2520, 'CL', '6J1', null, null, 1);
  insertTrophyCondition(252002, 2520, 'CL', '6J5', null, null, 1);
  insertTrophyCondition(252003, 2520, 'CL', '6J8', null, null, 1);
  insertTrophyStep(2521, 2520, '6 IBIZA VERKAUFT IN MAI', null, null, null, null,
                   6, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100123,
            2520,  
            11001,
            110014,
            null,
            5,
            to_date('2013-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            3);
  
  insertCarTrophy(2530, null, null, null);
  insertTrophyCondition(253001, 2530, 'CL', '6J1', null, null, 1);
  insertTrophyCondition(253002, 2530, 'CL', '6J5', null, null, 1);
  insertTrophyCondition(253003, 2530, 'CL', '6J8', null, null, 1);
  insertTrophyStep(2531, 2530, '6 IBIZA VERKAUFT IN JUNI', null, null, null, null,
                   6, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100124,
            2530,  
            11001,
            110014,
            null,
            5,
            to_date('2013-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            4);

  insertCarTrophy(2540, null, null, null);
  insertTrophyCondition(254001, 2540, 'CL', '6J1', null, null, 1);
  insertTrophyCondition(254002, 2540, 'CL', '6J5', null, null, 1);
  insertTrophyCondition(254003, 2540, 'CL', '6J8', null, null, 1);
  insertTrophyStep(2541, 2540, '6 IBIZA VERKAUFT IN JULI', null, null, null, null,
                   6, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100125,
            2540,  
            11001,
            110014,
            null,
            5,
            to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            5);
            
            
  /* Private: 2 Toledo verkauft */            

  insertCarTrophy(2600, null, null, null);
  insertTrophyCondition(260001, 2600, 'CL', 'KG3', null, null, 1);
  insertTrophyStep(2601, 2600, '2 TOLEDO VERKAUFT IN MÄRZ', null, null, null, null,
                   2, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100126,
            2600,  
            11001,
            null,
            null,
            6,
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);

  insertCarTrophy(2610, null, null, null);
  insertTrophyCondition(261001, 2610, 'CL', 'KG3', null, null, 1);
  insertTrophyStep(2611, 2610, '2 TOLEDO VERKAUFT IN APRIL', null, null, null, null,
                   2, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100127,
            2610,  
            11001,
            null,
            null,
            6,
            to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            2);

  insertCarTrophy(2620, null, null, null);
  insertTrophyCondition(262001, 2620, 'CL', 'KG3', null, null, 1);
  insertTrophyStep(2621, 2620, '2 TOLEDO VERKAUFT IN MAI', null, null, null, null,
                   2, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100128,
            2620,  
            11001,
            null,
            null,
            6,
            to_date('2013-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            3);

  insertCarTrophy(2630, null, null, null);
  insertTrophyCondition(263001, 2630, 'CL', 'KG3', null, null, 1);
  insertTrophyStep(2631, 2630, '2 TOLEDO VERKAUFT IN JUNI', null, null, null, null,
                   2, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100129,
            2630,  
            11001,
            null,
            null,
            6,
            to_date('2013-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            4);

  insertCarTrophy(2640, null, null, null);
  insertTrophyCondition(264001, 2640, 'CL', 'KG3', null, null, 1);
  insertTrophyStep(2641, 2640, '2 TOLEDO VERKAUFT IN JULI', null, null, null, null,
                   2, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100130,
            2640,  
            11001,
            null,
            null,
            6,
            to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            5);


  /* Private: 2 Altea verkauft */

  insertCarTrophy(2700, null, null, null);
  insertTrophyCondition(270001, 2700, 'CL', '5P1', null, null, 1);
  insertTrophyCondition(270002, 2700, 'CL', '5P5', null, null, 1);
  insertTrophyCondition(270003, 2700, 'CL', '5P8', null, null, 1);
  insertTrophyStep(2701, 2700, '2 ALTEA VERKAUFT IN MÄRZ', null, null, null, null,
                   2, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100131,
            2700,  
            11001,
            null,
            null,
            7,
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
            
  insertCarTrophy(2710, null, null, null);
  insertTrophyCondition(271001, 2710, 'CL', '5P1', null, null, 1);
  insertTrophyCondition(271002, 2710, 'CL', '5P5', null, null, 1);
  insertTrophyCondition(271003, 2710, 'CL', '5P8', null, null, 1);
  insertTrophyStep(2711, 2710, '2 ALTEA VERKAUFT IN APRIL', null, null, null, null,
                   2, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100132,
            2710,  
            11001,
            null,
            null,
            7,
            to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            2);

  insertCarTrophy(2720, null, null, null);
  insertTrophyCondition(272001, 2720, 'CL', '5P1', null, null, 1);
  insertTrophyCondition(272002, 2720, 'CL', '5P5', null, null, 1);
  insertTrophyCondition(272003, 2720, 'CL', '5P8', null, null, 1);
  insertTrophyStep(2721, 2720, '2 ALTEA VERKAUFT IN MAI', null, null, null, null,
                   2, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100133,
            2720,  
            11001,
            null,
            null,
            7,
            to_date('2013-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            3);

  insertCarTrophy(2730, null, null, null);
  insertTrophyCondition(273001, 2730, 'CL', '5P1', null, null, 1);
  insertTrophyCondition(273002, 2730, 'CL', '5P5', null, null, 1);
  insertTrophyCondition(273003, 2730, 'CL', '5P8', null, null, 1);
  insertTrophyStep(2731, 2730, '2 ALTEA VERKAUFT IN JUNI', null, null, null, null,
                   2, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100134,
            2730,  
            11001,
            null,
            null,
            7,
            to_date('2013-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            4);

  insertCarTrophy(2740, null, null, null);
  insertTrophyCondition(274001, 2740, 'CL', '5P1', null, null, 1);
  insertTrophyCondition(274002, 2740, 'CL', '5P5', null, null, 1);
  insertTrophyCondition(274003, 2740, 'CL', '5P8', null, null, 1);
  insertTrophyStep(2741, 2740, '2 ALTEA VERKAUFT IN JULI', null, null, null, null,
                   2, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100135,
            2740,  
            11001,
            null,
            null,
            7,
            to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            5);


  /* Private: 2 Alhambra verkauft */

  insertCarTrophy(2800, null, null, null);
  insertTrophyCondition(280001, 2800, 'CL', '710', null, null, 1);
  insertTrophyStep(2801, 2800, '2 ALHAMBRA VERKAUFT IN MÄRZ', null, null, null, null,
                   2, null, 100, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100136,
            2800,  
            11001,
            null,
            null,
            8,
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);

  insertCarTrophy(2810, null, null, null);
  insertTrophyCondition(281001, 2810, 'CL', '710', null, null, 1);
  insertTrophyStep(2811, 2810, '2 ALHAMBRA VERKAUFT IN APRIL', null, null, null, null,
                   2, null, 100, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100137,
            2810,  
            11001,
            null,
            null,
            8,
            to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            2);

  insertCarTrophy(2820, null, null, null);
  insertTrophyCondition(282001, 2820, 'CL', '710', null, null, 1);
  insertTrophyStep(2821, 2820, '2 ALHAMBRA VERKAUFT IN MAI', null, null, null, null,
                   2, null, 100, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100138,
            2820,  
            11001,
            null,
            null,
            8,
            to_date('2013-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            3);

  insertCarTrophy(2830, null, null, null);
  insertTrophyCondition(283001, 2830, 'CL', '710', null, null, 1);
  insertTrophyStep(2831, 2830, '2 ALHAMBRA VERKAUFT IN JUNI', null, null, null, null,
                   2, null, 100, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100139,
            2830,  
            11001,
            null,
            null,
            8,
            to_date('2013-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            4);

  insertCarTrophy(2840, null, null, null);
  insertTrophyCondition(284001, 2840, 'CL', '710', null, null, 1);
  insertTrophyStep(2841, 2840, '2 ALHAMBRA VERKAUFT IN JULI', null, null, null, null,
                   2, null, 100, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100140,
            2840,  
            11001,
            null,
            null,
            8,
            to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            5);


  /* Private: Vorjahr +10% / +20% / +30%  - used for business as well */

  insertComparativeTrophy(2900, null, 'STEIGERUNG NEUWAGEN', 'SE2013_ISTP', 'S');
  insertTrophyCondition(290001, 2900, 'CC', 'DEMOCAR', null, null, 0);
  insertTrophyCondition(290002, 2900, 'CC', 'DEMOCAR+', null, null, 0);
  insertTrophyCondition(290003, 2900, 'CC', 'HDL TW', null, null, 0);
  insertTrophyCondition(290004, 2900, 'CC', 'HDL TZ', null, null, 0);
  insertTrophyStep(2901, 2900, 'VORJAHR +10%', null, null, null, null,
                   30, 10, 20, null, null, null, null, null, 1);
  insertTrophyStep(2902, 2900, 'VORJAHR +20%', null, null, null, null,
                   30, 20, 50, null, null, null, null, null, 2);
  insertTrophyStep(2903, 2900, 'VORJAHR +30%', null, null, null, null,
                   30, 30, 100, null, null, null, null, null, 3);
  insertTrophySaleEvalGroup(1100141,
            2900,  
            11001,
            null,
            null,
            9,
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);


  /* Business: 3 Small-Fleet verkauft */ 
   
  insertCarTrophy(3000, null, null, null);
  insertTrophyCondition(300001, 3000, 'CC', 'GK9000', null, null, 1);
  insertTrophyStep(3001, 3000, '3 SMALL-FLEET VERKAUFT IN MÄRZ', null, null, null, null,
                   3, null, 75, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100201,
            3000,  
            11002,
            null,
            null,
            1,
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
   
  insertCarTrophy(3010, null, null, null);
  insertTrophyCondition(301001, 3010, 'CC', 'GK9000', null, null, 1);
  insertTrophyStep(3011, 3010, '3 SMALL-FLEET VERKAUFT IN APRIL', null, null, null, null,
                   3, null, 75, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100202,
            3010,  
            11002,
            null,
            null,
            1,
            to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            2);
   
  insertCarTrophy(3020, null, null, null);
  insertTrophyCondition(302001, 3020, 'CC', 'GK9000', null, null, 1);
  insertTrophyStep(3021, 3020, '3 SMALL-FLEET VERKAUFT IN MAI', null, null, null, null,
                   3, null, 75, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100203,
            3020,  
            11002,
            null,
            null,
            1,
            to_date('2013-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            3);
   
  insertCarTrophy(3030, null, null, null);
  insertTrophyCondition(303001, 3030, 'CC', 'GK9000', null, null, 1);
  insertTrophyStep(3031, 3030, '3 SMALL-FLEET VERKAUFT IN JUNI', null, null, null, null,
                   3, null, 75, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100204,
            3030,  
            11002,
            null,
            null,
            1,
            to_date('2013-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            4);
  
  insertCarTrophy(3040, null, null, null);
  insertTrophyCondition(304001, 3040, 'CC', 'GK9000', null, null, 1);
  insertTrophyStep(3041, 3040, '3 SMALL-FLEET VERKAUFT IN JULI', null, null, null, null,
                   3, null, 75, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100205,
            3040,  
            11002,
            null,
            null,
            1,
            to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            5);


  /* Business: 3 Mii verkauft */
  
  insertCarTrophy(3100, null, null, null);
  insertTrophyCondition(310001, 3100, 'CL', 'KF1', null, null, 1);
  insertTrophyStep(3101, 3100, '3 MII VERKAUFT IN MÄRZ', null, null, null, null,
                   3, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100206,
            3100,  
            11002,
            null,
            null,
            2,
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
   
  insertCarTrophy(3110, null, null, null);
  insertTrophyCondition(311001, 3110, 'CL', 'KF1', null, null, 1);
  insertTrophyStep(3111, 3110, '3 MII VERKAUFT IN APRIL', null, null, null, null,
                   3, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100207,
            3110,  
            11002,
            null,
            null,
            2,
            to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            2);
   
  insertCarTrophy(3120, null, null, null);
  insertTrophyCondition(312001, 3120, 'CL', 'KF1', null, null, 1);
  insertTrophyStep(3121, 3120, '3 MII VERKAUFT IN MAI', null, null, null, null,
                   3, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100208,
            3120,  
            11002,
            null,
            null,
            2,
            to_date('2013-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            3);
   
  insertCarTrophy(3130, null, null, null);
  insertTrophyCondition(313001, 3130, 'CL', 'KF1', null, null, 1);
  insertTrophyStep(3131, 3130, '3 MII VERKAUFT IN JUNI', null, null, null, null,
                   3, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100209,
            3130,  
            11002,
            null,
            null,
            2,
            to_date('2013-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            4);
  
  insertCarTrophy(3140, null, null, null);
  insertTrophyCondition(314001, 3140, 'CL', 'KF1', null, null, 1);
  insertTrophyStep(3141, 3140, '3 MII VERKAUFT IN JULI', null, null, null, null,
                   3, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100210,
            3140,  
            11002,
            null,
            null,
            2,
            to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            5);


  /* Business: Ibiza ST verkauft */
  
  insertCarTrophy(3200, null, null, null);
  insertTrophyCondition(320001, 3200, 'CL', '6J8', null, null, 1);
  insertTrophyStep(3201, 3200, '3 IBIZA ST VERKAUFT IN MÄRZ', null, null, null, null,
                   3, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100211,
            3200,  
            11002,
            null,
            null,
            3,
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
   
  insertCarTrophy(3210, null, null, null);
  insertTrophyCondition(321001, 3210, 'CL', '6J8', null, null, 1);
  insertTrophyStep(3211, 3210, '3 IBIZA ST VERKAUFT IN APRIL', null, null, null, null,
                   3, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100212,
            3210,  
            11002,
            null,
            null,
            3,
            to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            2);
   
  insertCarTrophy(3220, null, null, null);
  insertTrophyCondition(322001, 3220, 'CL', '6J8', null, null, 1);
  insertTrophyStep(3221, 3220, '3 IBIZA ST VERKAUFT IN MAI', null, null, null, null,
                   3, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100213,
            3220,  
            11002,
            null,
            null,
            3,
            to_date('2013-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            3);
   
  insertCarTrophy(3230, null, null, null);
  insertTrophyCondition(323001, 3230, 'CL', '6J8', null, null, 1);
  insertTrophyStep(3231, 3230, '3 IBIZA ST VERKAUFT IN JUNI', null, null, null, null,
                   3, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100214,
            3230,  
            11002,
            null,
            null,
            3,
            to_date('2013-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            4);
  
  insertCarTrophy(3240, null, null, null);
  insertTrophyCondition(324001, 3240, 'CL', '6J8', null, null, 1);
  insertTrophyStep(3241, 3240, '3 IBIZA ST VERKAUFT IN JULI', null, null, null, null,
                   3, null, 50, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100215,
            3240,  
            11002,
            null,
            null,
            3,
            to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            5);


  /* Business: 4 Exeo/ST verkauft */  

  insertCarTrophy(3300, null, null, null);
  insertTrophyCondition(330001, 3300, 'CL', '3R2', null, null, 1);
  insertTrophyCondition(330002, 3300, 'CL', '3R5', null, null, 1);
  insertTrophyStep(3301, 3300, '4 EXEO/ST VERKAUFT IN MÄRZ', null, null, null, null,
                   4, null, 100, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100216,
            3300,  
            11002,
            null,
            null,
            4,
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
   
  insertCarTrophy(3310, null, null, null);
  insertTrophyCondition(331001, 3310, 'CL', '3R2', null, null, 1);
  insertTrophyCondition(331002, 3310, 'CL', '3R5', null, null, 1);
  insertTrophyStep(3311, 3310, '4 EXEO/ST VERKAUFT IN APRIL', null, null, null, null,
                   4, null, 100, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100217,
            3310,  
            11002,
            null,
            null,
            4,
            to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            2);
   
  insertCarTrophy(3320, null, null, null);
  insertTrophyCondition(332001, 3320, 'CL', '3R2', null, null, 1);
  insertTrophyCondition(332002, 3320, 'CL', '3R5', null, null, 1);
  insertTrophyStep(3321, 3320, '4 EXEO/ST VERKAUFT IN MAI', null, null, null, null,
                   4, null, 100, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100218,
            3320,  
            11002,
            null,
            null,
            4,
            to_date('2013-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            3);
   
  insertCarTrophy(3330, null, null, null);
  insertTrophyCondition(333001, 3330, 'CL', '3R2', null, null, 1);
  insertTrophyCondition(333002, 3330, 'CL', '3R5', null, null, 1);
  insertTrophyStep(3331, 3330, '4 EXEO/ST VERKAUFT IN JUNI', null, null, null, null,
                   4, null, 100, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100219,
            3330,  
            11002,
            null,
            null,
            4,
            to_date('2013-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            4);
  
  insertCarTrophy(3340, null, null, null);
  insertTrophyCondition(334001, 3340, 'CL', '3R2', null, null, 1);
  insertTrophyCondition(334002, 3340, 'CL', '3R5', null, null, 1);
  insertTrophyStep(3341, 3340, '4 EXEO/ST VERKAUFT IN JULI', null, null, null, null,
                   4, null, 100, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100220,
            3340,  
            11002,
            null,
            null,
            4,
            to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            5);


  /* Business: 4 Alhambra verkauft */

  insertCarTrophy(3400, null, null, null);
  insertTrophyCondition(340001, 3400, 'CL', '710', null, null, 1);
  insertTrophyStep(3401, 3400, '4 ALHAMBRA VERKAUFT IN MÄRZ', null, null, null, null,
                   4, null, 100, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100221,
            3400,  
            11002,
            null,
            null,
            5,
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
   
  insertCarTrophy(3410, null, null, null);
  insertTrophyCondition(341001, 3410, 'CL', '710', null, null, 1);
  insertTrophyStep(3411, 3410, '4 ALHAMBRA VERKAUFT IN APRIL', null, null, null, null,
                   4, null, 100, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100222,
            3410,  
            11002,
            null,
            null,
            5,
            to_date('2013-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            2);
   
  insertCarTrophy(3420, null, null, null);
  insertTrophyCondition(342001, 3420, 'CL', '710', null, null, 1);
  insertTrophyStep(3421, 3420, '4 ALHAMBRA VERKAUFT IN MAI', null, null, null, null,
                   4, null, 100, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100223,
            3420,  
            11002,
            null,
            null,
            5,
            to_date('2013-05-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-05-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            3);
   
  insertCarTrophy(3430, null, null, null);
  insertTrophyCondition(343001, 3430, 'CL', '710', null, null, 1);
  insertTrophyStep(3431, 3430, '4 ALHAMBRA VERKAUFT IN JUNI', null, null, null, null,
                   4, null, 100, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100224,
            3430,  
            11002,
            null,
            null,
            5,
            to_date('2013-06-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-06-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            4);
  
  insertCarTrophy(3440, null, null, null);
  insertTrophyCondition(344001, 3440, 'CL', '710', null, null, 1);
  insertTrophyStep(3441, 3440, '4 ALHAMBRA VERKAUFT IN JULI', null, null, null, null,
                   4, null, 100, null, null, null, null, null, 1);
  insertTrophySaleEvalGroup(1100225,
            3440,  
            11002,
            null,
            null,
            5,
            to_date('2013-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            5);


  /* Business: Vorjahr +10% / +20% / +30% */

  insertTrophySaleEvalGroup(1100226,
            2900,  
            11002,
            null,
            null,
            6,
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-03-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-07-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);



  update DSC_SALESMAN_GROUP_DEF
  set SALESMAN_GROUP_NAME = 'Händlergruppe 4: AK’s zwischen 300 und 999'
  where SALESMAN_GROUP_DEF_ID = 110014; 


  update DSC_TROPHY_STEP
  set TROPHY_TYPE_IMAGE_CODE = 'TROPHY_TYPE_POINTS'
  where TROPHY_ID >= 2100;

end;
/

commit;


