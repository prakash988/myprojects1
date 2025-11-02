/*
  This script creates new duel match
  (c) 2014 Baader Computer, Jiri Pergl
*/

SET SERVEROUTPUT ON size 1000000;


declare

  type USER_PORTAL_ID_ARRAY is table of varchar2(50);
  type USER_PORTAL_ID_LIST_TYPE is table of USER_PORTAL_ID_ARRAY;
  
  e_TooManyRaces exception;
  e_ValidationEx exception;
  
  userPortalIdList USER_PORTAL_ID_LIST_TYPE;
  
  duelId int;
  duelMatchGroupNumber int;
  duelRaceId1 int;
  duelRaceId2 int;
  
  salesmanId1 int;
  salesmanId2 int;
  
  duelMatchId int;
  
  
  
  counter int;
  expectedRaceCount int;
  
  function createDuelMatch(aDuelId int) return int
    is
    locDuelMatchId int;
  begin
  
   select S_DSC_DUEL_MATCH.nextval into locDuelMatchId from dual;
   
     insert into dsc_duel_match (duel_match_id, duel_id)
     values (locDuelMatchId, aDuelId);

    return locDuelMatchId;
  end;
  
  function getSalesmanId(aUserPortalId int) return int
    is
    locSalesmanId int;
  begin
  
    select s.salesman_id into locSalesmanId 
      from dsy_salesman s
      where s.salesman_id = (
        select u.user_id 
        from dsy_user u 
        where u.portal_user_id = aUserPortalId);
  
  return locSalesmanId;
    
  end;
  
  procedure checkSalesmenMatchConnection(aSalesmanId1 int, aSalesmanId2 int, aDuelId int) 
  is
    locExpectedCount int;
    
  begin
  
    if(aSalesmanId2 is null) then
      return;
    end if;
    
    --check salesman group
    locExpectedCount := null;
    
    select count(*) into locExpectedCount from dsy_salesman s

       inner join dsc_salesman_group sg
       on sg.salesman_id = s.salesman_id
       
       inner join dsc_salesman_group_def sgd
       on sgd.salesman_group_def_id = sg.salesman_group_def_id

    where (s.salesman_id =aSalesmanId1 or s.salesman_id = aSalesmanId2) and sgd.sale_evaluation_group_id in(22001, 22002);
  
    if(locExpectedCount != 2) then
      dbms_output.put_line('Salesmen(' ||aSalesmanId1 || ', ' || aSalesmanId2 || ') do not have the same salesman groups.');
      rollback;
      raise e_ValidationEx;
    end if;
        
    locExpectedCount := null;
    
    --check previous games
        select count(*) into locExpectedCount from dsy_salesman s

         inner join dsc_duel du
         on du.duel_id = aDuelId
        
         inner join dsc_duel_match_participant dmp
         on dmp.salesman_id = s.salesman_id
         
         inner join (
               select du2.duel_id, dm2.duel_match_id from dsy_salesman s2
              
                 inner join dsc_duel du2
                 on du2.duel_id = aDuelId
                
                 inner join dsc_duel_match_participant dmp2
                 on dmp2.salesman_id = s2.salesman_id
                 
                 inner join dsc_duel_match dm2
                 on dmp2.duel_match_id = dm2.duel_match_id and dm2.duel_id = du2.duel_id
                 
                 inner join dsc_duel_match_race dmr2
                 on dm2.duel_match_id = dmr2.duel_match_id
                 
                 inner join dsc_duel_race dr2
                 on dr2.duel_race_id = dmr2.duel_race_id
               where s2.salesman_id = aSalesmanId2) dm
         on dmp.duel_match_id = dm.duel_match_id and dm.duel_id = du.duel_id
         
         inner join dsc_duel_match_race dmr1
         on dm.duel_match_id = dmr1.duel_match_id
          
         inner join dsc_duel_race dr1
         on dr1.duel_race_id = dmr1.duel_race_id
         
         inner join dsc_duel_round dro2
         on dr1.duel_round_id = dro2.duel_round_id
      
    where s.salesman_id = aSalesmanId1 and dro2.duel_round_type = 'F';
    
     if(locExpectedCount != 0) then
      dbms_output.put_line('Salesmen(' ||aSalesmanId1 || ', ' || aSalesmanId2 || ') have already played together.');
      rollback;
      raise e_ValidationEx;
    end if;
    
    --check dealer numbers
    locExpectedCount := null;
    
    select count(*) into locExpectedCount from dsy_salesman s1
           inner join (
              select d2.dealer_id from dsy_salesman s2
                inner join dsy_dealer d2
                on s2.dealer_id = d2.dealer_id
              where s2.salesman_id = aSalesmanId2) d1
           on s1.dealer_id = d1.dealer_id
    where s1.salesman_id = aSalesmanId1;
    
    if(locExpectedCount != 0) then
      dbms_output.put_line('Salesmen(' ||aSalesmanId1 || ', ' || aSalesmanId2 || ') have the same dealer.');
      rollback;
      raise e_ValidationEx;
    end if;
    
  
  end;
  
  procedure createMatchRace(aDuelMatchId int, aDuelRaceId int)
    is
    locDuelMatchRaceId int;
   
  begin
    
     select S_DSC_DUEL_MATCH_RACE.nextval into locDuelMatchRaceId from dual;
         
     insert into dsc_duel_match_race (duel_match_race_id, duel_match_id, duel_race_id)
     values (locDuelMatchRaceId, aDuelMatchId, aDuelRaceId);
  end;
  
  procedure assignSalesmanToMatch(aDuelMatchId int, aSalesmanId int, aSortOrder int)
    is
    locSalesmanId int;
    locDuelMatchParticipantId int;
    
  begin
    
    if(aSalesmanId is null) then
      return;
    end if;
         
    select S_DSC_DUEL_MATCH_PARTICIPANT.nextval into locDuelMatchParticipantId from dual;
    
    insert into dsc_duel_match_participant (duel_match_participant_id, duel_match_id, salesman_id, sort_order)
    values (locDuelMatchParticipantId, aDuelMatchId, aSalesmanId, aSortOrder);
    
  end;


begin

  duelId := 1;  
  duelMatchGroupNumber := 7;

  userPortalIdList := USER_PORTAL_ID_LIST_TYPE (
USER_PORTAL_ID_ARRAY('17124', '104489'),
USER_PORTAL_ID_ARRAY('13423', '5056'),
USER_PORTAL_ID_ARRAY('13855', '6967'),
USER_PORTAL_ID_ARRAY('4816', '104472'),
USER_PORTAL_ID_ARRAY('1294', '72302'),
USER_PORTAL_ID_ARRAY('11377', '104627'),
USER_PORTAL_ID_ARRAY('28154', '105796'),
USER_PORTAL_ID_ARRAY('7496', '56270'),
USER_PORTAL_ID_ARRAY('45903', '95402'),
USER_PORTAL_ID_ARRAY('29830', '105291'),
USER_PORTAL_ID_ARRAY('83230', '100372'),
USER_PORTAL_ID_ARRAY('164', ''),
USER_PORTAL_ID_ARRAY('73990', '104273'),
USER_PORTAL_ID_ARRAY('93815', '102245'),
USER_PORTAL_ID_ARRAY('93973', '103387'),
USER_PORTAL_ID_ARRAY('102804', '104227'),
USER_PORTAL_ID_ARRAY('104716', ''),
USER_PORTAL_ID_ARRAY('11234', '5187'),
USER_PORTAL_ID_ARRAY('8190', '62178'),
USER_PORTAL_ID_ARRAY('13699', '4589'),
USER_PORTAL_ID_ARRAY('5764', '100491'),
USER_PORTAL_ID_ARRAY('105923', ''),
USER_PORTAL_ID_ARRAY('11806', '4095'),
USER_PORTAL_ID_ARRAY('2609', '28471'),
USER_PORTAL_ID_ARRAY('11520', '15887'),
USER_PORTAL_ID_ARRAY('26575', '6554'),
USER_PORTAL_ID_ARRAY('1614', '68978'),
USER_PORTAL_ID_ARRAY('1761', '16507'),
USER_PORTAL_ID_ARRAY('13472', '67196'),
USER_PORTAL_ID_ARRAY('12102', '16294'),
USER_PORTAL_ID_ARRAY('627', '64272'),
USER_PORTAL_ID_ARRAY('11489', '52620'),
USER_PORTAL_ID_ARRAY('13622', '43766'),
USER_PORTAL_ID_ARRAY('485', '102612'),
USER_PORTAL_ID_ARRAY('1711', '92339'),
USER_PORTAL_ID_ARRAY('3078', '67741'),
USER_PORTAL_ID_ARRAY('3029', '243'),
USER_PORTAL_ID_ARRAY('14158', '102054'),
USER_PORTAL_ID_ARRAY('45292', '10417'),
USER_PORTAL_ID_ARRAY('9300', '105324'),
USER_PORTAL_ID_ARRAY('24771', '91826'),
USER_PORTAL_ID_ARRAY('9862', '102409'),
USER_PORTAL_ID_ARRAY('72330', '91505'),
USER_PORTAL_ID_ARRAY('74733', '105467'),
USER_PORTAL_ID_ARRAY('88751', '94504'),
USER_PORTAL_ID_ARRAY('91707', '100565'),
USER_PORTAL_ID_ARRAY('90336', '12117'),
USER_PORTAL_ID_ARRAY('94474', '101622'),
USER_PORTAL_ID_ARRAY('96500', '107244'),
USER_PORTAL_ID_ARRAY('89784', '102465'),
USER_PORTAL_ID_ARRAY('104475', '105045')
);

   counter := 1;  
   expectedRaceCount := 2;
    
   for selectedRace in (select drace.duel_race_id from dsc_duel_race drace
                    
                    inner join dsc_duel_round dround
                    on dround.duel_round_id = drace.duel_round_id
                  
                    inner join dsc_duel duel
                    on duel.duel_id = dround.duel_id and duel.duel_id = duelId
                    where drace.duel_match_group_number = duelMatchGroupNumber)
    loop
    
      if(counter > expectedRaceCount) then
        dbms_output.put_line('Unexpected count of races.');
        rollback;
        raise e_TooManyRaces;
        return;
      end if;
      
      if(counter = 1) then
        duelRaceId1 := selectedRace.duel_race_id;
      else
        duelRaceId2 := selectedRace.duel_race_id;
      end if;
      
      counter := counter + 1;
   
    end loop;
    
     if(counter - 1 != expectedRaceCount) then
        dbms_output.put_line('Unexpected count of races.' || counter || ' exp ' || expectedRaceCount);
        rollback;
        return;
    end if;
    
 

  for i in userPortalIdList.first..userPortalIdList.last loop

    duelMatchId := createDuelMatch(duelId);
    
    createMatchRace(duelMatchId, duelRaceId1);
    createMatchRace(duelMatchId, duelRaceId2);
    
    salesmanId1 := getSalesmanId(userPortalIdList(i)(1));
    
    if(userPortalIdList(i)(2) is null) then
      salesmanId2 := null;
    else
     salesmanId2 := getSalesmanId(userPortalIdList(i)(2));
    end if;
  
    checkSalesmenMatchConnection(salesmanId1, salesmanId2, duelId);
  
    assignSalesmanToMatch(duelMatchId, salesmanId1, 1);
    assignSalesmanToMatch(duelMatchId, salesmanId2, 2);


  end loop;
  
  commit;
end;


