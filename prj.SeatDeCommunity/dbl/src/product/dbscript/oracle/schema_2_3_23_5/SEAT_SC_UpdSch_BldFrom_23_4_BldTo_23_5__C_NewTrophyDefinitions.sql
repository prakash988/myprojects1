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
        aValidCustomerCategoryCodes IN varchar2,
        aCarDirectDeliveryRequired IN int) is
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
      VALID_CUSTOMER_CATEGORY_CODES,
      CAR_DIRECT_DELIVERY_REQUIRED
    )
    values (
      aTrophyId,
      aValidCarLineCodes,
      aValidCarModelCodes,
      aValidEquipmentLineNames,
      aValidCustomerCategoryCodes,
      aCarDirectDeliveryRequired
    );
    
  end; 
  
  procedure insertMultiplierTrophy(aTrophyId IN int,  
        aTrophyImageCode IN varchar2,
        aTrophyName IN varchar2,
        aMultiplier IN number,
        aMultiplyPoints IN int,
        aMultiplyLotteryTickets IN int,
        aValidCarLineCodes IN varchar2,
        aValidCarModelCodes IN varchar2,
        aValidEquipmentLineNames IN varchar2,
        aValidCustomerCategoryCodes IN varchar2,
        aCarDirectDeliveryRequired IN int) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_IMAGE_CODE,
      TROPHY_NAME
    )
    values (
      aTrophyId,
      'M',
      aTrophyImageCode,
      aTrophyName
    );
    
    insert into DSC_MULTIPLIER_TROPHY (
      TROPHY_ID,
      MULTIPLIER,
      MULTIPLY_POINTS,
      MULTIPLY_LOTTERY_TICKETS,
      VALID_CAR_LINE_CODES,
      VALID_CAR_MODEL_CODES,
      VALID_EQUIPMENT_LINE_NAMES,
      VALID_CUSTOMER_CATEGORY_CODES,
      CAR_DIRECT_DELIVERY_REQUIRED
    )
    values (
      aTrophyId,
      aMultiplier,
      aMultiplyPoints,
      aMultiplyLotteryTickets,
      aValidCarLineCodes,
      aValidCarModelCodes,
      aValidEquipmentLineNames,
      aValidCustomerCategoryCodes,
      aCarDirectDeliveryRequired
    );
    
  end; 
  
  procedure insertCustomTrophy(aTrophyId IN int,  
        aTrophyImageCode IN varchar2,
        aTrophyName IN varchar2,
        aCustomTrophyCode IN varchar2) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_IMAGE_CODE,
      TROPHY_NAME
    )
    values (
      aTrophyId,
      'U',
      aTrophyImageCode,
      aTrophyName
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
   
  /* Trophy: "NEW LEON - 3x points" */
  insertMultiplierTrophy(1700, 'CAR_LEON', null, 2, 1, 0, '5F1', null, null, null, 0);
  insertTrophyStep(1701, 1700, '3-FACHE PUNKTZAHL LEON', 'TROPHY_TYPE_TREBLE_POINTS', 'TREBLE_POINTS', null, null,
                   null, null, null, null, null, null, null, 1);
  
  /* private sale eval group */
  insertTrophySaleEvalGroup(900101,
            1700,  
            9001,
            null,
            1,
            to_date('2012-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
  
  /* business sale eval group */
  insertTrophySaleEvalGroup(900201,
            1700,  
            9002,
            null,
            1,
            to_date('2012-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
  

  /* Trophy: "NEW LEON - 3x lottery tickets" */
  insertMultiplierTrophy(1800, 'CAR_LEON', null, 2, 0, 1, '5F1', null, null, null, 0);
  insertTrophyStep(1801, 1800, '3-FACHE LOSE LEON', 'TROPHY_TYPE_TREBLE_LOTTERY_TICKETS', 'TREBLE_LOTTERY_TICKETS', null, null,
                   null, null, null, null, null, null, null, 1);
  
  /* private sale eval group */
  insertTrophySaleEvalGroup(900102,
            1800,  
            9001,
            1001,
            2,
            to_date('2012-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
  
  /* business sale eval group */
  insertTrophySaleEvalGroup(900202,
            1800,  
            9002,
            1002,
            2,
            to_date('2012-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);


  /* Trophy: "TOP 1" */
  insertCustomTrophy(1900, null, null, 'SNSL2012_TOP_1');
  insertTrophyStep(1901, 1900, 'HEUTE SPITZENREITER', 'TROPHY_TYPE_TOP_1', 'TOP_1', '1 Freispiel für die slotmachine', null,
                   null, null, null, null, null, null, null, 1);
  
  /* private sale eval group */
  insertTrophySaleEvalGroup(900103,
            1900,  
            9001,
            1001,
            3,
            to_date('2012-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
  
  /* business sale eval group */
  insertTrophySaleEvalGroup(900203,
            1900,  
            9002,
            1002,
            3,
            to_date('2012-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);


  /* Trophy: "TOP 10" */
  insertCustomTrophy(2000, null, null, 'SNSL2012_TOP_10');
  insertTrophyStep(2001, 2000, 'HEUTE TOP 10', 'TROPHY_TYPE_TOP_10', 'TOP_10', '1 Freispiel für die slotmachine', null,
                   null, null, null, null, null, null, null, 1);
  
  /* private sale eval group */
  insertTrophySaleEvalGroup(900104,
            2000,  
            9001,
            1001,
            4,
            to_date('2012-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
  
  /* business sale eval group */
  insertTrophySaleEvalGroup(900204,
            2000,  
            9002,
            1002,
            4,
            to_date('2012-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2012-10-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
            to_date('2013-01-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
            1);
  
  commit;
end;

