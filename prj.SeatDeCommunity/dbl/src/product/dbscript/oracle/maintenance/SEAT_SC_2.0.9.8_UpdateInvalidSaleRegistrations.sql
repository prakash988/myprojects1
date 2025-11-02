/*
  Updates invalid sale registrations

  (c) 2010 Baader Computer, Roman Kunovsky
*/

SET SERVEROUTPUT ON size 1000000;

declare
  locDealerResult int;
  locFixedCommissionYear int;

  cursor invalidSaleRegistrationCursor is
    select sr.SALE_REGISTRATION_ID, 
           sr.COMMISSION_NUMBER, 
           sr.COMMISSION_YEAR, 
           (case 
                   when prevd2.DEALER_ID is null then 0
                   when prevd2.DEALER_ID = d.DEALER_ID then 1
                   when prevd2.DEALER_ID = d.PARENT_DEALER_ID then 1
                   when d.DEALER_ID in (select rel.DEALER_ID from DSY_DEALER_PARTNERSHIP_REL rel where rel.DEALER_ID = prevd2.DEALER_ID) then 1
                   else 0
                end) as PREV_2_DEALER_VALID,           
           (case 
                   when prevd1.DEALER_ID is null then 0
                   when prevd1.DEALER_ID = d.DEALER_ID then 1
                   when prevd1.DEALER_ID = d.PARENT_DEALER_ID then 1
                   when d.DEALER_ID in (select rel.DEALER_ID from DSY_DEALER_PARTNERSHIP_REL rel where rel.DEALER_ID = prevd1.DEALER_ID) then 1
                   else 0
                end) as PREV_1_DEALER_VALID,           
           (case 
                   when nextd2.DEALER_ID is null then 0
                   when nextd2.DEALER_ID = d.DEALER_ID then 1
                   when nextd2.DEALER_ID = d.PARENT_DEALER_ID then 1
                   when d.DEALER_ID in (select rel.DEALER_ID from DSY_DEALER_PARTNERSHIP_REL rel where rel.DEALER_ID = nextd2.DEALER_ID) then 1
                   else 0
                end) as NEXT_2_DEALER_VALID,           
           (case 
                   when nextd1.DEALER_ID is null then 0
                   when nextd1.DEALER_ID = d.DEALER_ID then 1
                   when nextd1.DEALER_ID = d.PARENT_DEALER_ID then 1
                   when d.DEALER_ID in (select rel.DEALER_ID from DSY_DEALER_PARTNERSHIP_REL rel where rel.DEALER_ID = nextd1.DEALER_ID) then 1
                   else 0
                end) as NEXT_1_DEALER_VALID,           
                     
           prevcar1.COMMISSION_YEAR as PREV_1_COMMISSION_YEAR, 
           nextcar1.COMMISSION_YEAR as NEXT_1_COMMISSION_YEAR
    from DSC_SALE_REGISTRATION sr
         join DSY_SALESMAN s on (s.SALESMAN_ID = sr.SALESMAN_ID)
         join DSY_DEALER d on (s.DEALER_ID = d.DEALER_ID)
         left outer join V_ESR_GS_CAR car on (car.COMMISSION_NUMBER = sr.COMMISSION_NUMBER and car.COMMISSION_YEAR = sr.COMMISSION_YEAR)
         left outer join V_ESR_GS_CAR prevcar2 on (prevcar2.COMMISSION_NUMBER = sr.COMMISSION_NUMBER and prevcar2.COMMISSION_YEAR = sr.COMMISSION_YEAR - 2)
         left outer join DSY_DEALER prevd2 on (prevd2.DEALER_NUMBER = prevcar2.DEALER_NUMBER)
         left outer join V_ESR_GS_CAR prevcar1 on (prevcar1.COMMISSION_NUMBER = sr.COMMISSION_NUMBER and prevcar1.COMMISSION_YEAR = sr.COMMISSION_YEAR - 1)
         left outer join DSY_DEALER prevd1 on (prevd1.DEALER_NUMBER = prevcar1.DEALER_NUMBER)
         left outer join V_ESR_GS_CAR nextcar1 on (nextcar1.COMMISSION_NUMBER = sr.COMMISSION_NUMBER and nextcar1.COMMISSION_YEAR = sr.COMMISSION_YEAR + 1)
         left outer join DSY_DEALER nextd1 on (nextd1.DEALER_NUMBER = nextcar1.DEALER_NUMBER)
         left outer join V_ESR_GS_CAR nextcar2 on (nextcar2.COMMISSION_NUMBER = sr.COMMISSION_NUMBER and nextcar2.COMMISSION_YEAR = sr.COMMISSION_YEAR + 2)
         left outer join DSY_DEALER nextd2 on (nextd2.DEALER_NUMBER = nextcar2.DEALER_NUMBER)
  where (car.CAR_ID is null) and (not exists (select 1 from DSC_SALE_EVALUATION se where se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID));    

  function saleRegistrationExists(aCommissionNumber IN varchar2, aCommissionYear IN int) return int is
    locCount int;
  begin
    select count(*) 
    into locCount
    from DSC_SALE_REGISTRATION
    where COMMISSION_NUMBER = aCommissionNumber and COMMISSION_YEAR = aCommissionYear;
    
    return locCount;
  end;

begin
  
  for locSaleRegistrationRec in invalidSaleRegistrationCursor loop
    locDealerResult := locSaleRegistrationRec.PREV_2_DEALER_VALID + locSaleRegistrationRec.PREV_1_DEALER_VALID + locSaleRegistrationRec.NEXT_1_DEALER_VALID + locSaleRegistrationRec.NEXT_2_DEALER_VALID;
    if (locDealerResult = 1) then
      locFixedCommissionYear := null;
      if (locSaleRegistrationRec.PREV_1_DEALER_VALID = 1) then
        locFixedCommissionYear := locSaleRegistrationRec.PREV_1_COMMISSION_YEAR;
      elsif (locSaleRegistrationRec.NEXT_1_DEALER_VALID = 1) then
        locFixedCommissionYear := locSaleRegistrationRec.NEXT_1_COMMISSION_YEAR;
      end if;  
     
      if (locFixedCommissionYear is not null) then
        if (saleRegistrationExists(locSaleRegistrationRec.COMMISSION_NUMBER, locFixedCommissionYear) = 0) then
          dbms_output.put_line(locSaleRegistrationRec.SALE_REGISTRATION_ID || ';' || locSaleRegistrationRec.COMMISSION_NUMBER || ';' || locSaleRegistrationRec.COMMISSION_YEAR || ';' || locFixedCommissionYear);
          
          update DSC_SALE_REGISTRATION
          set COMMISSION_YEAR = locFixedCommissionYear
          where SALE_REGISTRATION_ID = locSaleRegistrationRec.SALE_REGISTRATION_ID;
        else
          dbms_output.put_line(locSaleRegistrationRec.SALE_REGISTRATION_ID || ';' || locSaleRegistrationRec.COMMISSION_NUMBER || ';' || locSaleRegistrationRec.COMMISSION_YEAR || ';' || locFixedCommissionYear || ';already exists');
        end if;
      else
        dbms_output.put_line(locSaleRegistrationRec.SALE_REGISTRATION_ID || ';' || locSaleRegistrationRec.COMMISSION_NUMBER || ';' || locSaleRegistrationRec.COMMISSION_YEAR || ';' || 'N/A' || ';not found neither in previous or next year');
      end if;
    elsif (locDealerResult > 1) then
      dbms_output.put_line(locSaleRegistrationRec.SALE_REGISTRATION_ID || ';' || locSaleRegistrationRec.COMMISSION_NUMBER || ';' || locSaleRegistrationRec.COMMISSION_YEAR || ';' || 'N/A' || ';too many available commission years');
    end if;
  end loop;

--  rollback;
  commit;
end;
/




