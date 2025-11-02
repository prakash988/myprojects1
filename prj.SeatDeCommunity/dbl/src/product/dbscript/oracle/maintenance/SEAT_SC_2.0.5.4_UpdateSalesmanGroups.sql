/*
  Updating of salesman dealer groups

  (c) 2010 Baader Computer, Roman Kunovsky
*/

SET SERVEROUTPUT ON size 1000000;

declare
  locSalesmanId int;
  locResult int;
  locNewSalesmanGroupId int;

  cursor salesmanCursor is
    select s.SALESMAN_ID, s.SALESMAN_TYPE, coalesce((select dst.ANNUAL_SALES_TARGET from V_ESR_GS_DEALER_SALES_TARGET dst where dst.DEALER_ID = d.EXTERNAL_DEALER_ID and dst.YEAR = 2011), 
         (select dst.ANNUAL_SALES_TARGET from V_ESR_GS_DEALER_SALES_TARGET dst where dst.DEALER_ID = d.EXTERNAL_DEALER_ID and dst.YEAR = 2010)) as ANNUAL_SALES_TARGET
    from DSY_SALESMAN s
         join DSY_DEALER d on (s.DEALER_ID = d.DEALER_ID);

  cursor salesmanGroupDefinitionCursor(aSalesmanId IN int) is
    select sgd.SALESMAN_GROUP_DEF_ID, sgd.SALESMAN_GROUP_NAME, sgd.SALESMAN_TYPE, sgd.MIN_SALES_TARGET, sgd.MAX_SALES_TARGET, seg.SALE_EVALUATION_TYPE, sg.SALESMAN_GROUP_ID 
    from DSC_SALESMAN_GROUP_DEF sgd
         join DSC_SALE_EVALUATION_GROUP seg on (seg.SALE_EVALUATION_GROUP_ID = sgd.SALE_EVALUATION_GROUP_ID)
         left outer join DSC_SALESMAN_GROUP sg on (sg.SALESMAN_GROUP_DEF_ID = sgd.SALESMAN_GROUP_DEF_ID  and sg.SALESMAN_ID = aSalesmanId);
         
  function resolveIsSalesmanGroupValid(aSalesmanType IN varchar2, 
        aGroupSalesmanType IN varchar2, 
        aSalesmanAnnualSalesTarget IN int, 
        aMinSalesTarget IN int, 
        aMaxSalesTarget IN int) return int is
   begin
			if ((aMinSalesTarget is not null) and (aMaxSalesTarget is not null)) then 
				
				if (aSalesmanAnnualSalesTarget is null) then 
          if (aMinSalesTarget = 0) then
					  return 1;
          else
					  return 0;
          end if;  
				end if;
				
				if (aSalesmanAnnualSalesTarget < aMinSalesTarget) then 
					return 0;
				end if;
				
				if (aSalesmanAnnualSalesTarget > aMaxSalesTarget) then 
					return 0;
				end if;
			end if;
			
			if (aSalesmanType <> aGroupSalesmanType) then 
				if (aGroupSalesmanType is not null) then
					return 0;
				end if;
			end if;
     
      return 1;			
   end; 
         
         
begin
  
  for locSalesmanRec in salesmanCursor loop
    locSalesmanId := locSalesmanRec.SALESMAN_ID;

    for locSalesmanGroupDefinitionRec in salesmanGroupDefinitionCursor(locSalesmanId) loop
    
      locResult := resolveIsSalesmanGroupValid(locSalesmanRec.SALESMAN_TYPE, 
        locSalesmanGroupDefinitionRec.SALESMAN_TYPE, 
        locSalesmanRec.ANNUAL_SALES_TARGET,
        locSalesmanGroupDefinitionRec.MIN_SALES_TARGET,
        locSalesmanGroupDefinitionRec.MAX_SALES_TARGET);
        
      if (locResult = 1) then
       dbms_output.put_line(locSalesmanId || ' : valid for group: ' || locSalesmanGroupDefinitionRec.SALESMAN_GROUP_NAME || ' annual sales target: ' || locSalesmanRec.ANNUAL_SALES_TARGET);
       
       if (locSalesmanGroupDefinitionRec.SALESMAN_GROUP_ID is null) then
          dbms_output.put_line('---> inserted');
          select S_DSC_SALESMAN_GROUP.nextval into locNewSalesmanGroupId from dual;
       
          insert into DSC_SALESMAN_GROUP (
            SALESMAN_GROUP_ID,
            SALESMAN_GROUP_DEF_ID,
            SALESMAN_ID
          )
          values (
            locNewSalesmanGroupId,
            locSalesmanGroupDefinitionRec.SALESMAN_GROUP_DEF_ID,
            locSalesmanId
          );
       end if; 
       
      else
       dbms_output.put_line(locSalesmanId || ' : invalid for group: ' || locSalesmanGroupDefinitionRec.SALESMAN_GROUP_NAME);
       
       if (locSalesmanGroupDefinitionRec.SALESMAN_GROUP_ID is not null) then
          dbms_output.put_line('---> deleted');
          delete from DSC_SALESMAN_GROUP where SALESMAN_GROUP_ID = locSalesmanGroupDefinitionRec.SALESMAN_GROUP_ID;
       end if; 
      end if;
    
    end loop;
        
  end loop;

  commit;
end;
/

select s.SALESMAN_ID, count(sg.SALESMAN_GROUP_ID)
from DSY_SALESMAN s
     left outer join DSC_SALESMAN_GROUP sg on (s.SALESMAN_ID = sg.SALESMAN_ID) 
group by s.SALESMAN_ID
having count(sg.SALESMAN_GROUP_ID) <> 3;
/

