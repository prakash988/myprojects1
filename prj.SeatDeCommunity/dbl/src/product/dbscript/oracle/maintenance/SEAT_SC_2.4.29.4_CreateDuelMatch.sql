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
      
    where s.salesman_id = aSalesmanId1;
    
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
  duelMatchGroupNumber := 2;

   userPortalIdList := USER_PORTAL_ID_LIST_TYPE (
      USER_PORTAL_ID_ARRAY('13699', '87956'),
          USER_PORTAL_ID_ARRAY('2856', '1737'),
          USER_PORTAL_ID_ARRAY('1530', '90820'),
          USER_PORTAL_ID_ARRAY('193', '6967'),
          USER_PORTAL_ID_ARRAY('16286', '9300'),
          USER_PORTAL_ID_ARRAY('106917', '104943'),
          USER_PORTAL_ID_ARRAY('12117', '105135'),
          USER_PORTAL_ID_ARRAY('100458', '102612'),
          USER_PORTAL_ID_ARRAY('94474', '106448'),
          USER_PORTAL_ID_ARRAY('100984', '104472'),
          USER_PORTAL_ID_ARRAY('7184', '4589'),
          USER_PORTAL_ID_ARRAY('13855', '104489'),
          USER_PORTAL_ID_ARRAY('4095', '11234'),
          USER_PORTAL_ID_ARRAY('485', '105324'),
          USER_PORTAL_ID_ARRAY('17124', '164'),
          USER_PORTAL_ID_ARRAY('11806', '101622'),
          USER_PORTAL_ID_ARRAY('5187', '28154'),
          USER_PORTAL_ID_ARRAY('4363', '90336'),
          USER_PORTAL_ID_ARRAY('104475', '103892'),
          USER_PORTAL_ID_ARRAY('105160', '106592'),
          USER_PORTAL_ID_ARRAY('103109', '107102'),
          USER_PORTAL_ID_ARRAY('105045', ''),
          USER_PORTAL_ID_ARRAY('2821', '104716'),
          USER_PORTAL_ID_ARRAY('5764', '13349'),
          USER_PORTAL_ID_ARRAY('13085', '59188'),
          USER_PORTAL_ID_ARRAY('6088', '11616'),
          USER_PORTAL_ID_ARRAY('394', '100793'),
          USER_PORTAL_ID_ARRAY('941', '107079'),
          USER_PORTAL_ID_ARRAY('16651', '105206'),
          USER_PORTAL_ID_ARRAY('3029', '105885'),
          USER_PORTAL_ID_ARRAY('243', '84828'),
          USER_PORTAL_ID_ARRAY('93123', '94696'),
          USER_PORTAL_ID_ARRAY('106434', ''),
          USER_PORTAL_ID_ARRAY('3212', '100491'),
          USER_PORTAL_ID_ARRAY('214', '567'),
          USER_PORTAL_ID_ARRAY('944', '102804'),
          USER_PORTAL_ID_ARRAY('104227', '106390'),
          USER_PORTAL_ID_ARRAY('106324', ''),
          USER_PORTAL_ID_ARRAY('4066', '102245'),
          USER_PORTAL_ID_ARRAY('3051', '85922'),
          USER_PORTAL_ID_ARRAY('16507', '101664'),
          USER_PORTAL_ID_ARRAY('13423', '94739'),
          USER_PORTAL_ID_ARRAY('5013', '104454'),
          USER_PORTAL_ID_ARRAY('1711', '83230'),
          USER_PORTAL_ID_ARRAY('7668', '93815'),
          USER_PORTAL_ID_ARRAY('24500', '100372'),
          USER_PORTAL_ID_ARRAY('12173', '13066'),
          USER_PORTAL_ID_ARRAY('11488', '34289'),
          USER_PORTAL_ID_ARRAY('26244', '96527'),
          USER_PORTAL_ID_ARRAY('4472', '91505'),
          USER_PORTAL_ID_ARRAY('1625', '97797'),
          USER_PORTAL_ID_ARRAY('12617', '107244'),
          USER_PORTAL_ID_ARRAY('3327', '16686'),
          USER_PORTAL_ID_ARRAY('627', '92339'),
          USER_PORTAL_ID_ARRAY('12198', '45903'),
          USER_PORTAL_ID_ARRAY('84829', '88145'),
          USER_PORTAL_ID_ARRAY('95402', '105134'),
          USER_PORTAL_ID_ARRAY('105467', '89556'),
          USER_PORTAL_ID_ARRAY('96500', '95519'),
          USER_PORTAL_ID_ARRAY('93264', '93924'),
          USER_PORTAL_ID_ARRAY('64272', '84260'),
          USER_PORTAL_ID_ARRAY('15887', '94504'),
          USER_PORTAL_ID_ARRAY('72330', '86956'),
          USER_PORTAL_ID_ARRAY('73542', ''),
          USER_PORTAL_ID_ARRAY('3974', '1761'),
          USER_PORTAL_ID_ARRAY('106076', ''),
          USER_PORTAL_ID_ARRAY('11520', '11953'),
          USER_PORTAL_ID_ARRAY('24249', '72689'),
          USER_PORTAL_ID_ARRAY('26575', '34778'),
          USER_PORTAL_ID_ARRAY('7159', '88751'),
          USER_PORTAL_ID_ARRAY('5056', '34651'),
          USER_PORTAL_ID_ARRAY('11489', '3416'),
          USER_PORTAL_ID_ARRAY('12102', '74378'),
          USER_PORTAL_ID_ARRAY('13177', '45843'),
          USER_PORTAL_ID_ARRAY('56270', '97818'),
          USER_PORTAL_ID_ARRAY('68978', '9862'),
          USER_PORTAL_ID_ARRAY('7496', '104184'),
          USER_PORTAL_ID_ARRAY('29830', '104253'),
          USER_PORTAL_ID_ARRAY('16973', '31390'),
          USER_PORTAL_ID_ARRAY('26519', '29278'),
          USER_PORTAL_ID_ARRAY('8190', '104273'),
          USER_PORTAL_ID_ARRAY('45292', '93973'),
          USER_PORTAL_ID_ARRAY('10939', '105291'),
          USER_PORTAL_ID_ARRAY('77068', '95998'),
          USER_PORTAL_ID_ARRAY('67196', '24771'),
          USER_PORTAL_ID_ARRAY('13472', '73168'),
          USER_PORTAL_ID_ARRAY('62178', '106837'),
          USER_PORTAL_ID_ARRAY('89784', '83539'),
          USER_PORTAL_ID_ARRAY('107202', '102409'),
          USER_PORTAL_ID_ARRAY('89632', '107059'),
          USER_PORTAL_ID_ARRAY('102533', '102137'),
          USER_PORTAL_ID_ARRAY('52620', '67741'),
          USER_PORTAL_ID_ARRAY('71316', '10417'),
          USER_PORTAL_ID_ARRAY('91707', '104474'),
          USER_PORTAL_ID_ARRAY('16294', '106458'),
          USER_PORTAL_ID_ARRAY('73990', '102465'),
          USER_PORTAL_ID_ARRAY('91826', '100565'),
          USER_PORTAL_ID_ARRAY('102056', '105695'),
          USER_PORTAL_ID_ARRAY('11377', '103387'),
          USER_PORTAL_ID_ARRAY('3078', '72822'),
          USER_PORTAL_ID_ARRAY('1614', '88902'),
          USER_PORTAL_ID_ARRAY('8339', '104627'),
          USER_PORTAL_ID_ARRAY('87420', '101890'),
          USER_PORTAL_ID_ARRAY('105580', '105297'),
          USER_PORTAL_ID_ARRAY('14158', '43766'),
          USER_PORTAL_ID_ARRAY('13622', '28471'),
          USER_PORTAL_ID_ARRAY('61762', '102538'),
          USER_PORTAL_ID_ARRAY('95141', '106219'),
          USER_PORTAL_ID_ARRAY('72302', ''),
          USER_PORTAL_ID_ARRAY('28359', '105923'),
          USER_PORTAL_ID_ARRAY('2609', '102054'),
          USER_PORTAL_ID_ARRAY('11904', '1294'),
          USER_PORTAL_ID_ARRAY('105468', '102221')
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


