/*
  New trophy definition

  (c) 2011 Baader Computer, Roman Kunovsky
*/

SET SERVEROUTPUT ON size 1000000;

declare

  procedure insertCarTrophy(aTrophyId IN int,  
        aTrophyImageCode IN varchar2,
        aValidCarLineCodes IN varchar2,
        aValidCarModelCodes IN varchar2,
        aValidEquipmentLineNames IN varchar2) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_IMAGE_CODE
    )
    values (
      aTrophyId,
      'C',
      aTrophyImageCode
    );
    
    insert into DSC_CAR_TROPHY (
      TROPHY_ID,
      VALID_CAR_LINE_CODES,
      VALID_CAR_MODEL_CODES,
      VALID_EQUIPMENT_LINE_NAMES
    )
    values (
      aTrophyId,
      aValidCarLineCodes,
      aValidCarModelCodes,
      aValidEquipmentLineNames
    );
    
  end; 
  
  procedure insertMultiplierTrophy(aTrophyId IN int,  
        aTrophyImageCode IN varchar2,
        aMultiplier IN number,
        aValidCarLineCodes IN varchar2,
        aValidCarModelCodes IN varchar2,
        aValidEquipmentLineNames IN varchar2) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_IMAGE_CODE
    )
    values (
      aTrophyId,
      'M',
      aTrophyImageCode
    );
    
    insert into DSC_MULTIPLIER_TROPHY (
      TROPHY_ID,
      MULTIPLIER,
      VALID_CAR_LINE_CODES,
      VALID_CAR_MODEL_CODES,
      VALID_EQUIPMENT_LINE_NAMES
    )
    values (
      aTrophyId,
      aMultiplier,
      aValidCarLineCodes,
      aValidCarModelCodes,
      aValidEquipmentLineNames
    );
    
  end; 

  procedure insertCustomTrophy(aTrophyId IN int,  
        aTrophyImageCode IN varchar2,
        aCustomTrophyCode IN varchar2) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      TROPHY_IMAGE_CODE
    )
    values (
      aTrophyId,
      'U',
      aTrophyImageCode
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
        aSortOrder IN int) is
  begin
    insert into DSC_TROPHY_SE_GROUP (
      TROPHY_SE_GROUP_ID,
      TROPHY_ID,
      SALE_EVALUATION_GROUP_ID,
      TROPHY_GROUP_NUMBER,
      TROPHY_EVALUATION_START_DATE,
      TROPHY_EVALUATION_END_DATE,
      SORT_ORDER    
    )
    values (
      aTrophySaleEvaluationGroupId,
      aTrophyId,
      aSaleEvaluationGroupId,
      aTrophyGroupNumber,
      aTrophyEvaluationStartDate,
      aTrophyEvaluationEndDate,
      aSortOrder
    );
  end; 

begin
  /* Trophy: IBIZA ST */
  insertCarTrophy(220, 'CAR_IBIZA_ST', '6J8', null, null);
  insertTrophyStep(221, 220, '10 IBIZA ST VERKAUFT', 'TROPHY_TYPE_POINTS_BONUS', null, 10, 0, 1250, 'S', null, null, 1);
  insertTrophyStep(222, 220, '15 IBIZA ST VERKAUFT', 'TROPHY_TYPE_POINTS_BONUS', null, 15, 0, 1250, 'S', null, null, 2);
  insertTrophyStep(223, 220, '20 IBIZA ST VERKAUFT', 'TROPHY_TYPE_POINTS_BONUS', null, 20, 0, 1250, 'S', null, null, 3);
  insertTrophyStep(224, 220, '25 IBIZA ST VERKAUFT', 'TROPHY_TYPE_POINTS_BONUS', null, 25, 0, 1250, 'S', null, null, 4);

  update DSC_TROPHY_SE_GROUP
  set TROPHY_GROUP_NUMBER = TROPHY_GROUP_NUMBER + 1
  where SALE_EVALUATION_GROUP_ID in (1001, 1002) and TROPHY_GROUP_NUMBER > 3;


  /* Club 2011 - Retail */

  insertTrophySaleEvalGroup(100111,
        220,  
        1001,
        4,
        to_date('2011-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);


  /* Club 2011 - Wholesale */

  insertTrophySaleEvalGroup(100211,
        220,  
        1002,
        4,
        to_date('2011-07-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);

  commit;
end;
/

