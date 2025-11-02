/*
  This script generates new database objects

  (c) 2010 Baader Computer, Roman Kunovsky
*/


SET SERVEROUTPUT ON size 1000000;

declare

  procedure insertCarTrophy(aTrophyId IN int,  
        aImageCode IN varchar2,
        aValidCarLineCodes IN varchar2,
        aValidCarModelCodes IN varchar2,
        aValidEquipmentLineNames IN varchar2) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      IMAGE_CODE
    )
    values (
      aTrophyId,
      'C',
      aImageCode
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
        aImageCode IN varchar2,
        aMultiplier IN number,
        aValidCarLineCodes IN varchar2,
        aValidCarModelCodes IN varchar2,
        aValidEquipmentLineNames IN varchar2) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      IMAGE_CODE
    )
    values (
      aTrophyId,
      'M',
      aImageCode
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
        aImageCode IN varchar2,
        aCustomTrophyCode IN varchar2) is
  begin
    insert into DSC_TROPHY (
      TROPHY_ID,
      TROPHY_TYPE,
      IMAGE_CODE
    )
    values (
      aTrophyId,
      'U',
      aImageCode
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
        aCount IN int,
        aPoints IN int,
        aBonus IN number,
        aSortOrder IN int) is
  begin
    insert into DSC_TROPHY_STEP (
      TROPHY_STEP_ID,
      TROPHY_ID,
      TROPHY_STEP_NAME,
      COUNT,
      POINTS,
      BONUS,
      SORT_ORDER
    )
    values (
      aTrophyStepId,
      aTrophyId,
      aTrophyStepName,
      aCount,
      aPoints,
      aBonus,
      aSortOrder
    );
  end; 

  procedure insertTrophySaleEvalGroup(aTrophySaleEvaluationGroupId IN int,
        aTrophyId IN int,  
        aSaleEvaluationGroupId IN int,
        aTrophyGroupNumber IN int,
        aValidityStartDate IN date,
        aValidityEndDate IN date,
        aSortOrder IN int) is
  begin
    insert into DSC_TROPHY_SE_GROUP (
      TROPHY_SE_GROUP_ID,
      TROPHY_ID,
      SALE_EVALUATION_GROUP_ID,
      TROPHY_GROUP_NUMBER,
      VALIDITY_START_DATE,
      VALIDITY_END_DATE,
      SORT_ORDER    
    )
    values (
      aTrophySaleEvaluationGroupId,
      aTrophyId,
      aSaleEvaluationGroupId,
      aTrophyGroupNumber,
      aValidityStartDate,
      aValidityEndDate,
      aSortOrder
    );
  end; 

begin
  /* FR / Cupra */
  insertCarTrophy(100, 'CAR_CUPRA_FR', null, null, 'FR;Cupra;CUPRA');
  insertTrophyStep(101, 100, '5 FR/CUPRA VERKAUFT', 5, 50, null, 1);
  insertTrophyStep(102, 100, '10 FR/CUPRA VERKAUFT', 10, 50, null, 2);
  insertTrophyStep(103, 100, '15 FR/CUPRA VERKAUFT', 15, 100, null, 3);
  insertTrophyStep(104, 100, '20 FR/CUPRA VERKAUFT', 20, 100, null, 4);
  insertTrophyStep(105, 100, '25 FR/CUPRA VERKAUFT', 25, 150, null, 5);
  
  /* IBIZA ST */
  insertCarTrophy(200, 'CAR_IBIZA_ST', '6J8', null, null);
  insertTrophyStep(201, 200, '10 IBIZA ST VERKAUFT', 10, 50, null, 1);
  insertTrophyStep(202, 200, '20 IBIZA ST VERKAUFT', 20, 50, 75, 2);
  insertTrophyStep(203, 200, '30 IBIZA ST VERKAUFT', 30, 100, 100, 3);
  insertTrophyStep(204, 200, '40 IBIZA ST VERKAUFT', 40, 100, 150, 4);
  insertTrophyStep(205, 200, '50 IBIZA ST VERKAUFT', 50, 150, 200, 5);

  /* IBIZA ST - without bonus */
  insertCarTrophy(210, 'CAR_IBIZA_ST', '6J8', null, null);
  insertTrophyStep(211, 210, '10 IBIZA ST VERKAUFT', 10, 50, null, 1);
  insertTrophyStep(212, 210, '20 IBIZA ST VERKAUFT', 20, 50, null, 2);
  insertTrophyStep(213, 210, '30 IBIZA ST VERKAUFT', 30, 100, null, 3);
  insertTrophyStep(214, 210, '40 IBIZA ST VERKAUFT', 40, 100, null, 4);
  insertTrophyStep(215, 210, '50 IBIZA ST VERKAUFT', 50, 150, null, 5);
  
  /* EXEO / ST */
  insertCarTrophy(300, 'CAR_EXEO_ST', '3R2;3R5', null, null);
  insertTrophyStep(301, 300, '10 EXEO/ST VERKAUFT', 10, 50, null, 1);
  insertTrophyStep(302, 300, '20 EXEO/ST VERKAUFT', 20, 50, null, 2);
  insertTrophyStep(303, 300, '30 EXEO/ST VERKAUFT', 30, 100, null, 3);
  insertTrophyStep(304, 300, '40 EXEO/ST VERKAUFT', 40, 100, null, 4);
  insertTrophyStep(305, 300, '50 EXEO/ST VERKAUFT', 50, 150, null, 5);
  
  /* Verkäufer Stammtisch */
  insertCustomTrophy(400, null, 'XXX');
  insertTrophyStep(401, 400, 'VERKÄUFER STAMMTISCH TERTIAL 1', 1, 10, null, 1);
  insertTrophyStep(402, 400, 'VERKÄUFER STAMMTISCH TERTIAL 2', 2, 10, null, 2);
  insertTrophyStep(403, 400, 'VERKÄUFER STAMMTISCH TERTIAL 3', 3, 10, null, 3);

  /* Double points EXEO/ST */
  insertMultiplierTrophy(510, 'CAR_DOUBLE_POINTS_EXEO_ST', 2, '3R2;3R5', null, null);
  insertTrophyStep(511, 510, 'DOPPELTE PUNKTZAHL EXEO/ST', null, null, null, 1);

  /* Double points EXEO/ST */
  insertMultiplierTrophy(520, 'CAR_DOUBLE_POINTS_IBIZA_ST', 2, '6J8', null, null);
  insertTrophyStep(521, 520, 'DOPPELTE PUNKTZAHL IBIZA ST', null, null, null, 1);


  /* Club 2011 - Retail */
  
  insertTrophySaleEvalGroup(100101,
        100,  
        1001,
        1,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);
  
  insertTrophySaleEvalGroup(100102,
        200,  
        1001,
        2,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);

  insertTrophySaleEvalGroup(100103,
        300,  
        1001,
        3,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);

  insertTrophySaleEvalGroup(100104,
        400,  
        1001,
        4,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);

  insertTrophySaleEvalGroup(100105,
        510,  
        1001,
        5,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);
  insertTrophySaleEvalGroup(100106,
        520,  
        1001,
        5,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        2);



  /* Club 2011 - Wholesale */
  
  insertTrophySaleEvalGroup(100201,
        100,  
        1002,
        1,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);
  
  insertTrophySaleEvalGroup(100202,
        200,  
        1002,
        2,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);

  insertTrophySaleEvalGroup(100203,
        300,  
        1002,
        3,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);

  insertTrophySaleEvalGroup(100204,
        400,  
        1002,
        4,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-12-31 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);

  insertTrophySaleEvalGroup(100205,
        510,  
        1002,
        5,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);
  insertTrophySaleEvalGroup(100206,
        520,  
        1002,
        5,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        2);




  /* Spring 2011 - Retail */
  
  insertTrophySaleEvalGroup(200101,
        100,  
        2001,
        1,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);
  
  insertTrophySaleEvalGroup(200102,
        210,  
        2001,
        2,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);

  insertTrophySaleEvalGroup(200103,
        300,  
        2001,
        3,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);

  insertTrophySaleEvalGroup(200104,
        400,  
        2001,
        4,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);

  insertTrophySaleEvalGroup(200105,
        510,  
        2001,
        5,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);
  insertTrophySaleEvalGroup(200106,
        520,  
        2001,
        5,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        2);



  /* Spring 2011 - Wholesale */
  
  insertTrophySaleEvalGroup(200201,
        100,  
        2002,
        1,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);
  
  insertTrophySaleEvalGroup(200202,
        210,  
        2002,
        2,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);

  insertTrophySaleEvalGroup(200203,
        300,  
        2002,
        3,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);

  insertTrophySaleEvalGroup(200204,
        400,  
        2002,
        4,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);

  insertTrophySaleEvalGroup(200205,
        510,  
        2002,
        5,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        1);
  insertTrophySaleEvalGroup(200206,
        520,  
        2002,
        5,
        to_date('2011-01-17 00:00:00', 'yyyy-mm-dd hh24:mi:ss'),
        to_date('2011-04-30 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
        2);

  commit;
end;
/




