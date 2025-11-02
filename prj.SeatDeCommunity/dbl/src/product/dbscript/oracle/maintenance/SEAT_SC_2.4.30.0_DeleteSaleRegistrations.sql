/*
  Deletes sale registrations

  (c) 2015 Baader Computer, Roman Kunovsky
*/

SET SERVEROUTPUT ON size 1000000;

declare
  type SALE_REGISTRATIONS_DATA_ARRAY is table of varchar2(150);
  type SALE_REGISTRATIONS_LIST is table of SALE_REGISTRATIONS_DATA_ARRAY; 
  
  locSaleRegistrationsDataList SALE_REGISTRATIONS_LIST;
  
  locSaleRegistrationId int;
  locCommissionNumber varchar2(6 BYTE);
  locCommissionYear int;
  
  function findSaleRegistration(aCommissionNumber IN varchar2, aCommissionYear IN int) return int is
    locSaleRegistrationId int;
  begin
    select SALE_REGISTRATION_ID into locSaleRegistrationId from DSC_SALE_REGISTRATION
    where COMMISSION_NUMBER = aCommissionNumber and COMMISSION_YEAR = aCommissionYear;
    return locSaleRegistrationId;
  exception
    when NO_DATA_FOUND then return null;
  end;
   
begin
    locSaleRegistrationsDataList := SALE_REGISTRATIONS_LIST (
      SALE_REGISTRATIONS_DATA_ARRAY(null,	'605466',	2015)
    );
  
    
  for i in locSaleRegistrationsDataList.first..locSaleRegistrationsDataList.last loop
  
    locSaleRegistrationId := locSaleRegistrationsDataList(i)(1);
    locCommissionNumber := locSaleRegistrationsDataList(i)(2);
    locCommissionYear := locSaleRegistrationsDataList(i)(3);

    if (locSaleRegistrationId is null) then       
      locSaleRegistrationId := findSaleRegistration(locCommissionNumber, locCommissionYear);
      if (locSaleRegistrationId is null) then       
          dbms_output.put_line(locCommissionNumber || ';' || locCommissionYear || ';NOT EXIST');
      end if;
    end if;
    
    if (locSaleRegistrationId is not null) then

      delete DSC_DUEL_SALE_EVALUATION where SALE_EVALUATION_ID in (select SALE_EVALUATION_ID from DSC_SALE_EVALUATION where SALE_REGISTRATION_ID = locSaleRegistrationId);     
      delete DSC_LOTTERY_SALE_EVALUATION where SALE_EVALUATION_ID in (select SALE_EVALUATION_ID from DSC_SALE_EVALUATION where SALE_REGISTRATION_ID = locSaleRegistrationId);     
      delete DSC_TROPHY_SALE_EVALUATION where SALE_EVALUATION_ID in (select SALE_EVALUATION_ID from DSC_SALE_EVALUATION where SALE_REGISTRATION_ID = locSaleRegistrationId);     
      delete DSC_SALE_EVALUATION where SALE_REGISTRATION_ID = locSaleRegistrationId;     
      delete DSC_SALE_REGISTRATION where SALE_REGISTRATION_ID = locSaleRegistrationId;     
      
      dbms_output.put_line(locSaleRegistrationId || ';' || locCommissionNumber || ';' || locCommissionYear || ';DELETED');
      
    end if;
         
  end loop;
  
  commit;
end;



