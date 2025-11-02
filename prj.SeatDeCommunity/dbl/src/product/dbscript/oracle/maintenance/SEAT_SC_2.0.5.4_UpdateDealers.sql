/*
  Updating of salesman dealer groups

  (c) 2010 Baader Computer, Roman Kunovsky
*/

SET SERVEROUTPUT ON size 1000000;

declare

  cursor dealerCursor is
    select d.DEALER_ID, extd.DEALER_ID as EXTERNAL_DEALER_ID, extd.DEALER_NAME as EXTERNAL_DEALER_NAME, extd.DEALER_SHORT_NAME as EXTERNAL_DEALER_SHORT_NAME
    from DSY_DEALER d
         left outer join V_ESR_GS_DEALER extd on (extd.DEALER_NUMBER = d.DEALER_NUMBER)
    where (extd.DEALER_ID is not null) and ((extd.DEALER_ID is null) or (extd.DEALER_ID <> d.EXTERNAL_DEALER_ID) or (d.DEALER_NAME is null) or (d.DEALER_NAME <> extd.DEALER_NAME) or (d.DEALER_SHORT_NAME is null) or (d.DEALER_SHORT_NAME <> extd.DEALER_SHORT_NAME));     
         
begin
  
  for locDealerRec in dealerCursor loop

    update DSY_DEALER
    set DEALER_NAME = locDealerRec.EXTERNAL_DEALER_NAME, DEALER_SHORT_NAME = locDealerRec.EXTERNAL_DEALER_SHORT_NAME, EXTERNAL_DEALER_ID = locDealerRec.EXTERNAL_DEALER_ID
    where DEALER_ID = locDealerRec.DEALER_ID;
        
   dbms_output.put_line(locDealerRec.DEALER_ID || ' - ' ||locDealerRec.EXTERNAL_DEALER_NAME || ' : updated');
        
  end loop;

  commit;
end;
/

select count(*) from DSY_DEALER where EXTERNAL_DEALER_ID is null;
/


