/*
  This script creates new user for the dealer module

  (c) 2011 Baader Computer, Jiri Pergl
*/

SET SERVEROUTPUT ON size 1000000;

declare 
  fDealerId int;

  begin

    insert into DSY_USER 
    (USER_ID, PORTAL_USER_ID, LOGIN_NAME, FIRST_NAME, LAST_NAME, EMAIL)
    values ('218', '218', 'dealerWithoutRankingGroup', 'Otakar', 'Kurpièka', 'krupicka@test.test');
    
     select DEALER_ID into fDealerId from DSY_DEALER where DEALER_NUMBER=44563;
    
    insert into DSC_DEALER_AGREEMENT
    (DEALER_AGREEMENT_ID, AGREEMENT_ID, DEALER_ID, ACCEPTED_BY_DEALER_ID, AGREEMENT_DATE)
    values(2, 4, fDealerId, fDealerId, to_date('2011-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss'));
  
  commit;
  end;

