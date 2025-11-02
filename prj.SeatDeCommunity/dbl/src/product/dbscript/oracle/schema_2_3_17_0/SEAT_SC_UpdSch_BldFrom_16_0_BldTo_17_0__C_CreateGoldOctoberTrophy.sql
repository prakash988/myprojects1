/*
  New trophy definition

  (c) 2011 Baader Computer, Roman Kunovsky
*/

SET SERVEROUTPUT ON size 1000000;

declare

  procedure insertCarTrophy(aTrophyId IN int,  
        aTrophyImageCode IN varchar2,
        aTrophyName IN varchar2,
        aValidCarLineCodes IN varchar2,
        aValidCarModelCodes IN varchar2,
        aValidEquipmentLineNames IN varchar2,
        aValidCustomerCategoryCodes IN varchar2) is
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
      VALID_CUSTOMER_CATEGORY_CODES
    )
    values (
      aTrophyId,
      aValidCarLineCodes,
      aValidCarModelCodes,
      aValidEquipmentLineNames,
      aValidCustomerCategoryCodes
    );
    
  end; 
  
  procedure insertMultiplierTrophy(aTrophyId IN int,  
        aTrophyImageCode IN varchar2,
        aTrophyName IN varchar2,
        aMultiplier IN number,
        aValidCarLineCodes IN varchar2,
        aValidCarModelCodes IN varchar2,
        aValidEquipmentLineNames IN varchar2,
        aValidCustomerCategoryCodes IN varchar2) is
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
      VALID_CAR_LINE_CODES,
      VALID_CAR_MODEL_CODES,
      VALID_EQUIPMENT_LINE_NAMES,
      VALID_CUSTOMER_CATEGORY_CODES
    )
    values (
      aTrophyId,
      aMultiplier,
      aValidCarLineCodes,
      aValidCarModelCodes,
      aValidEquipmentLineNames,
      aValidCustomerCategoryCodes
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
        aTrophyLimit IN int,
        aCount IN int,
        aPoints IN int,
        aBonus IN number,
        aBonusType IN char,
        aPresentName IN nvarchar2,
        aPresentCode IN nvarchar2,
        aSortOrder IN int) is
  begin
    insert into DSC_TROPHY_STEP (
      TROPHY_STEP_ID,
      TROPHY_ID,
      TROPHY_STEP_NAME,
      TROPHY_TYPE_IMAGE_CODE,
      TROPHY_LIMIT,
      COUNT,
      POINTS,
      BONUS,
      BONUS_TYPE,
      PRESENT_NAME,
      PRESENT_CODE,
      SORT_ORDER
    )
    values (
      aTrophyStepId,
      aTrophyId,
      aTrophyStepName,
      aTrophyTypeImageCode,
      aTrophyLimit,
      aCount,
      aPoints,
      aBonus,
      aBonusType,
      aPresentName,
      aPresentCode,
      aSortOrder
    );
  end; 

  procedure insertTrophySaleEvalGroup(aTrophySaleEvaluationGroupId IN int,
        aTrophyId IN int,  
        aSaleEvaluationGroupId IN int,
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
      aTrophyGroupNumber,
      aTrophyEvaluationStartDate,
      aTrophyEvaluationEndDate,
      aSaleRegistrationStartDate,
      aSaleRegistrationEndDate,
      aSortOrder
    );
  end; 

begin
  /* Change of the sort order */
  update DSC_TROPHY_SE_GROUP
  set TROPHY_GROUP_NUMBER = 8
  where SALE_EVALUATION_GROUP_ID in (1001, 1002) and TROPHY_ID = 200;
  
  update DSC_TROPHY_SE_GROUP
  set TROPHY_GROUP_NUMBER = TROPHY_GROUP_NUMBER - 1
  where SALE_EVALUATION_GROUP_ID in (1001, 1002) and TROPHY_GROUP_NUMBER > 3;

  update DSC_TROPHY_SE_GROUP
  set TROPHY_GROUP_NUMBER = 7
  where SALE_EVALUATION_GROUP_ID in (1001, 1002) and TROPHY_ID = 200;


  update DSC_TROPHY_SE_GROUP
  set TROPHY_GROUP_NUMBER = TROPHY_GROUP_NUMBER + 1
  where SALE_EVALUATION_GROUP_ID = 1001;


  /* Trophy: "Goldener Oktober" - for retail */
  insertCarTrophy(700, null, 'TROPHÄE GOLDENER OCTOBER', null, null, null, 'PRIVAT');
  insertTrophyStep(701, 700, '5 FAHRZEUGE VERKAUFT', 'TROPHY_TYPE_BONUS', null, 5, null, 500, 'S', null, null, 1);
  insertTrophyStep(702, 700, '7 FAHRZEUGE VERKAUFT', 'TROPHY_TYPE_BONUS', null, 7, null, 200, 'S', null, null, 2);
  insertTrophyStep(703, 700, '9 FAHRZEUGE VERKAUFT', 'TROPHY_TYPE_BONUS', null, 9, null, 200, 'S', null, null, 3);
  insertTrophyStep(704, 700, '11 FAHRZEUGE VERKAUFT', 'TROPHY_TYPE_BONUS', null, 11, null, 200, 'S', null, null, 4);
  insertTrophyStep(705, 700, '13 FAHRZEUGE VERKAUFT', 'TROPHY_TYPE_BONUS', null, 13, null, 200, 'S', null, null, 5);


  insertTrophySaleEvalGroup(100112,
        700,  
        1001,
        1,
        to_date('2011-10-10 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-10-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-10-10 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-11-04 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);

  commit;
end;
/

