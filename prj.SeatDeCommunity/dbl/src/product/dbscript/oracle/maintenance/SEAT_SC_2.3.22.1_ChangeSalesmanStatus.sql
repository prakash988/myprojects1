/*
  This script changing salesm type

  (c) 2012 Baader Computer, Jiri Pergl
*/


SET SERVEROUTPUT ON size 1000000;

declare

type ID_ARRAY_TYPE is table of int; 

locSalesmanId int;
locSalesmanType char;
locSalesmanStatus char;
locOriginalSalesmanStatus char;
locStatusChangeDate date;
subtype salesmanRecordType is DSY_SALESMAN%rowtype;
locSalesman salesmanRecordType;


/*
* Gets original salesman status
*/

function getOriginalSalesmanRecord (aSalesmanID IN int) return  salesmanRecordType
  is 
  locSalesman salesmanRecordType;

    begin
     select * into locSalesman from DSY_SALESMAN where SALESMAN_ID = aSalesmanID;
     return locSalesman;
    end;


/*
* Generates unique id from dual
*/

function genNextSalesmanStatusHistoryId return int 
    is
      locGenSalesmanStatusHistoryId int;
    begin
      select S_DSY_SALESMAN_STATUS_HISTORY.nextval
      into locGenSalesmanStatusHistoryId
      from dual;
      
      return locGenSalesmanStatusHistoryId;
    end;

/*
* Creates salesman participation  in the competition
*/


procedure createStatusHistory(aSalesmanId IN int, aSalesmanStatus IN char, aSalesmanType IN char, aStatusChangeDate IN date)
  is 
  locSalemanStatusHistoryId int;
  
begin
    locSalemanStatusHistoryId := genNextSalesmanStatusHistoryId();
    insert into DSY_SALESMAN_STATUS_HISTORY (SALESMAN_STATUS_HISTORY_ID, SALESMAN_ID, SALESMAN_STATUS, SALESMAN_TYPE, STATUS_CHANGE_DATE) values (locSalemanStatusHistoryId, aSalesmanId, aSalesmanStatus, aSalesmanType, aStatusChangeDate);
end;

procedure changeSalesmanStatus(aSalesman in salesmanRecordType, aSalesmanStatus in char, aStatusChangeDate in date) 
  is
  locSalesmanId int;
  locSalesmanType char;
  locSalesmanStatus char;
  locOriginalSalesmanStatus char;
begin
   locOriginalSalesmanStatus := aSalesman.SALESMAN_STATUS;
   locSalesmanType := aSalesman.SALESMAN_TYPE;
   locSalesmanId := aSalesman.SALESMAN_ID;
   
   if(locOriginalSalesmanStatus != aSalesmanStatus) then
   /* Changes salesman status */
   update DSY_SALESMAN set SALESMAN_STATUS = aSalesmanStatus where SALESMAN_ID = locSalesmanId;
   createStatusHistory(locSalesmanId, aSalesmanStatus, locSalesmanType, aStatusChangeDate);
   dbms_output.put_line('Creates salesman status history record for salesman - id =' || locSalesmanId || ', original salesman status =' || locOriginalSalesmanStatus || ', new salesman status =' || aSalesmanStatus);   
  end if;
end;
  

begin
 locSalesmanId := 1000040;
 locSalesmanStatus := 'G';
 locStatusChangeDate := to_date('2011-04-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss');
 
 locSalesman := getOriginalSalesmanRecord(locSalesmanId);
 
 changeSalesmanStatus(locSalesman, locSalesmanStatus, locStatusChangeDate);
 commit;
end;






