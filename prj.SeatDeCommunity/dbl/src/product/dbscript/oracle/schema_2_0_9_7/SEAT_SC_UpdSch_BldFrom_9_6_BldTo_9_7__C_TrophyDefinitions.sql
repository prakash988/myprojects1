/*
  STAMMTISCH trophy redefinition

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
        aPresent IN nvarchar2,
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
      PRESENT,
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
      aPresent,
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
  delete from DSC_TROPHY_SE_GROUP
  where TROPHY_ID = 400;

  delete from DSC_TROPHY_STEP
  where TROPHY_ID = 400;

  delete from DSC_CUSTOM_TROPHY
  where TROPHY_ID = 400;

  delete from DSC_TROPHY
  where TROPHY_ID = 400;

  /* Verkäufer Stammtisch */
  insertCustomTrophy(410, null, 'SM_2011_T1');
  insertTrophyStep(411, 410, 'VERKÄUFER STAMMTISCH TERTIAL 1', 'TROPHY_TYPE_SALESMAN_TRAINING', null, 1, 10, null, null, 1);
  insertCustomTrophy(420, null, 'SM_2011_T2');
  insertTrophyStep(421, 420, 'VERKÄUFER STAMMTISCH TERTIAL 2', 'TROPHY_TYPE_SALESMAN_TRAINING', null, 1, 10, null, null, 1);
  insertCustomTrophy(430, null, 'SM_2011_T3');
  insertTrophyStep(431, 430, 'VERKÄUFER STAMMTISCH TERTIAL 3', 'TROPHY_TYPE_SALESMAN_TRAINING', null, 1, 10, null, null, 1);


  /* Club 2011 - Retail */

  insertTrophySaleEvalGroup(100107,
        410,  
        1001,
        4,
        to_date('2010-12-24 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);

  insertTrophySaleEvalGroup(100108,
        420,  
        1001,
        4,
        to_date('2010-12-24 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        2);

  insertTrophySaleEvalGroup(100109,
        430,  
        1001,
        4,
        to_date('2010-12-24 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        3);



  /* Club 2011 - Wholesale */

  insertTrophySaleEvalGroup(100207,
        410,  
        1002,
        4,
        to_date('2010-12-24 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);

  insertTrophySaleEvalGroup(100208,
        420,  
        1002,
        4,
        to_date('2010-12-24 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        2);

  insertTrophySaleEvalGroup(100209,
        430,  
        1002,
        4,
        to_date('2010-12-24 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        3);



  /* Spring 2011 - Retail */

  insertTrophySaleEvalGroup(200107,
        410,  
        2001,
        4,
        to_date('2010-12-24 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);

  insertTrophySaleEvalGroup(200108,
        420,  
        2001,
        4,
        to_date('2010-12-24 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        2);

  insertTrophySaleEvalGroup(200109,
        430,  
        2001,
        4,
        to_date('2010-12-24 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        3);


  /* Spring 2011 - Wholesale */

  insertTrophySaleEvalGroup(200207,
        410,  
        2002,
        4,
        to_date('2010-12-24 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);

  insertTrophySaleEvalGroup(200208,
        420,  
        2002,
        4,
        to_date('2010-12-24 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        2);

  insertTrophySaleEvalGroup(200209,
        430,  
        2002,
        4,
        to_date('2010-12-24 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        3);

  commit;
end;
/

