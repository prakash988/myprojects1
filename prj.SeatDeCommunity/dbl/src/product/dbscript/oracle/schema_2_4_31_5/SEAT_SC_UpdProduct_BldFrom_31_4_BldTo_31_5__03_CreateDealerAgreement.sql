/*
  This script creates new dealer agreements
  (c) 2015 Baader Computer, Roman Kunovsky
*/

SET SERVEROUTPUT ON size 1000000;


declare

  agreementId int;
  
  cursor dealerAgreementsList is select dealer_id, accepted_by_dealer_id, create_user_id
  from dsc_dealer_agreement
  where agreement_id = 13;
 
  
  procedure createDealerAgreement(aAgreementId int, aDealerId int, aAcceptedByDealerId int, aCreateUserId int)
    is
    locDealerAgreementId int;
  begin
  
     select S_DSC_DEALER_AGREEMENT.nextval into locDealerAgreementId from dual;
   
     insert into DSC_DEALER_AGREEMENT
    (dealer_agreement_id, agreement_id, dealer_id, accepted_by_dealer_id, agreement_date, create_user_id, change_user_id)
    values(locDealerAgreementId, 16, aDealerId, aAcceptedByDealerId, to_date('2016-05-03 13:47:00', 'yyyy-mm-dd hh24:mi:ss'), aCreateUserId, aCreateUserId);
  end;
 
begin

   agreementId := 16;  
      
   for dealerRec in dealerAgreementsList
    loop
      --  dbms_output.put_line('DealerId ' || dealerRec.dealer_id);
        createDealerAgreement(agreementId, dealerRec.dealer_id, dealerRec.accepted_by_dealer_id, dealerRec.create_user_id);
    end loop;

  commit;
end;


