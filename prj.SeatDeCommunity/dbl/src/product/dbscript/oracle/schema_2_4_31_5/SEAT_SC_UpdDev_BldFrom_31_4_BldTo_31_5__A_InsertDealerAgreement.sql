/*
  This script updates the test data
  (c) 2016 Baader Computer, Roman Kunovsky
*/

declare 
  locDealerId int;

begin
  select DEALER_ID into locDealerId from DSY_DEALER where DEALER_NUMBER=44563;
    
  insert into DSC_DEALER_AGREEMENT
    (DEALER_AGREEMENT_ID, AGREEMENT_ID, DEALER_ID, ACCEPTED_BY_DEALER_ID, AGREEMENT_DATE)
  values(9, 16, locDealerId, locDealerId, to_date('2016-04-26 23:06:00', 'yyyy-mm-dd hh24:mi:ss'));


  select DEALER_ID into locDealerId from DSY_DEALER where DEALER_NUMBER=40789;
    
  insert into DSC_DEALER_AGREEMENT
    (DEALER_AGREEMENT_ID, AGREEMENT_ID, DEALER_ID, ACCEPTED_BY_DEALER_ID, AGREEMENT_DATE)
  values(10, 16, locDealerId, locDealerId, to_date('2016-04-26 23:06:00', 'yyyy-mm-dd hh24:mi:ss'));
  
  commit;
end;



