/*
  This script proposes candidates for new duel match
  (c) 2014 Baader Computer, Jiri Pergl
*/

SET SERVEROUTPUT ON size 1000000;

create global temporary table temp_complete_salesman_race
  on commit preserve rows
  as
  /*
  select s.salesman_id, u.portal_user_id, u.login_name, u.first_name, u.last_name, d.dealer_id, d.dealer_number, d.dealer_name, dm.duel_match_id, dr1.duel_race_id, sg.salesman_group_id, sgd.salesman_group_def_id, sgd.salesman_group_name, dre1.race_points, dre1.sales_points, dre1.bonus_points
  from dsy_salesman s
   
   inner join dsc_salesman_group sg
   on sg.salesman_id = s.salesman_id
   
   inner join dsc_salesman_group_def sgd
   on sgd.salesman_group_def_id = sg.salesman_group_def_id
   
   inner join dsc_duel_se_group dsg1
   on dsg1.sale_evaluation_group_id = sgd.sale_evaluation_group_id
   
   inner join dsc_duel du
   on du.duel_id = dsg1.duel_id
   
   inner join dsy_user u
   on u.user_id = s.salesman_id
   
   inner join dsy_dealer d
   on d.dealer_id = s.dealer_id
      
   left outer join dsc_duel_match_participant dmp
   on dmp.salesman_id = s.salesman_id
   
   left outer join dsc_duel_match dm
   on dmp.duel_match_id = dm.duel_match_id and dm.duel_id = du.duel_id
   
   left outer join dsc_duel_match_race dmr1
   on dm.duel_match_id = dmr1.duel_match_id
   
   left outer join dsc_duel_race dr1
   on dr1.duel_race_id = dmr1.duel_race_id
   
   left outer join dsc_duel_race_evaluation dre1
   on dr1.duel_race_id = dre1.duel_race_id and  s.salesman_id = dre1.salesman_id and dre1.duel_se_group_id = dsg1.duel_se_group_id
   
  where sgd.sale_evaluation_group_id in(22001, 22002) and (dm.duel_match_id is null or dr1.duel_match_group_number = 3);
  */
  
  
  /* unassigned salesmen to current race, but they logged to the match during the waiting period.*/
/*  
  select s.salesman_id, u.portal_user_id, u.login_name, u.first_name, u.last_name, d.dealer_id, d.dealer_number, d.dealer_name, dm.duel_match_id, dr1.duel_race_id, sg.salesman_group_id, sgd.salesman_group_def_id, sgd.salesman_group_name, dre1.race_points, dre1.sales_points, dre1.bonus_points
  from dsy_salesman s
   
   inner join dsc_salesman_group sg
   on sg.salesman_id = s.salesman_id
   
   inner join dsc_salesman_group_def sgd
   on sgd.salesman_group_def_id = sg.salesman_group_def_id
   
   inner join dsc_duel_se_group dsg1
   on dsg1.sale_evaluation_group_id = sgd.sale_evaluation_group_id
   
   inner join dsc_duel du
   on du.duel_id = dsg1.duel_id
   
   inner join dsy_user u
   on u.user_id = s.salesman_id
   
   inner join dsc_salesman_participation sp
   on u.user_id = sp.salesman_id
   
   inner join dsy_dealer d
   on d.dealer_id = s.dealer_id
      
   left outer join dsc_duel_match_participant dmp
   on dmp.salesman_id = s.salesman_id
   
   left outer join dsc_duel_match dm
   on dmp.duel_match_id = dm.duel_match_id and dm.duel_id = du.duel_id
   
   left outer join dsc_duel_match_race dmr1
   on dm.duel_match_id = dmr1.duel_match_id
   
   left outer join dsc_duel_race dr1
   on dr1.duel_race_id = dmr1.duel_race_id
   
   left outer join dsc_duel_race_evaluation dre1
   on dr1.duel_race_id = dre1.duel_race_id and  s.salesman_id = dre1.salesman_id and dre1.duel_se_group_id = dsg1.duel_se_group_id
   
  where sgd.sale_evaluation_group_id in(22001, 22002) and (dm.duel_match_id is null or (dr1.duel_match_group_number in(4) and not exists(select 1 from dsc_duel_match_participant dmp2
                                                                      join dsc_duel_match dm 
                                                                        on (dm.duel_match_id = dmp2.duel_match_id) 
                                                                      join dsc_duel_match_race dmr
                                                                        on (dmr.duel_match_id = dm.duel_match_id and dmr.duel_race_id = 109)
                                                             where dmp2.salesman_id = s.salesman_id )));
--*/
select s.salesman_id, u.portal_user_id, u.login_name, u.first_name, u.last_name, d.dealer_id, d.dealer_number, d.dealer_name, dm.duel_match_id, dr1.duel_race_id, sg.salesman_group_id, sgd.salesman_group_def_id, sgd.salesman_group_name, dre1.race_points, dre1.sales_points, dre1.bonus_points
 from dsy_salesman s
   
   inner join dsc_salesman_group sg
   on sg.salesman_id = s.salesman_id
   
   inner join dsc_salesman_group_def sgd
   on sgd.salesman_group_def_id = sg.salesman_group_def_id
   
   inner join dsc_duel_se_group dsg1
   on dsg1.sale_evaluation_group_id = sgd.sale_evaluation_group_id
   
   inner join dsc_duel du
   on du.duel_id = dsg1.duel_id
   
   inner join dsy_user u
   on u.user_id = s.salesman_id
   
   inner join dsc_salesman_participation sp
   on u.user_id = sp.salesman_id and sp.competition_id = 22
   
   inner join dsy_dealer d
   on d.dealer_id = s.dealer_id
      
   left outer join dsc_duel_match_participant dmp
   on dmp.salesman_id = s.salesman_id
   
   left outer join dsc_duel_match dm
   on dmp.duel_match_id = dm.duel_match_id and dm.duel_id = du.duel_id
   
   left outer join dsc_duel_match_race dmr1
   on dm.duel_match_id = dmr1.duel_match_id
   
   left outer join dsc_duel_race dr1
   on dr1.duel_race_id = dmr1.duel_race_id
   /*
   inner join (
      select dre2.salesman_id, count(*) as won_races 
        from dsc_duel_race_evaluation dre2
        where dre2.race_points > 0
        and dre2.duel_race_id in(
          select dr2.duel_race_id
          from dsc_duel_race dr2
            where dr2.duel_round_id in (
              select dr2.duel_round_id from dsc_duel_round dr2
              where dr2.duel_id in (
                select dd2.duel_id from dsc_duel dd2
                where dd2.duel_id = 1
              )
            )
        )
      
      group by dre2.salesman_id 
    ) won_races_view
    on won_races_view.salesman_id = s.salesman_id and won_races > 2
    */
   
   left outer join dsc_duel_race_evaluation dre1
   on dr1.duel_race_id = dre1.duel_race_id and  s.salesman_id = dre1.salesman_id and dre1.duel_se_group_id = dsg1.duel_se_group_id
   
  where sgd.sale_evaluation_group_id in(22001, 22002) and dr1.duel_match_group_number in(6) and (not exists(select 1 from dsc_duel_match_participant dmp2
                                                                      join dsc_duel_match dm 
                                                                        on (dm.duel_match_id = dmp2.duel_match_id) 
                                                                      join dsc_duel_match_race dmr
                                                                        on (dmr.duel_match_id = dm.duel_match_id and dmr.duel_race_id = 113)
                                                             where dmp2.salesman_id = s.salesman_id ));
  
create global temporary table temp_salesman_race
  on commit preserve rows
  as select * from temp_complete_salesman_race tcsr
  where tcsr.duel_race_id is null or tcsr.duel_race_id = (select max(dmr.duel_race_id) from dsc_duel_match_race dmr where dmr.duel_match_id = tcsr.duel_match_id );

drop table temp_assigned_salesmen_race;
create table temp_assigned_salesmen_race
  (
    "USER_1_SALESMAN_ID" NUMBER(38,0) PRIMARY KEY,
    "USER_1_PORTAL_USER_ID" NUMBER(38,0) NOT NULL,
    "USER_1_FIRST_NAME" NVARCHAR2(50),
    "USER_1_LAST_NAME" NVARCHAR2(50),
    "USER_1_DEALER_NUMBER" NVARCHAR2(50),
    "USER_1_DEALER_NAME" NVARCHAR2(100),
    "USER_1_WON_RACE" NUMBER(1,0),
    "USER_1_RACING_POINTS_1" NUMBER(10,0),
    "USER_1_RACING_POINTS_2" NUMBER(10,0),
    
    "USER_2_SALESMAN_ID" NUMBER(38,0),
    "USER_2_PORTAL_USER_ID" NUMBER(38,0),
    "USER_2_FIRST_NAME" NVARCHAR2(50),
    "USER_2_LAST_NAME" NVARCHAR2(50),
    "USER_2_DEALER_NUMBER" NVARCHAR2(50),
    "USER_2_DEALER_NAME" NVARCHAR2(100),
    "USER_2_WON_RACE" NUMBER(1,0),
    "USER_2_RACING_POINTS_1" NUMBER(10,0),
    "USER_2_RACING_POINTS_2" NUMBER(10,0),
    "SALESMAN_GROUP_NAME" NVARCHAR2(100));
  
declare

subtype salesmanDuelRecordType is temp_salesman_race%rowtype;


fStartSalesmenCount int;
fFinalSalesmanCount int;

fSalesmanDuelRecord salesmanDuelRecordType;

testCount int;

 procedure createNewMatchRace(salesmanId1 in int, salesmanId2 in int)
 is
 
  locSalesman1Record salesmanDuelRecordType;
  locSalesman2Record salesmanDuelRecordType;
 
  locSalesman1WonRace int;
  locSalesman2WonRace int;
 
  locSalesman1CurrentRacePoints2 int;
  locSalesman2CurrentRacePoints2 int;
 
  begin
  
   --dbms_output.put_line('Create ' || salesmanId1 || ' --S2-- ' || salesmanId2);
    
     select (coalesce(tcsr.sales_points, 0) + coalesce(tcsr.bonus_points, 0)) into locSalesman1CurrentRacePoints2 from temp_complete_salesman_race tcsr
        where 
          (tcsr.duel_race_id = (select max(tcsr2.duel_race_id) from temp_complete_salesman_race tcsr2 where tcsr2.salesman_id = salesmanId1) or tcsr.duel_race_id is null)
          and tcsr.salesman_id = salesmanId1;
   
    select * into locSalesman1Record from temp_salesman_race where salesman_id = salesmanId1;
    
    if(locSalesman1Record.race_points > 0) then
      locSalesman1WonRace := 1;
    else
      locSalesman1WonRace := 0;
    end if;
  
    if(salesmanId2 is null) then
   
    -- assigned only one salesman
    
      insert into temp_assigned_salesmen_race (user_1_salesman_id, user_1_portal_user_id, user_1_first_name, user_1_last_name, user_1_dealer_number, user_1_dealer_name,
      user_1_won_race, user_1_racing_points_1, user_1_racing_points_2, salesman_group_name)
      values (locSalesman1Record.salesman_id, locSalesman1Record.portal_user_id, locSalesman1Record.first_name, locSalesman1Record.last_name, locSalesman1Record.dealer_number, locSalesman1Record.dealer_name,
      locSalesman1WonRace, (coalesce(locSalesman1Record.sales_points, 0) + coalesce(locSalesman1Record.bonus_points, 0)), locSalesman1CurrentRacePoints2, locSalesman1Record.salesman_group_name);
      
      delete from temp_salesman_race where salesman_id = salesmanId1;
      --dbms_output.put_line('Only one salesman was assigned for race' || salesmanId1);
         
    else
     --dbms_output.put_line('Select 1' || salesmanId2);
       -- assigned both salesmen to race
        select (coalesce(tcsr.sales_points, 0) + coalesce(tcsr.bonus_points, 0)) into locSalesman2CurrentRacePoints2 from temp_complete_salesman_race tcsr
        where 
          (tcsr.duel_race_id = (select max(tcsr2.duel_race_id) from temp_complete_salesman_race tcsr2 where tcsr2.salesman_id = salesmanId2) or tcsr.duel_race_id is null)
          and tcsr.salesman_id = salesmanId2;
      
       select * into locSalesman2Record from temp_salesman_race where salesman_id = salesmanId2;
         
         if(locSalesman2Record.race_points > 0) then
           locSalesman2WonRace := 1;
          else
            locSalesman2WonRace := 0;
          end if;
       
       insert into temp_assigned_salesmen_race (user_1_salesman_id, user_1_portal_user_id, user_1_first_name, user_1_last_name, user_1_dealer_number, user_1_dealer_name,
            user_1_won_race, user_1_racing_points_1, user_1_racing_points_2,
            user_2_salesman_id, user_2_portal_user_id, user_2_first_name, user_2_last_name, user_2_dealer_number, user_2_dealer_name,
            user_2_won_race, user_2_racing_points_1, user_2_racing_points_2, salesman_group_name)
           values (locSalesman1Record.salesman_id, locSalesman1Record.portal_user_id, locSalesman1Record.first_name, locSalesman1Record.last_name, locSalesman1Record.dealer_number, locSalesman1Record.dealer_name,
           locSalesman1WonRace, (coalesce(locSalesman1Record.sales_points, 0) + coalesce(locSalesman1Record.bonus_points, 0)), locSalesman1CurrentRacePoints2,
           locSalesman2Record.salesman_id, locSalesman2Record.portal_user_id, locSalesman2Record.first_name, locSalesman2Record.last_name, locSalesman2Record.dealer_number, locSalesman2Record.dealer_name,
           locSalesman2WonRace, (coalesce(locSalesman2Record.sales_points, 0) + coalesce(locSalesman2Record.bonus_points, 0)), locSalesman2CurrentRacePoints2, locSalesman1Record.salesman_group_name);
      
      delete from temp_salesman_race where salesman_id in(salesmanId1, salesmanId2);
       --dbms_output.put_line('Both salesmen were assigned for race -' || salesmanId1 || ' ' || salesmanId2);
    end if;  
  end;
  
  /**
     Assignes salesman with the first free winner salesman
    or do nothing if it does not exist free winner salesman; then return code false
   */
   procedure assignedSalesman(currentSalesmanRecord in salesmanDuelRecordType, winnerMode in boolean)
   
     is
     
     locDealerId int;
     locExistSalesman int;
     locCounter int;
     locTotalCount int;
     locSalesmanDuelRecord salesmanDuelRecordType;
     locAvailableSalesmanId int;
     locLastSalesmanId int;
      
     begin
     
     --dbms_output.put_line('Parameters:' ||  currentSalesmanRecord.salesman_id || ', ' || currentSalesmanRecord.dealer_id);
     select count(*) into locExistSalesman  from temp_salesman_race where salesman_id = currentSalesmanRecord.salesman_id;
       if(locExistSalesman != 1)
        then
          --dbms_output.put_line('Salesman - ' || currentSalesmanRecord.salesman_id || ' has been already assigned to the final table.');
          return;
       end if;
    
    
        locAvailableSalesmanId := null;
        locLastSalesmanId := null;
          --find free salesmen
         begin
         
          for availableSalesman in (
            select tsr1.salesman_id, tsr1.duel_race_id, tsr1.race_points, tsr1.dealer_id, (coalesce(tsr1.sales_points, 0) + coalesce(tsr1.bonus_points, 0)) as points_result 
            from temp_salesman_race tsr1
  
              inner join (select tsr2.dealer_id, count(*) as dealer_group_count from temp_salesman_race tsr2
                            where not exists(
                               select * 
                               from dsc_duel_match_participant dmp1
                               where dmp1.salesman_id = currentSalesmanRecord.salesman_id and dmp1.duel_match_id in (
                                  select dmp2.duel_match_id from dsc_duel_match_participant dmp2 
                                  where dmp2.salesman_id = tsr2.salesman_id))
                            and tsr2.salesman_group_def_id = currentSalesmanRecord.salesman_group_def_id and tsr2.dealer_id != currentSalesmanRecord.dealer_id
                            group by tsr2.dealer_id) dealers
              on dealers.dealer_id = tsr1.dealer_id
    
            where not exists(
                             select * from dsc_duel_match_participant dmp3
                             where dmp3.salesman_id = currentSalesmanRecord.salesman_id and dmp3.duel_match_id in (
                                select dmp4.duel_match_id from dsc_duel_match_participant dmp4 
                                inner join dsc_duel_match_race dmr4
                                on dmr4.duel_match_id = dmp4.duel_match_id and dmr4.duel_race_id > 108
                                where dmp4.salesman_id = tsr1.salesman_id))
            and tsr1.salesman_group_def_id = currentSalesmanRecord.salesman_group_def_id and tsr1.dealer_id != currentSalesmanRecord.dealer_id
            order by tsr1.race_points, dealers.dealer_group_count DESC, points_result DESC
           )
           loop
         --   dbms_output.put_line('Subrequest');
            locLastSalesmanId := availableSalesman.salesman_id;
           
            if(winnerMode) then
           
              if(availableSalesman.race_points > 0) then
             --  dbms_output.put_line('winner found');
                  locAvailableSalesmanId := availableSalesman.salesman_id;
                  exit;
              end if;
            else
             -- dbms_output.put_line('looser found ' || availableSalesman.salesman_id);
              locAvailableSalesmanId := availableSalesman.salesman_id;
              exit;
            end if;
           
           locCounter := locCounter + 1;
           end loop;
         --  dbms_output.put_line('create salesman ' || currentSalesmanRecord.salesman_id || ' ' || locAvailableSalesmanId);
           createNewMatchRace(currentSalesmanRecord.salesman_id, locAvailableSalesmanId);
           return;
         exception
           when NO_DATA_FOUND then
         --   dbms_output.put_line('no data ' || currentSalesmanRecord.salesman_id);
               createNewMatchRace(currentSalesmanRecord.salesman_id, null);
               return;
         end;
       --  dbms_output.put_line('no data 2 ');
       if(locLastSalesmanId is null) then
        createNewMatchRace(currentSalesmanRecord.salesman_id, null);
       else
        createNewMatchRace(currentSalesmanRecord.salesman_id, locLastSalesmanId); 
       end if;
         
  end;
 
 procedure cleanTemporaryTables
 is
   begin
   
      execute immediate('truncate table temp_complete_salesman_race');
      execute immediate('drop table temp_complete_salesman_race');
      
      execute immediate('truncate table temp_salesman_race');
      execute immediate('drop table temp_salesman_race');
     -- execute immediate('truncate table temp_assigned_salesmen_race');
      --execute immediate('drop table temp_assigned_salesmen_race');
      dbms_output.put_line('Cleaning of tables was succefull.');
    end;

-- starts block
begin
     
  /*  
  begin
    -- clean up or create final table
    select count(*) into testCount from temp_assigned_salesmen_race;
    execute immediate('delete from temp_assigned_salesmen_race');      
   exception
    when OTHERS then
          dbms_output.put_line('exception' || SQLCODE);
      if( SQLCODE = -942) then
        execute immediate('
        create table temp_assigned_salesmen_race
          (
            "USER_1_SALESMAN_ID" NUMBER(38,0) PRIMARY KEY,
            "USER_1_PORTAL_USER_ID" NUMBER(38,0) NOT NULL,
            "USER_1_FIRST_NAME" NVARCHAR2(50),
            "USER_1_LAST_NAME" NVARCHAR2(50),
            "USER_1_DEALER_NUMBER" NVARCHAR2(50),
            "USER_1_DEALER_NAME" NVARCHAR2(100),
            "USER_1_WON_RACE" NUMBER(1,0),
            "USER_1_RACING_POINTS_1" NUMBER(10,0),
            "USER_1_RACING_POINTS_2" NUMBER(10,0),
            
            "USER_2_SALESMAN_ID" NUMBER(38,0),
            "USER_2_PORTAL_USER_ID" NUMBER(38,0),
            "USER_2_FIRST_NAME" NVARCHAR2(50),
            "USER_2_LAST_NAME" NVARCHAR2(50),
            "USER_2_DEALER_NUMBER" NVARCHAR2(50),
            "USER_2_DEALER_NAME" NVARCHAR2(100),
            "USER_2_WON_RACE" NUMBER(1,0),
            "USER_2_RACING_POINTS_1" NUMBER(10,0),
            "USER_2_RACING_POINTS_2" NUMBER(10,0),
            "SALESMAN_GROUP_NAME" NVARCHAR2(100))');
            null;
      else
         raise;
      end if;
   end;*/
  
  select count(*) into fStartSalesmenCount from temp_salesman_race;
   
   dbms_output.put_line('Start count of salesmen: ' || fStartSalesmenCount);

  -- assigned winner salesmen 
   for fSalesmanDuelRecord in (select * from temp_salesman_race tsr where tsr.race_points > 0)
    loop
       assignedSalesman(fSalesmanDuelRecord, true);
    end loop;
  
    -- assigned rest salesmen
    for locSalesmanDuelRecord in (select * from temp_salesman_race)
     loop
      assignedSalesman(locSalesmanDuelRecord, false);
     end loop;
  
   select count(*) into fFinalSalesmanCount from temp_salesman_race;

   if(fFinalSalesmanCount != 0) then
    select count(*) into fFinalSalesmanCount from temp_assigned_salesmen_race;
      raise_application_error(-20001, 'Assigment of salesmen was failed. Start('|| fStartSalesmenCount  ||') and final('|| fFinalSalesmanCount  ||') count is not equal.');
      dbms_output.put_line(SQLERRM);
   end if;
   
  for finalAssigment in (select * from temp_assigned_salesmen_race)
   loop
  /* dbms_output.put_line('------------------- --Start-- -----------------');
      dbms_output.put_line(finalAssigment.user_1_salesman_id || ' Name: ' || finalAssigment.user_1_last_name || ' Won race ' || finalAssigment.user_1_won_race || ' Points1 ' || finalAssigment.user_1_racing_points_1 || ' Points2 '|| finalAssigment.user_1_racing_points_2);
     -- dbms_output.put_line('------------------- --S2-- -----------------');
      dbms_output.put_line(finalAssigment.user_2_salesman_id || ' Name: ' || finalAssigment.user_2_last_name || ' Won race ' || finalAssigment.user_2_won_race || ' Points1 ' || finalAssigment.user_2_racing_points_1 || ' Points2 '|| finalAssigment.user_2_racing_points_2);
      dbms_output.put_line('Salesman group: ' || finalAssigment.salesman_group_name);
      dbms_output.put_line('------------------- --Next-- -----------------');*/
   dbms_output.put_line( 
             finalAssigment.user_1_salesman_id || ', ' || finalAssigment.user_1_last_name || ', ' 
          || finalAssigment.user_1_dealer_number || ', ' || finalAssigment.user_1_dealer_name 
          || ', ' || finalAssigment.user_1_won_race || ', ' || finalAssigment.user_1_racing_points_1 || ', '|| finalAssigment.user_1_racing_points_2 || ', '
          || finalAssigment.user_2_salesman_id || ', ' || finalAssigment.user_2_last_name || ', ' 
          || finalAssigment.user_2_dealer_number || ', ' || finalAssigment.user_2_dealer_name || ', ' 
          || finalAssigment.user_2_won_race || ', ' || finalAssigment.user_2_racing_points_1 || ', '|| finalAssigment.user_2_racing_points_2
          
          );
   end loop;
  
  cleanTemporaryTables();
commit;

end;


