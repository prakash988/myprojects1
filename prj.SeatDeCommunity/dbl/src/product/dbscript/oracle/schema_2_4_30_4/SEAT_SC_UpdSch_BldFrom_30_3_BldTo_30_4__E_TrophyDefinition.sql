/*
  New trophy definition

  (c) 2015 Baader Computer, Jiri Pergl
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

  delete from DSC_TROPHY_SALE_EVALUATION where TROPHY_SE_GROUP_ID in (select TROPHY_SE_GROUP_ID from DSC_TROPHY_SE_GROUP where TROPHY_ID >= 5000);
  delete from DSC_TROPHY_EVALUATION where TROPHY_SE_GROUP_ID in (select TROPHY_SE_GROUP_ID from DSC_TROPHY_SE_GROUP where TROPHY_ID >= 5000);
  delete from DSC_TROPHY_SE_GROUP where TROPHY_ID >= 5000;
  delete from DSC_TROPHY_STEP where TROPHY_ID >= 5000;
  delete from DSC_TROPHY_CONDITION where TROPHY_ID >= 5000;
  delete from DSC_MULTIPLIER_TROPHY where TROPHY_ID >= 5000;
  delete from DSC_CAR_TROPHY where TROPHY_ID >= 5000;
  delete from DSC_TROPHY where TROPHY_ID >= 5000;


  insertCarTrophy(5000, 'CAR_IBIZA', 'EINSTIEG TROPHÄE "UPGRADE IBIZA REFERENCE"', null);
  
  insertTrophyCondition(500001, 5000, 'CL', '6P1', null, null, 1);
  insertTrophyCondition(500002, 5000, 'CL', '6P5', null, null, 1);
  insertTrophyCondition(500003, 5000, 'CL', '6P8', null, null, 1);
  insertTrophyCondition(500004, 5000, 'EL', 'REFERENCE', null, null, 1);
  
  insertTrophyStep(5001, 5000, '5 IBIZA REFERENCE VERKAUFT', 'TROPHY_TYPE_POINTS', null, 'Nach der Qualifikation zur Teilnahme durch Verkauf von 5 Ibiza Reference werden Extrapunkte gutgeschrieben bei Verkauf von weiteren 5/10/15/20/25 Verkäufen', null,
                   5, null, null, null, null, 'QUALIFIKATION "UPGRADE IBIZA REFERENCE"', null, null, 1);
                   
  insertTrophySaleEvalGroup(2700101,
            5000,  
            27001,
            null,
            null,
            1,
            to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-10-03 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            1);


  insertCarTrophy(5010, 'CAR_IBIZA', 'UPGRADE IBIZA REFERENCE', null);
  
  insertTrophyCondition(501001, 5010, 'CL', '6P1', null, null, 1);
  insertTrophyCondition(501002, 5010, 'CL', '6P5', null, null, 1);
  insertTrophyCondition(501003, 5010, 'CL', '6P8', null, null, 1);
  insertTrophyCondition(501004, 5010, 'EL', 'REFERENCE', null, null, 1);
  
  insertTrophyStep(5011, 5010, '5 WEITERE IBIZA REFERENCE VERKAUFT', 'TROPHY_TYPE_POINTS', null, 'Nach der Qualifikation zur Teilnahme durch Verkauf von 5 Ibiza Reference werden Extrapunkte gutgeschrieben bei Verkauf von weiteren 5/10/15/20/25 Verkäufen', null,
                   10, null, 5, null, null, null, null, null, 1);
  insertTrophyStep(5012, 5010, '10 WEITERE IBIZA REFERENCE VERKAUFT', 'TROPHY_TYPE_POINTS', null, 'Nach der Qualifikation zur Teilnahme durch Verkauf von 5 Ibiza Reference werden Extrapunkte gutgeschrieben bei Verkauf von weiteren 5/10/15/20/25 Verkäufen', null,
                   15, null, 10, null, null, null, null, null, 2);
  insertTrophyStep(5013, 5010, '15 WEITERE IBIZA REFERENCE VERKAUFT', 'TROPHY_TYPE_POINTS', null, 'Nach der Qualifikation zur Teilnahme durch Verkauf von 5 Ibiza Reference werden Extrapunkte gutgeschrieben bei Verkauf von weiteren 5/10/15/20/25 Verkäufen', null,
                   20, null, 15, null, null, null, null, null, 3);
  insertTrophyStep(5014, 5010, '20 WEITERE IBIZA REFERENCE VERKAUFT', 'TROPHY_TYPE_POINTS', null, 'Nach der Qualifikation zur Teilnahme durch Verkauf von 5 Ibiza Reference werden Extrapunkte gutgeschrieben bei Verkauf von weiteren 5/10/15/20/25 Verkäufen', null,
                   25, null, 20, null, null, null, null, null, 4);
  insertTrophyStep(5015, 5010, '25 WEITERE IBIZA REFERENCE VERKAUFT', 'TROPHY_TYPE_POINTS', null, 'Nach der Qualifikation zur Teilnahme durch Verkauf von 5 Ibiza Reference werden Extrapunkte gutgeschrieben bei Verkauf von weiteren 5/10/15/20/25 Verkäufen', null,
                   30, null, 25, null, null, null, null, null, 5);
                   
  insertTrophySaleEvalGroup(2700102,
            5010,  
            27001,
            null,
            null,
            2,
            to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-10-03 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            1);


  insertCarTrophy(5100, 'CAR_STYLE', 'EINSTIEG TROPHÄE "UPGRADE IBIZA STYLE"', null);
  
  insertTrophyCondition(510001, 5100, 'CL', '6P1', null, null, 1);
  insertTrophyCondition(510002, 5100, 'CL', '6P5', null, null, 1);
  insertTrophyCondition(510003, 5100, 'CL', '6P8', null, null, 1);
  insertTrophyCondition(510004, 5100, 'EL', 'STYLE', null, null, 1);
  insertTrophyCondition(510005, 5100, 'PR', 'P29', null, null, 0);
  insertTrophyCondition(510006, 5100, 'PR', 'P30', null, null, 0);
  
  insertTrophyStep(5101, 5100, '5 IBIZA STYLE VERKAUFT', 'TROPHY_TYPE_POINTS', null, 'Nach der Qualifikation zur Teilnahme durch Verkauf von 5 Ibiza Style werden Extrapunkte gutgeschrieben bei Verkauf von weiteren 5/10/15/20/25 Verkäufen', null,
                   5, null, null, null, null,  'QUALIFIKATION "UPGRADE IBIZA STYLE"', null, null, 1);
                   
  insertTrophySaleEvalGroup(2700103,
            5100,  
            27001,
            null,
            null,
            3,
            to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-10-03 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            1);


  insertCarTrophy(5110, 'CAR_STYLE', 'UPGRADE IBIZA STYLE', null);
  
  insertTrophyCondition(511001, 5110, 'CL', '6P1', null, null, 1);
  insertTrophyCondition(511002, 5110, 'CL', '6P5', null, null, 1);
  insertTrophyCondition(511003, 5110, 'CL', '6P8', null, null, 1);
  insertTrophyCondition(511004, 5110, 'EL', 'STYLE', null, null, 1);
  insertTrophyCondition(511005, 5110, 'PR', 'P29', null, null, 0);
  insertTrophyCondition(511006, 5110, 'PR', 'P30', null, null, 0);
  
  insertTrophyStep(5111, 5110, '10 WEITERE IBIZA STYLE VERKAUFT', 'TROPHY_TYPE_POINTS', null, 'Nach der Qualifikation zur Teilnahme durch Verkauf von 5 Ibiza Style werden Extrapunkte gutgeschrieben bei Verkauf von weiteren 5/10/15/20/25 Verkäufen', null,
                   10, null, 10, null, null, null, null, null, 1);
  insertTrophyStep(5112, 5110, '15 WEITERE IBIZA STYLE VERKAUFT', 'TROPHY_TYPE_POINTS', null, 'Nach der Qualifikation zur Teilnahme durch Verkauf von 5 Ibiza Style werden Extrapunkte gutgeschrieben bei Verkauf von weiteren 5/10/15/20/25 Verkäufen', null,
                   15, null, 15, null, null, null, null, null, 2);
  insertTrophyStep(5113, 5110, '20 WEITERE IBIZA STYLE VERKAUFT', 'TROPHY_TYPE_POINTS', null, 'Nach der Qualifikation zur Teilnahme durch Verkauf von 5 Ibiza Style werden Extrapunkte gutgeschrieben bei Verkauf von weiteren 5/10/15/20/25 Verkäufen', null,
                   20, null, 20, null, null, null, null, null, 3);
  insertTrophyStep(5114, 5110, '25 WEITERE IBIZA STYLE VERKAUFT', 'TROPHY_TYPE_POINTS', null, 'Nach der Qualifikation zur Teilnahme durch Verkauf von 5 Ibiza Style werden Extrapunkte gutgeschrieben bei Verkauf von weiteren 5/10/15/20/25 Verkäufen', null,
                   25, null, 25, null, null, null, null, null, 4);
  insertTrophyStep(5115, 5110, '30 WEITERE IBIZA STYLE VERKAUFT', 'TROPHY_TYPE_POINTS', null, 'Nach der Qualifikation zur Teilnahme durch Verkauf von 5 Ibiza Style werden Extrapunkte gutgeschrieben bei Verkauf von weiteren 5/10/15/20/25 Verkäufen', null,
                   30, null, 30, null, null, null, null, null, 5);
                   
  insertTrophySaleEvalGroup(2700104,
            5110,  
            27001,
            null,
            null,
            4,
            to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-10-03 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            1);


  insertCarTrophy(5200, 'CAR_CONNECT', 'EINSTIEG TROPHÄE "UPGRADE IBIZA CONNECT"', null);
  
  insertTrophyCondition(520001, 5200, 'CL', '6P1', null, null, 1);
  insertTrophyCondition(520002, 5200, 'CL', '6P5', null, null, 1);
  insertTrophyCondition(520003, 5200, 'CL', '6P8', null, null, 1);
  insertTrophyCondition(520004, 5200, 'EL', 'STYLE', null, null, 1);
  insertTrophyCondition(520005, 5200, 'PR', 'P29', null, null, 1);
  insertTrophyCondition(520006, 5200, 'PR', 'P30', null, null, 1);
  
  insertTrophyStep(5201, 5200, '5 IBIZA CONNECT VERKAUFT', 'TROPHY_TYPE_POINTS', null, 'Nach der Qualifikation zur Teilnahme durch Verkauf von 5 Ibiza Connect werden Extrapunkte gutgeschrieben bei Verkauf von weiteren 5/10/15/20/25 Verkäufen', null,
                   5, null, null, null, null,  'QUALIFIKATION "UPGRADE IBIZA CONNECT"', null, null, 1);
                   
  insertTrophySaleEvalGroup(2700105,
            5200,  
            27001,
            null,
            null,
            5,
            to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-10-03 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            1);


  insertCarTrophy(5210, 'CAR_CONNECT', 'UPGRADE IBIZA CONNECT', null);
  
  insertTrophyCondition(521001, 5210, 'CL', '6P1', null, null, 1);
  insertTrophyCondition(521002, 5210, 'CL', '6P5', null, null, 1);
  insertTrophyCondition(521003, 5210, 'CL', '6P8', null, null, 1);
  insertTrophyCondition(521004, 5210, 'EL', 'STYLE', null, null, 1);
  insertTrophyCondition(521005, 5210, 'PR', 'P29', null, null, 1);
  insertTrophyCondition(521006, 5210, 'PR', 'P30', null, null, 1);
  
  insertTrophyStep(5211, 5210, '15 WEITERE IBIZA CONNECT VERKAUFT', 'TROPHY_TYPE_POINTS', null, 'Nach der Qualifikation zur Teilnahme durch Verkauf von 5 Ibiza Connect werden Extrapunkte gutgeschrieben bei Verkauf von weiteren 5/10/15/20/25 Verkäufen', null,
                   10, null, 15, null, null, null, null, null, 1);
  insertTrophyStep(5212, 5210, '20 WEITERE IBIZA CONNECT VERKAUFT', 'TROPHY_TYPE_POINTS', null, 'Nach der Qualifikation zur Teilnahme durch Verkauf von 5 Ibiza Connect werden Extrapunkte gutgeschrieben bei Verkauf von weiteren 5/10/15/20/25 Verkäufen', null,
                   15, null, 20, null, null, null, null, null, 2);
  insertTrophyStep(5213, 5210, '25 WEITERE IBIZA CONNECT VERKAUFT', 'TROPHY_TYPE_POINTS', null, 'Nach der Qualifikation zur Teilnahme durch Verkauf von 5 Ibiza Connect werden Extrapunkte gutgeschrieben bei Verkauf von weiteren 5/10/15/20/25 Verkäufen', null,
                   20, null, 25, null, null, null, null, null, 3);
  insertTrophyStep(5214, 5210, '30 WEITERE IBIZA CONNECT VERKAUFT', 'TROPHY_TYPE_POINTS', null, 'Nach der Qualifikation zur Teilnahme durch Verkauf von 5 Ibiza Connect werden Extrapunkte gutgeschrieben bei Verkauf von weiteren 5/10/15/20/25 Verkäufen', null,
                   25, null, 30, null, null, null, null, null, 4);
  insertTrophyStep(5215, 5210, '35 WEITERE IBIZA CONNECT VERKAUFT', 'TROPHY_TYPE_POINTS', null, 'Nach der Qualifikation zur Teilnahme durch Verkauf von 5 Ibiza Connect werden Extrapunkte gutgeschrieben bei Verkauf von weiteren 5/10/15/20/25 Verkäufen', null,
                   30, null, 35, null, null, null, null, null, 5);
                   
  insertTrophySaleEvalGroup(2700106,
            5210,  
            27001,
            null,
            null,
            6,
            to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-09-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-10-03 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            1);


  /* Hauptwertung */

  insertCarTrophy(5300, null, 'SUMMER SALES', null);
  
  insertTrophyStep(5301, 5300, '10 FAHRZEUGE VERKAUFT', 'TROPHY_TYPE_DOUBLE_POINTS', 'DOUBLE_POINTS', 'Bei Verkauf von 10 Fahrzeugen in Juli und August: Qualifikation für „Doppelte Punkte“ für alle weiteren Verkäufe in diesem Zeitraum', null,
                   10, null, null, null, null,  'QUALIFIKATION "DOPPELTE PUNKTZAHL"', null, null, 1);
                   
  insertTrophySaleEvalGroup(3100101,
            5300,  
            31001,
            null,
            null,
            1,
            to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-09-03 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            1);


  insertMultiplierTrophy(5310, null, 'SUMMER SALES', null, 1, 1, 0);
        
  insertTrophyStep(5311, 5310, 'DOPPELTE PUNKTZAHL', 'TROPHY_TYPE_DOUBLE_POINTS', 'DOUBLE_POINTS', 'Nach der Qualifikation zur Teilnahme wird für alle weiteren zu wertenden Juli- und August-Verkäufe die Punktzahl verdoppelt!', null,
                   10, null, null, null, null, null, null, null, 1);
                   
  insertTrophySaleEvalGroup(3100102,
            5310,  
            31001,
            null,
            null,
            1,
            to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-08-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2015-09-03 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            0,
            2);


  commit;
end;




