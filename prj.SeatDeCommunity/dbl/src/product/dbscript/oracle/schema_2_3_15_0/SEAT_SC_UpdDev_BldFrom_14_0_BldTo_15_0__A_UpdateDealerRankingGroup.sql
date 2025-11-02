/*
  Resolves the assignment dealers to their dealer group by dealer sales target
  (c) 2011 Baader Computer, Jiri Pergl
*/

SET SERVEROUTPUT ON size 1000000;

declare 
type fDealer_Id is table of DSY_DEALER.DEALER_ID%type;
type fDealer_Sales_Target is table of V_ESR_GS_DEALER_SALES_TARGET.ANNUAL_SALES_TARGET%type;
type fDealer_Group_Definition_Id is table of DSC_DEALER_GROUP_DEF.DEALER_GROUP_DEF_ID%type;

f_dealer_id fDealer_Id;
f_dealer_sales_target fDealer_Sales_Target;
f_dealer_group_definition_id fDealer_Group_Definition_Id;
fCurrentYear int;
fCompetitionId int;



function getNewDealerGroupId return int
  is
    locDealerGroupId int;
  begin
    select S_DSC_DEALER_GROUP.nextval into locDealerGroupId from dual;
    return locDealerGroupId;
  end;

procedure createDealerGroupForDealer(aDealerId in int, aDealerGroupDefinitionId in int) 
  is
    locDealerGroupId int;
  begin
    locDealerGroupId := getNewDealerGroupId();
    insert into DSC_DEALER_GROUP (DEALER_GROUP_ID, DEALER_GROUP_DEF_ID, DEALER_ID)
    values (locDealerGroupId, aDealerGroupDefinitionId, aDealerId);
  end;
  
procedure resolveInvalidDealerGroup(aDealerId in int, aDealerGroupDefinitionId in int)
  is
    locCount int;
  begin
 
   select count(*) into locCount from DSC_DEALER_GROUP where DEALER_GROUP_DEF_ID=aDealerGroupDefinitionId and DEALER_ID=aDealerId;
   
   if(locCount = 1) then
   dbms_output.put_line('delete record, ' || aDealerGroupDefinitionId || ', ' || aDealerId);
   delete DSC_DEALER_GROUP where DEALER_GROUP_DEF_ID=aDealerGroupDefinitionId and DEALER_ID=aDealerId;
   end if;
  
  end;
  
procedure assignDealerToDealerGroup(aDealerId in int, aDealerSalesTarget in int, aDealerGroupDefinition in int)
  is
  locMinSalesTarget int;
  locMaxSalesTarget int;
  
  begin
    select MIN_SALES_TARGET, MAX_SALES_TARGET into locMinSalesTarget, locMaxSalesTarget from DSC_DEALER_GROUP_DEF where DEALER_GROUP_DEF_ID = aDealerGroupDefinition;
   
    if(aDealerSalesTarget is null or aDealerSalesTarget = 0) then
     return;
    end if;
    if(aDealerSalesTarget >= locMinSalesTarget and aDealerSalesTarget <= locMaxSalesTarget) then
      createDealerGroupForDealer(aDealerId, aDealerGroupDefinition);
    else
        resolveInvalidDealerGroup(aDealerId, aDealerGroupDefinition);
    end if;
  end;

  begin
    fCurrentYear := 2011;
    fCompetitionId := 4;
    
    select DEALER_GROUP_DEF_ID bulk collect into f_dealer_group_definition_id from DSC_DEALER_GROUP_DEF where COMPETITION_ID = fCompetitionId;
    
    select d.DEALER_ID, coalesce(t1.ANNUAL_SALES_TARGET, t2.ANNUAL_SALES_TARGET) as ANNUAL_SALES_TARGET bulk collect into f_dealer_id,  f_dealer_sales_target
    from DSY_DEALER d 
         left outer join V_ESR_GS_DEALER_SALES_TARGET t1 on (d.EXTERNAL_DEALER_ID=t1.DEALER_ID and t1.YEAR = fCurrentYear and t1.ANNUAL_SALES_TARGET != 0) 
         left outer join V_ESR_GS_DEALER_SALES_TARGET t2 on (d.EXTERNAL_DEALER_ID=t2.DEALER_ID and t2.YEAR = fCurrentYear -1);
         
   for i in f_dealer_id.first .. f_dealer_id.last loop
    for j in f_dealer_group_definition_id.first .. f_dealer_group_definition_id.last loop
      assignDealerToDealerGroup(f_dealer_id(i), f_dealer_sales_target(i), f_dealer_group_definition_id(j));
    end loop;
   end loop;
  
   commit;
  end;