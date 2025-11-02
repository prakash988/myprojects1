/*
  Creates test dealer evaluations for the specific dealers
  (c) 2010 Baader Computer, Jiri Pergl
*/

SET SERVEROUTPUT ON size 1000000;

declare 

locDealerNumber_1 varchar(20);
locDealerNumber_2 varchar(20);
locDealerNumber_3 varchar(20);
locDealerNumber_4 varchar(20);
locDealerId_1 int;
locDealerId_2 int;
locDealerId_3 int;
locDealerId_4 int;


  function getDealerId(aDealerNumber in varchar) return int
    is
      locDealerId int;
    begin
     select DEALER_ID into locDealerId from DSY_DEALER where DEALER_NUMBER = aDealerNumber;
     return locDealerId;
    end;

  function genNextDealerReferenceValueId return int
    is
      locNewDealerReferenceValueId int;
    begin
      select S_DSC_DEALER_REFERENCE_VALUE.nextval
      into locNewDealerReferenceValueId
      from dual;
      
      return locNewDealerReferenceValueId;
    end;
  
  function generateNextDealerEvaluationId return int 
    is
      locNewDealerEvaluationId int;
    begin
      select S_DSC_DEALER_EVALUATION.nextval
      into locNewDealerEvaluationId
      from dual;
      
      return locNewDealerEvaluationId;
    end;


  function getIncrementId(aLastId in int) return int
    is 
    locNewId int;
    begin
      locNewId := aLastId + 1;
      return locNewId;
    end;
   
  procedure createDealerEvaluation(aDealerEvaluationGroupId in int, aDealerEvaluationPeriod in int, aDealerId in int, aPoints in int, aReferenceValue in int)
   is
    locDealerEvaluationId int;
   begin
    locDealerEvaluationId := generateNextDealerEvaluationId;
     insert into DSC_DEALER_EVALUATION (DEALER_EVALUATION_ID, DEALER_EVALUATION_GROUP_ID, DEALER_EVALUATION_PERIOD_ID, DEALER_ID, POINTS, REFERENCE_VALUE) 
     values (locDealerEvaluationId, aDealerEvaluationGroupId, aDealerEvaluationPeriod, aDealerId, aPoints, aReferenceValue);
   end;
   
   procedure createDealerReferenceValue(aDealerEvaluationGroupId in int, aDealerId in int, aNormalizedReferenceValue in int)
    is
    locDealerReferenceValueId int;
    begin
    locDealerReferenceValueId := genNextDealerReferenceValueId;
      insert into DSC_DEALER_REFERENCE_VALUE (DEALER_REFERENCE_VALUE_ID, DEALER_EVALUATION_GROUP_ID, DEALER_ID, NORMALIZED_REFERENCE_VALUE)
      values (locDealerReferenceValueId, aDealerEvaluationGroupId, aDealerId, aNormalizedReferenceValue);
    end;



begin
  locDealerNumber_1 := '40789';
  locDealerNumber_2 := '40313';
  locDealerNumber_3 := '41921';
  locDealerNumber_4 := '42153';
  locDealerId_1 := getDealerId(locDealerNumber_1);
  locDealerId_2 := getDealerId(locDealerNumber_2);
  locDealerId_3 := getDealerId(locDealerNumber_3);
  locDealerId_4 := getDealerId(locDealerNumber_4);
 
  
  /* Creates data for dealer 1 */
  createDealerReferenceValue('404', locDealerId_1, '60');
  createDealerReferenceValue('405', locDealerId_1, '36');
  createDealerReferenceValue('406', locDealerId_1, '48');
  createDealerReferenceValue('407', locDealerId_1, '500');
   
  createDealerEvaluation('401', '401', locDealerId_1, '10', '100');
  createDealerEvaluation('401', '402', locDealerId_1, '7', '70');
  createDealerEvaluation('401', '403', locDealerId_1, '12', '120');
  createDealerEvaluation('401', '404', locDealerId_1, '5', '5');
  createDealerEvaluation('401', '405', locDealerId_1, '1', '3');
  createDealerEvaluation('401', '406', locDealerId_1, '2', '4');
  createDealerEvaluation('401', '407', locDealerId_1, '40', '40');
  
  createDealerEvaluation('402', '401', locDealerId_1, '8', '100');
  createDealerEvaluation('402', '402', locDealerId_1, '6', '70');
  createDealerEvaluation('402', '403', locDealerId_1, '10', '120');
  createDealerEvaluation('402', '404', locDealerId_1, '3', '5');
  createDealerEvaluation('402', '405', locDealerId_1, '1', '3');
  createDealerEvaluation('402', '406', locDealerId_1, '3', '4');
  createDealerEvaluation('402', '407', locDealerId_1, '38', '40');
  
  createDealerEvaluation('403', '401', locDealerId_1, '6', '100');
  createDealerEvaluation('403', '402', locDealerId_1, '5', '70');
  createDealerEvaluation('403', '403', locDealerId_1, '8', '120');
  createDealerEvaluation('403', '404', locDealerId_1, '6', '5');
  createDealerEvaluation('403', '405', locDealerId_1, '2', '3');
  createDealerEvaluation('403', '406', locDealerId_1, '2', '4');
  createDealerEvaluation('403', '407', locDealerId_1, '42', '40');
  
  createDealerEvaluation('404', '401', locDealerId_1, '14', '100');
  createDealerEvaluation('404', '402', locDealerId_1, '5', '70');
  createDealerEvaluation('404', '403', locDealerId_1, '13', '120');
  createDealerEvaluation('404', '404', locDealerId_1, '3', '5');
  createDealerEvaluation('404', '405', locDealerId_1, '1', '3');
  createDealerEvaluation('404', '406', locDealerId_1, '1', '4');
  createDealerEvaluation('404', '407', locDealerId_1, '38', '40');
  
  createDealerEvaluation('405', '401', locDealerId_1, '12', '100');
  createDealerEvaluation('405', '402', locDealerId_1, '8', '70');
  createDealerEvaluation('405', '403', locDealerId_1, '11', '120');
  createDealerEvaluation('405', '404', locDealerId_1, '4', '5');
  createDealerEvaluation('405', '405', locDealerId_1, '1', '3');
  createDealerEvaluation('405', '406', locDealerId_1, '3', '4');
  createDealerEvaluation('405', '407', locDealerId_1, '40', '40');
  
  createDealerEvaluation('406', '401', locDealerId_1, '10', '100');
  createDealerEvaluation('406', '402', locDealerId_1, '8', '70');
  createDealerEvaluation('406', '403', locDealerId_1, '9', '120');
  createDealerEvaluation('406', '404', locDealerId_1, '5', '5');
  createDealerEvaluation('406', '405', locDealerId_1, '2', '3');
  createDealerEvaluation('406', '406', locDealerId_1, '2', '4');
  createDealerEvaluation('406', '407', locDealerId_1, '41', '40');
  
   createDealerEvaluation('407', '401', locDealerId_1, '9', '100');
  createDealerEvaluation('407', '402', locDealerId_1, '7', '70');
  createDealerEvaluation('407', '403', locDealerId_1, '12', '120');
  createDealerEvaluation('407', '404', locDealerId_1, '5', '5');
  createDealerEvaluation('407', '405', locDealerId_1, '1', '3');
  createDealerEvaluation('407', '406', locDealerId_1, '2', '4');
  createDealerEvaluation('407', '407', locDealerId_1, '40', '40');
  
  /*Creates data for dealer 2*/
  
  createDealerReferenceValue('404', locDealerId_2, '72');
  createDealerReferenceValue('405', locDealerId_2, '48');
  createDealerReferenceValue('406', locDealerId_2, '60');
  createDealerReferenceValue('407', locDealerId_2, '600');
   
  createDealerEvaluation('401', '401', locDealerId_2, '11', '100');
  createDealerEvaluation('401', '402', locDealerId_2, '8', '70');
  createDealerEvaluation('401', '403', locDealerId_2, '13', '120');
  createDealerEvaluation('401', '404', locDealerId_2, '6', '6');
  createDealerEvaluation('401', '405', locDealerId_2, '2', '4');
  createDealerEvaluation('401', '406', locDealerId_2, '3', '5');
  createDealerEvaluation('401', '407', locDealerId_2, '41', '50');
  
  createDealerEvaluation('402', '401', locDealerId_2, '9', '100');
  createDealerEvaluation('402', '402', locDealerId_2, '7', '70');
  createDealerEvaluation('402', '403', locDealerId_2, '11', '120');
  createDealerEvaluation('402', '404', locDealerId_2, '4', '6');
  createDealerEvaluation('402', '405', locDealerId_2, '2', '4');
  createDealerEvaluation('402', '406', locDealerId_2, '4', '5');
  createDealerEvaluation('402', '407', locDealerId_2, '39', '50');
  
  createDealerEvaluation('403', '401', locDealerId_2, '7', '100');
  createDealerEvaluation('403', '402', locDealerId_2, '6', '70');
  createDealerEvaluation('403', '403', locDealerId_2, '9', '120');
  createDealerEvaluation('403', '404', locDealerId_2, '7', '6');
  createDealerEvaluation('403', '405', locDealerId_2, '3', '4');
  createDealerEvaluation('403', '406', locDealerId_2, '3', '5');
  createDealerEvaluation('403', '407', locDealerId_2, '43', '50');
  
  createDealerEvaluation('404', '401', locDealerId_2, '13', '100');
  createDealerEvaluation('404', '402', locDealerId_2, '6', '70');
  createDealerEvaluation('404', '403', locDealerId_2, '14', '120');
  createDealerEvaluation('404', '404', locDealerId_2, '4', '6');
  createDealerEvaluation('404', '405', locDealerId_2, '2', '4');
  createDealerEvaluation('404', '406', locDealerId_2, '2', '5');
  createDealerEvaluation('404', '407', locDealerId_2, '39', '50');
  
  createDealerEvaluation('405', '401', locDealerId_2, '11', '100');
  createDealerEvaluation('405', '402', locDealerId_2, '9', '70');
  createDealerEvaluation('405', '403', locDealerId_2, '12', '120');
  createDealerEvaluation('405', '404', locDealerId_2, '5', '6');
  createDealerEvaluation('405', '405', locDealerId_2, '2', '4');
  createDealerEvaluation('405', '406', locDealerId_2, '4', '5');
  createDealerEvaluation('405', '407', locDealerId_2, '39', '50');
  
  createDealerEvaluation('406', '401', locDealerId_2, '9', '100');
  createDealerEvaluation('406', '402', locDealerId_2, '7', '70');
  createDealerEvaluation('406', '403', locDealerId_2, '6', '120');
  createDealerEvaluation('406', '404', locDealerId_2, '4', '6');
  createDealerEvaluation('406', '405', locDealerId_2, '1', '4');
  createDealerEvaluation('406', '406', locDealerId_2, '1', '5');
  createDealerEvaluation('406', '407', locDealerId_2, '37', '50');
  
  createDealerEvaluation('407', '401', locDealerId_2, '7', '100');
  createDealerEvaluation('407', '402', locDealerId_2, '6', '70');
  createDealerEvaluation('407', '403', locDealerId_2, '8', '120');
  createDealerEvaluation('407', '404', locDealerId_2, '2', '6');
  createDealerEvaluation('407', '405', locDealerId_2, '2', '4');
  createDealerEvaluation('407', '406', locDealerId_2, '1', '5');
  createDealerEvaluation('407', '407', locDealerId_2, '35', '50');
  
  /* Creates data for dealer 3 */
  
  createDealerReferenceValue('404', locDealerId_3, '48');
  createDealerReferenceValue('405', locDealerId_3, '24');
  createDealerReferenceValue('406', locDealerId_3, '36');
  createDealerReferenceValue('407', locDealerId_3, '400');
   
  createDealerEvaluation('401', '401', locDealerId_3, '5', '100');
  createDealerEvaluation('401', '402', locDealerId_3, '4', '70');
  createDealerEvaluation('401', '403', locDealerId_3, '6', '120');
  createDealerEvaluation('401', '404', locDealerId_3, '2', '4');
  createDealerEvaluation('401', '405', locDealerId_3, '1', '2');
  createDealerEvaluation('401', '406', locDealerId_3, '2', '3');
  createDealerEvaluation('401', '407', locDealerId_3, '20', '35');
  
  createDealerEvaluation('402', '401', locDealerId_3, '5', '100');
  createDealerEvaluation('402', '402', locDealerId_3, '4', '70');
  createDealerEvaluation('402', '403', locDealerId_3, '6', '120');
  createDealerEvaluation('402', '404', locDealerId_3, '3', '4');
  createDealerEvaluation('402', '405', locDealerId_3, '1', '2');
  createDealerEvaluation('402', '406', locDealerId_3, '3', '3');
  createDealerEvaluation('402', '407', locDealerId_3, '30', '35');
  
  createDealerEvaluation('403', '401', locDealerId_3, '13', '100');
  createDealerEvaluation('403', '402', locDealerId_3, '10', '70');
  createDealerEvaluation('403', '403', locDealerId_3, '13', '120');
  createDealerEvaluation('403', '404', locDealerId_3, '7', '4');
  createDealerEvaluation('403', '405', locDealerId_3, '3', '2');
  createDealerEvaluation('403', '406', locDealerId_3, '1', '3');
  createDealerEvaluation('403', '407', locDealerId_3, '42', '35');
  
  createDealerEvaluation('404', '401', locDealerId_3, '14', '100');
  createDealerEvaluation('404', '402', locDealerId_3, '5', '70');
  createDealerEvaluation('404', '403', locDealerId_3, '13', '120');
  createDealerEvaluation('404', '404', locDealerId_3, '3', '4');
  createDealerEvaluation('404', '405', locDealerId_3, '1', '2');
  createDealerEvaluation('404', '406', locDealerId_3, '1', '3');
  createDealerEvaluation('404', '407', locDealerId_3, '32', '35');
  
  createDealerEvaluation('405', '401', locDealerId_3, '20', '100');
  createDealerEvaluation('405', '402', locDealerId_3, '11', '70');
  createDealerEvaluation('405', '403', locDealerId_3, '9', '120');
  createDealerEvaluation('405', '404', locDealerId_3, '5', '4');
  createDealerEvaluation('405', '405', locDealerId_3, '2', '2');
  createDealerEvaluation('405', '406', locDealerId_3, '1', '3');
  createDealerEvaluation('405', '407', locDealerId_3, '12', '35');
  
  createDealerEvaluation('406', '401', locDealerId_3, '7', '100');
  createDealerEvaluation('406', '402', locDealerId_3, '5', '70');
  createDealerEvaluation('406', '403', locDealerId_3, '15', '120');
  createDealerEvaluation('406', '404', locDealerId_3, '3', '4');
  createDealerEvaluation('406', '405', locDealerId_3, '1', '2');
  createDealerEvaluation('406', '406', locDealerId_3, '3', '3');
  createDealerEvaluation('406', '407', locDealerId_3, '11', '35');
  
   createDealerEvaluation('407', '401', locDealerId_3, '14', '100');
  createDealerEvaluation('407', '402', locDealerId_3, '9', '70');
  createDealerEvaluation('407', '403', locDealerId_3, '8', '120');
  createDealerEvaluation('407', '404', locDealerId_3, '4', '4');
  createDealerEvaluation('407', '405', locDealerId_3, '1', '2');
  createDealerEvaluation('407', '406', locDealerId_3, '2', '3');
  createDealerEvaluation('407', '407', locDealerId_3, '35', '35');
  
  /* Creates data for dealer 4 */
   createDealerReferenceValue('404', locDealerId_4, '60');
  createDealerReferenceValue('405', locDealerId_4, '36');
  createDealerReferenceValue('406', locDealerId_4, '48');
  createDealerReferenceValue('407', locDealerId_4, '500');
   
  createDealerEvaluation('401', '401', locDealerId_4, '20', '100');
  createDealerEvaluation('401', '402', locDealerId_4, '9', '70');
  createDealerEvaluation('401', '403', locDealerId_4, '18', '120');
  createDealerEvaluation('401', '404', locDealerId_4, '7', '5');
  createDealerEvaluation('401', '405', locDealerId_4, '2', '3');
  createDealerEvaluation('401', '406', locDealerId_4, '2', '4');
  createDealerEvaluation('401', '407', locDealerId_4, '38', '40');
  
  createDealerEvaluation('402', '401', locDealerId_4, '14', '100');
  createDealerEvaluation('402', '402', locDealerId_4, '8', '70');
  createDealerEvaluation('402', '403', locDealerId_4, '11', '120');
  createDealerEvaluation('402', '404', locDealerId_4, '3', '5');
  createDealerEvaluation('402', '405', locDealerId_4, '3', '3');
  createDealerEvaluation('402', '406', locDealerId_4, '4', '4');
  createDealerEvaluation('402', '407', locDealerId_4, '37', '40');
  
  createDealerEvaluation('403', '401', locDealerId_4, '14', '100');
  createDealerEvaluation('403', '402', locDealerId_4, '2', '70');
  createDealerEvaluation('403', '403', locDealerId_4, '3', '120');
  createDealerEvaluation('403', '404', locDealerId_4, '3', '5');
  createDealerEvaluation('403', '405', locDealerId_4, '1', '3');
  createDealerEvaluation('403', '406', locDealerId_4, '3', '4');
  createDealerEvaluation('403', '407', locDealerId_4, '35', '40');
  
  createDealerEvaluation('404', '401', locDealerId_4, '16', '100');
  createDealerEvaluation('404', '402', locDealerId_4, '1', '70');
  createDealerEvaluation('404', '403', locDealerId_4, '9', '120');
  createDealerEvaluation('404', '404', locDealerId_4, '4', '5');
  createDealerEvaluation('404', '405', locDealerId_4, '2', '3');
  createDealerEvaluation('404', '406', locDealerId_4, '5', '4');
  createDealerEvaluation('404', '407', locDealerId_4, '20', '40');
  
  createDealerEvaluation('405', '401', locDealerId_4, '2', '100');
  createDealerEvaluation('405', '402', locDealerId_4, '2', '70');
  createDealerEvaluation('405', '403', locDealerId_4, '3', '120');
  createDealerEvaluation('405', '404', locDealerId_4, '1', '5');
  createDealerEvaluation('405', '405', locDealerId_4, '1', '3');
  createDealerEvaluation('405', '406', locDealerId_4, '1', '4');
  createDealerEvaluation('405', '407', locDealerId_4, '10', '40');
  
  createDealerEvaluation('406', '401', locDealerId_4, '13', '100');
  createDealerEvaluation('406', '402', locDealerId_4, '9', '70');
  createDealerEvaluation('406', '403', locDealerId_4, '8', '120');
  createDealerEvaluation('406', '404', locDealerId_4, '4', '5');
  createDealerEvaluation('406', '405', locDealerId_4, '3', '3');
  createDealerEvaluation('406', '406', locDealerId_4, '1', '4');
  createDealerEvaluation('406', '407', locDealerId_4, '29', '40');
  
   createDealerEvaluation('407', '401', locDealerId_4, '19', '100');
  createDealerEvaluation('407', '402', locDealerId_4, '9', '70');
  createDealerEvaluation('407', '403', locDealerId_4, '9', '120');
  createDealerEvaluation('407', '404', locDealerId_4, '1', '5');
  createDealerEvaluation('407', '405', locDealerId_4, '4', '3');
  createDealerEvaluation('407', '406', locDealerId_4, '3', '4');
  createDealerEvaluation('407', '407', locDealerId_4, '32', '40');
  commit;
end;

