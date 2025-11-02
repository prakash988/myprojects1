/*
  This script generates new database objects

  (c) 2012 Baader Computer, Jiri Pergl
*/

SET SERVEROUTPUT ON size 1000000;

declare

cursor fSalesmanList is select * from DSY_SALESMAN;

locStatusChangeDate TIMESTAMP;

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

begin

  for locSalesmanRec in fSalesmanList loop
       createStatusHistory(locSalesmanRec.SALESMAN_ID, locSalesmanRec.SALESMAN_STATUS, locSalesmanRec.SALESMAN_TYPE, locSalesmanRec.CREATE_DATE);
  end loop;
commit;
end;