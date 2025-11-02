/*
  This script updates the test data
  (c) 2015 Baader Computer, Jiri Pergl
*/

declare 
  locDealerId int;

begin
  select DEALER_ID into locDealerId from DSY_DEALER where DEALER_NUMBER=44563;
    
  insert into DSC_DEALER_AGREEMENT
    (DEALER_AGREEMENT_ID, AGREEMENT_ID, DEALER_ID, ACCEPTED_BY_DEALER_ID, AGREEMENT_DATE)
  values(7, 13, locDealerId, locDealerId, to_date('2015-03-12 08:56:00', 'yyyy-mm-dd hh24:mi:ss'));


  select DEALER_ID into locDealerId from DSY_DEALER where DEALER_NUMBER=40789;
    
  insert into DSC_DEALER_AGREEMENT
    (DEALER_AGREEMENT_ID, AGREEMENT_ID, DEALER_ID, ACCEPTED_BY_DEALER_ID, AGREEMENT_DATE)
  values(8, 13, locDealerId, locDealerId, to_date('2015-03-13 08:56:00', 'yyyy-mm-dd hh24:mi:ss'));
  
  commit;
end;



