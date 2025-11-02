/*
  This script changing salesman participation

  (c) 2012 Baader Computer, Jiri Pergl
*/


SET SERVEROUTPUT ON size 1000000;

declare
  type ID_ARRAY_TYPE is table of int; 
  subtype salesmanRecordType is DSY_SALESMAN%rowtype;
  
  locPortalUserList ID_ARRAY_TYPE;
  locSalesmanCompetitionList ID_ARRAY_TYPE;
  locPortalUserId int;
  locSalesmanId int;


/*
 Gets original salesman type
*/
function resolveSalesmanRecord(aSalesmanID IN int) return salesmanRecordType is 
  locSalesman salesmanRecordType;
begin
  select * into locSalesman from DSY_SALESMAN where SALESMAN_ID = aSalesmanID;
  return locSalesman;
end;

/*
  Indicates whether exists salesman participation
*/
function existSalesmanParticipation(aSalesmanId IN int, aSaleCompetitionId IN int) return int is 
  locCount int;
begin
  select count(*) into locCount from DSC_SALESMAN_PARTICIPATION where SALESMAN_ID = aSalesmanId and COMPETITION_ID = aSaleCompetitionId;
  return locCount;
end;

/*
 Generates unique id from dual
*/
function genNextSalesmanParticipationId return int is
  locNewSalesmanParticipationId int;
begin
  select S_DSC_SALESMAN_PARTICIPATION.nextval
  into locNewSalesmanParticipationId
  from dual;
      
  return locNewSalesmanParticipationId;
end;
 
/*
* Creates salesman participation  in the competition
*/
procedure createSalesmanParticipation(aSalesmanId IN int, aCompetitionId IN int, aCanceled IN int) is 
  locSalemanParticipationId int;
  locSalesman salesmanRecordType;
  
begin
  locSalemanParticipationId := genNextSalesmanParticipationId();
  locSalesman := resolveSalesmanRecord(aSalesmanId);
  
  insert into DSC_SALESMAN_PARTICIPATION (SALESMAN_PARTICIPATION_ID, SALESMAN_ID, COMPETITION_ID, SALESMAN_TYPE, CANCELED) 
  values (locSalemanParticipationId, aSalesmanId, aCompetitionId, locSalesman.SALESMAN_TYPE, aCanceled);  
    
end;

/*
  Changes salesman type
*/
procedure changeSalesmanParticipation(aSalesmanId IN int, aCompetitionList IN ID_ARRAY_TYPE, aCanceled int) is

  locCompetitionId int;
  locExistSalesmanParticipation int;
  
begin
  for i in aCompetitionList.first..aCompetitionList.last loop
    locCompetitionId := aCompetitionList(i);
  
    locExistSalesmanParticipation := existSalesmanParticipation(aSalesmanId, locCompetitionId);
    if (locExistSalesmanParticipation != 1) then
      createSalesmanParticipation(aSalesmanId, locCompetitionId, aCanceled);
      dbms_output.put_line('New salesman participation for salesman (' || locSalesmanId || ') and competition (' || locCompetitionId || ') has been created');   
    else
      update DSC_SALESMAN_PARTICIPATION 
      set CANCELED = aCanceled 
      where SALESMAN_ID = aSalesmanId and COMPETITION_ID = locCompetitionId;
      dbms_output.put_line('The salesman participation for salesman (' || locSalesmanId || ') and competition (' || locCompetitionId || ') has been updated');   
    end if;
  end loop;
end;


begin
 locSalesmanCompetitionList := ID_ARRAY_TYPE (7, 8);
 
 locPortalUserList := ID_ARRAY_TYPE (34519,
      64706,
      57671,
      12925,
      35481,
      11521,
      59088,
      26008,
      2848,
      83147,
      1795,
      9310,
      64963,
      43990,
      67267,
      9364,
      13288,
      3966,
      12571,
      15731,
      16253,
      13043,
      10400,
      52711,
      6932,
      11026,
      1293,
      3955,
      3108,
      12399,
      7644,
      44685,
      25447,
      12325,
      10309,
      67921,
      71511,
      17123,
      12925,
      13346,
      74035,
      61761,
      3983);
 
  for i in locPortalUserList.first..locPortalUserList.last loop
      locPortalUserId := locPortalUserList(i);
      
      select s.SALESMAN_ID into locSalesmanId 
      from DSY_USER u
           join DSY_SALESMAN s on (s.SALESMAN_ID = u.USER_ID)
      where u.PORTAL_USER_ID = locPortalUserId;
      
      changeSalesmanParticipation(locSalesmanId, locSalesmanCompetitionList, 1);
 end loop;
end;
/

commit;
/






