/*
  This script changing salesm type

  (c) 2012 Baader Computer, Jiri Pergl
*/


SET SERVEROUTPUT ON size 1000000;

declare

type ID_ARRAY_TYPE is table of int; 
type USER_DATA_ARRAY is table of varchar2(50);
type USER_LIST is table of USER_DATA_ARRAY;
locUserList USER_LIST;
locSalesmanCompetitionList ID_ARRAY_TYPE;
locSalesmanId int;
locSalesmanType char;
locStatusChangeDate date;
locPortalUserId int;
subtype salesmanRecordType is DSY_SALESMAN%rowtype;
locSalesman salesmanRecordType;

cursor saleCompetitionList is select * from DSC_SALES_COMPETITION;

/*
 Gets original salesman type
*/
function getOriginalSalesmanRecord(aSalesmanID IN int) return salesmanRecordType 
  is 
  locSalesman salesmanRecordType;

    begin
      select * into locSalesman from DSY_SALESMAN where SALESMAN_ID = aSalesmanID;
      return locSalesman;
    end;

/*
  Indicates whether exists salesman participation
*/
function existSalesmanParticipation(aSalesmanId IN int, aSaleCompetitionId IN int) return int 
  is 
  locCount int;

    begin
      select count(*) into locCount from DSC_SALESMAN_PARTICIPATION where SALESMAN_ID = aSalesmanId and COMPETITION_ID = aSaleCompetitionId;
      return locCount;
    end;

/*
 Generates unique id from dual
*/
function genNextSalesmanParticipationId return int 
    is
      locNewSalesmanParticipationId int;
    begin
      select S_DSC_SALESMAN_PARTICIPATION.nextval
      into locNewSalesmanParticipationId
      from dual;
      
      return locNewSalesmanParticipationId;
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
Indicates whether competitionId is in the collection or no
*/
function resolveRequiredCompetition(aCompetitionId IN int, aCompetitions IN ID_ARRAY_TYPE) return int
 is
 locRequiredCompetition int;
 locRequiredCompetitionId int;
 
 begin
  locRequiredCompetition := 0;
   for i in aCompetitions.first..aCompetitions.last loop
     locRequiredCompetitionId := aCompetitions(i);
     
     if(locRequiredCompetitionId = aCompetitionId) then
      locRequiredCompetition := 1;
      exit;
     end if;
   end loop;
   return locRequiredCompetition;
 end;
 
/*
* Creates salesman participation  in the competition
*/
procedure createParticipation(aSalesmanId IN int, aCompetitionId IN int, aSalesmanType IN char)
  is 
  locSalemanParticipationId int;
  
begin
    locSalemanParticipationId := genNextSalesmanParticipationId();
    insert into DSC_SALESMAN_PARTICIPATION (SALESMAN_PARTICIPATION_ID, SALESMAN_ID, COMPETITION_ID, SALESMAN_TYPE, CANCELED, ACTIVE) values (locSalemanParticipationId, aSalesmanId, aCompetitionId, aSalesmanType, 0, 1);  
    
end;

/*
  Changes salesman type
*/
procedure changeSalesmanType(aSalesman IN salesmanRecordType, aCompetitions IN ID_ARRAY_TYPE, aSalesmanType IN char, aStatusChangeDate date)
  is
  locOriginalSalesmanType char;
  locExistSalesmanParticipation int;
  locOriginalSaleCompetitionId int;
  locSaleCompetitionId int;
  locContainRequiredCompetition int;
  locSalesmanStatusHistoryId int;
  locSalesmanId int;
  
begin
   locOriginalSalesmanType := aSalesman.SALESMAN_TYPE;
   locSalesmanId := aSalesman.SALESMAN_ID;
 /* resolve original competition */
  if(locOriginalSalesmanType != aSalesmanType) then
     
    for locCompetitionRec in saleCompetitionList loop
    
       locOriginalSaleCompetitionId := locCompetitionRec.COMPETITION_ID;
       locContainRequiredCompetition := resolveRequiredCompetition(locOriginalSaleCompetitionId, aCompetitions);
         if(locContainRequiredCompetition = 1) then
          continue;
         end if;
        locExistSalesmanParticipation := existSalesmanParticipation(locSalesmanId, locOriginalSaleCompetitionId);
        
         if(locExistSalesmanParticipation != 1) then
           dbms_output.put_line('Create participation for original competition - id =' || locOriginalSaleCompetitionId || ', salesman type =' || locOriginalSalesmanType);
           createParticipation(locSalesmanId, locOriginalSaleCompetitionId, locOriginalSalesmanType);
         end if;
    end loop;
          
     
    for i in aCompetitions.first..aCompetitions.last loop
      locSaleCompetitionId := aCompetitions(i);
      locExistSalesmanParticipation := existSalesmanParticipation(locSalesmanId, locSaleCompetitionId); 
      
       if(locExistSalesmanParticipation != 1) then
         dbms_output.put_line('Creates participation for required competition - id =' || locSaleCompetitionId || ', salesman type =' || aSalesmanType);
          createParticipation(locSalesmanId, locSaleCompetitionId, aSalesmanType);
       else
        dbms_output.put_line('Updates participation for required competition - id =' || locSaleCompetitionId || ', salesman type =' || aSalesmanType);
        update DSC_SALESMAN_PARTICIPATION set SALESMAN_TYPE = aSalesmanType where SALESMAN_ID = locSalesmanId and COMPETITION_ID = locSaleCompetitionId;
       end if;
    end loop;
    dbms_output.put_line('Updates salesman type on = ' || aSalesmanType);
    update DSY_SALESMAN set SALESMAN_TYPE = aSalesmanType where SALESMAN_ID = locSalesmanId;
    locSalesmanStatusHistoryId := genNextSalesmanStatusHistoryId();
    
    insert into DSY_SALESMAN_STATUS_HISTORY (SALESMAN_STATUS_HISTORY_ID, SALESMAN_ID, SALESMAN_STATUS, SALESMAN_TYPE, STATUS_CHANGE_DATE) values (locSalesmanStatusHistoryId, locSalesmanId, locSalesman.SALESMAN_STATUS, aSalesmanType, aStatusChangeDate);
   end if;
end;


begin
 
 locStatusChangeDate := to_date('2018-03-19 21:37:00', 'yyyy-mm-dd hh24:mi:ss');
 locSalesmanCompetitionList := ID_ARRAY_TYPE ('51', '52');
 locUserList := USER_LIST (
            USER_DATA_ARRAY('113724','W')           
            );
 
  for i in locUserList.first..locUserList.last loop
      locPortalUserId := locUserList(i)(1);
      locSalesmanType := locUserList(i)(2);
      select USER_ID into locSalesmanId from DSY_USER where PORTAL_USER_ID = locPortalUserId;
      locSalesman := getOriginalSalesmanRecord(locSalesmanId);
      changeSalesmanType(locSalesman, locSalesmanCompetitionList, locSalesmanType, locStatusChangeDate);
 end loop;
 
 commit;
end;












