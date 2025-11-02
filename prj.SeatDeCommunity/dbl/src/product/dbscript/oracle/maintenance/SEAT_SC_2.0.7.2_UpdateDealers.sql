/*
  Updating of salesman dealer groups

  (c) 2010 Baader Computer, Roman Kunovsky
*/

SET SERVEROUTPUT ON size 1000000;

declare
  locNewDealerPartnershipId int;

  cursor dealerCursor is
    select d.DEALER_ID, parentd.DEALER_ID as PARENT_DEALER_ID, extd.DEALER_ID as EXTERNAL_DEALER_ID, extd.DEALER_NAME as EXTERNAL_DEALER_NAME, extd.DEALER_SHORT_NAME as EXTERNAL_DEALER_SHORT_NAME
    from DSY_DEALER d
         left outer join V_ESR_GS_DEALER extd on (extd.DEALER_NUMBER = d.DEALER_NUMBER)
         left outer join V_ESR_GS_DEALER extparentd on (extd.PARENT_DEALER_ID = extparentd.DEALER_ID)
         left outer join DSY_DEALER parentd on (extparentd.DEALER_NUMBER = parentd.DEALER_NUMBER)
    where (extd.DEALER_ID is not null) and (((d.PARENT_DEALER_ID is null) and (parentd.DEALER_ID is not null)) or (d.PARENT_DEALER_ID <> parentd.DEALER_ID) or (extd.DEALER_ID is null) or (extd.DEALER_ID <> d.EXTERNAL_DEALER_ID) or (d.DEALER_NAME is null) or (d.DEALER_NAME <> extd.DEALER_NAME) or (d.DEALER_SHORT_NAME is null) or (d.DEALER_SHORT_NAME <> extd.DEALER_SHORT_NAME));     

  cursor newDealerPartnershipCursor is
    select distinct extd.DEALER_GROUP_ID as EXTERNAL_DEALER_PARTNERSHIP_ID
    from DSY_DEALER d
         join V_ESR_GS_DEALER extd on (extd.DEALER_ID = d.EXTERNAL_DEALER_ID)
         left outer join DSY_DEALER_PARTNERSHIP dp on (dp.EXTERNAL_DEALER_PARTNERSHIP_ID = extd.DEALER_GROUP_ID)
    where (extd.DEALER_GROUP_ID is not null) and (dp.DEALER_PARTNERSHIP_ID is null);     

  cursor newDealerPartnershipRelCursor is
    select d.DEALER_ID, d.DEALER_NAME, dp.DEALER_PARTNERSHIP_ID
    from DSY_DEALER d
         join V_ESR_GS_DEALER extd on (extd.DEALER_ID = d.EXTERNAL_DEALER_ID)
         join DSY_DEALER_PARTNERSHIP dp on (dp.EXTERNAL_DEALER_PARTNERSHIP_ID = extd.DEALER_GROUP_ID)
    where not exists (select 1 from DSY_DEALER_PARTNERSHIP_REL dpr where dpr.DEALER_ID = D.DEALER_ID and dpr.dealer_partnership_id = dp.DEALER_PARTNERSHIP_ID)   
    order by dp.DEALER_PARTNERSHIP_ID, d.DEALER_ID;

begin
  
  for locDealerRec in dealerCursor loop

    update DSY_DEALER
    set DEALER_NAME = locDealerRec.EXTERNAL_DEALER_NAME, DEALER_SHORT_NAME = locDealerRec.EXTERNAL_DEALER_SHORT_NAME, EXTERNAL_DEALER_ID = locDealerRec.EXTERNAL_DEALER_ID, PARENT_DEALER_ID = locDealerRec.PARENT_DEALER_ID
    where DEALER_ID = locDealerRec.DEALER_ID;
        
    dbms_output.put_line(locDealerRec.DEALER_ID || ' - ' ||locDealerRec.EXTERNAL_DEALER_NAME || ' : updated');
        
  end loop;
  
  for locNewDealerPartnership in newDealerPartnershipCursor loop

    select S_DSY_DEALER_PARTNERSHIP.nextval 
    into locNewDealerPartnershipId 
    from dual;
  
    insert into DSY_DEALER_PARTNERSHIP (
      DEALER_PARTNERSHIP_ID,
      EXTERNAL_DEALER_PARTNERSHIP_ID
    )
    values (
      locNewDealerPartnershipId,
      locNewDealerPartnership.EXTERNAL_DEALER_PARTNERSHIP_ID
    );
  
    dbms_output.put_line('External dealer group - ' ||locNewDealerPartnership.EXTERNAL_DEALER_PARTNERSHIP_ID || ' : inserted');
  
  end loop;
  
  for locNewDealerPartnershipRel in newDealerPartnershipRelCursor loop

    insert into DSY_DEALER_PARTNERSHIP_REL (
      DEALER_ID,
      DEALER_PARTNERSHIP_ID
    )
    values (
      locNewDealerPartnershipRel.DEALER_ID,
      locNewDealerPartnershipRel.DEALER_PARTNERSHIP_ID
    );
  
    dbms_output.put_line('Dealer partnership relation - ' || locNewDealerPartnershipRel.DEALER_PARTNERSHIP_ID || ' - ' || locNewDealerPartnershipRel.DEALER_NAME || ' : inserted');
  
  end loop;

  commit;
end;
/

select count(*) from DSY_DEALER where EXTERNAL_DEALER_ID is null;
/



