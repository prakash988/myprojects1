/*
  This script creates the dealer kpi evaluations
  (c) 2013 Baader Computer, Jiri Pergl
*/

SET SERVEROUTPUT ON size 1000000;

declare

  type AVAILABLE_VALUES is table of decimal(10, 2);
  type AVAILABLE_KPI_TYPES is table of varchar2(10 BYTE);
  
  locAvailableRespondentCounts AVAILABLE_VALUES;
  locAvailableReferenceValues AVAILABLE_VALUES;
  locAvailableKPITypes AVAILABLE_KPI_TYPES;
  
  locDealerNumber int;
  locRespondentCountIndex int;
  locReferenceValuesIndex int;
  locReferenceValue decimal(10, 2);
  locRespondentCount int;
  locKPIType varchar(10 BYTE);
  locStartYear int;
  locStartMonth int;
  locEndYear int;
  locEndMonth int;

  cursor dealerNumberListCursor is select DEALER_NUMBER from DSY_DEALER order by DEALER_NUMBER asc;

    /**
     * Gets unique identifier for the table.
     */
    function getUniqueDealerKPIId return int is
      locNewDealerKPIId int;
    begin
      select S_TSC_DEALER_KPI.nextval into locNewDealerKPIId from dual;
      return locNewDealerKPIId;
    end;
    
    /**
     * Resolves the next index in the array.
     * @return the next index of the array or the first index of the array if array has not next value.
     */
    function getNextIndexOfArray(aArray IN AVAILABLE_VALUES, aLastIndex IN int) return int is
    locIndex int;
    locLastIndex int;
   
    begin
    
      locLastIndex := aArray.count;
      
      if(aLastIndex = locLastIndex) then
        locIndex := 1;
      else  
        locIndex := aLastIndex + 1; 
      end if;
       
      return locIndex;
    end;
    
    /**
     * Inserts dealer KPIs
     */
    procedure insertDealerKPI(aDealerNumber IN int, aKPIType IN varchar2, aReferenceValue IN decimal, aRespondentCount IN int, aStartYear IN int, aStartMonth IN int, aEndYear IN int, aEndMonth IN int) is
    
    locDealerKPIId int;
    
    begin
      locDealerKPIId := getUniqueDealerKPIId();
      --dbms_output.put_line('Insert values corespondent - ' || aRespondentCount || ' reference ' || aReferenceValue || ' kpi type ' || aKPIType || ' for the dealer - ' || aDealerNumber);
      insert into TSC_DEALER_KPI (DEALER_KPI_ID, DEALER_NUMBER, DEALER_KPI_TYPE, START_YEAR, START_MONTH, END_YEAR, END_MONTH, RESPONDENT_COUNT, REFERENCE_VALUE) values (locDealerKPIId, aDealerNumber, aKPIType, aStartYear, aStartMonth, aEndYear, aEndMonth, aRespondentCount, aReferenceValue);
    end;
    
  begin
    
    locStartMonth := 2;
    locStartYear := 2013;
    locEndMonth := 4;
    locEndYear := 2013;
    locAvailableRespondentCounts := AVAILABLE_VALUES(11, 2, 13, 4, 25, 7, 19, 5, 7, 12, 1, 22, 4, 25, 18, 14, 8, 4, 16, 4, 15, 30, 21, 6, 19, 23, 7, 11, 5, 29, 17, 30, 29, 11);
    locAvailableReferenceValues := AVAILABLE_VALUES(20, 50.5, 18, 88.8, 10, 44, 60, 78.456, 36.5, 12, 10, 76.124, 32.333, 89.999, 5, 48, 17, 78.23, 28.45, 16.6, 66, 63.45, 99.999, 49, 8.55, 1, 73, 48.632, 68.4, 13.36, 69.7, 55.123, 96.78, 34.12, 47, 63, 12, 86, 74, 74.231, 12.36, 45.68, 3, 8.88, 88.88, 76.31, 22, 25, 24, 15.56);
    locAvailableKPITypes := AVAILABLE_KPI_TYPES('CSS', 'TD', 'CSI');
   
    /* unstandard value of the array, but result is index "1" */
    locRespondentCountIndex := 0; 
    locReferenceValuesIndex := 0;
    
    for locDealerRec in dealerNumberListCursor loop
      locDealerNumber := locDealerRec.DEALER_NUMBER;
      
      for i in locAvailableKPITypes.first..locAvailableKPITypes.last loop
        
        locRespondentCountIndex := getNextIndexOfArray(locAvailableRespondentCounts, locRespondentCountIndex);
        locReferenceValuesIndex := getNextIndexOfArray(locAvailableReferenceValues, locReferenceValuesIndex);
              
        locRespondentCount := locAvailableRespondentCounts(locRespondentCountIndex);
        locReferenceValue := locAvailableReferenceValues(locReferenceValuesIndex);
        
        locKPIType := locAvailableKPITypes(i);
        
        insertDealerKPI(locDealerNumber, locKPIType, locReferenceValue, locRespondentCount, locStartYear, locStartMonth, locEndYear, locEndMonth);
             
      -- dbms_output.put_line('Array corespondent value - ' || locRespondentCount || ' ref. value ' || locReferenceValue || ' kpi type ' || locKPIType);
      end loop;
    end loop;
    
  
  
  commit;
--rollback;
  end;

