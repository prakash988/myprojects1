/*
  This script creates new dealer agreements
  (c) 2015 Baader Computer, Jiri Pergl
*/

SET SERVEROUTPUT ON size 1000000;


declare

  agreementId int;
  
  cursor dealerAgreementsList is select dealer_id, accepted_by_dealer_id
  from dsc_dealer_agreement
  where agreement_id = 11;
 
  
  procedure createDealerAgreement(aAgreementId int, aDealerId int, aAcceptedByDealerId int)
    is
    locDealerAgreementId int;
  begin
  
     select S_DSC_DEALER_AGREEMENT.nextval into locDealerAgreementId from dual;
   
     insert into DSC_DEALER_AGREEMENT
    (dealer_agreement_id, agreement_id, dealer_id, accepted_by_dealer_id, agreement_date)
    values(locDealerAgreementId, 13, aDealerId, aAcceptedByDealerId, to_date('2015-04-20 12:00:00', 'yyyy-mm-dd hh24:mi:ss'));
  end;
 
begin

   agreementId := 13;  
      
   for dealerRec in dealerAgreementsList
    loop
      --  dbms_output.put_line('DealerId ' || dealerRec.dealer_id);
        createDealerAgreement(agreementId, dealerRec.dealer_id, dealerRec.accepted_by_dealer_id);
    end loop;
    
  commit;
end;


