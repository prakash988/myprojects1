/**
 * Alter data objects
 * (c) 2009 Baader Computer, Roman Kunovsky
 */

declare
   locSql VARCHAR2(4000);
   locMaxPlanningSheetRelationId int;
   locNewSequenceValue int;
   locDifference int;
   locCurrentSequenceValue int;   

begin
  delete from DPL_PLANNING_SHEET_RELATION;

  insert into DPL_PLANNING_SHEET_RELATION (PLANNING_SHEET_RELATION_ID, PLANNING_SHEET_ID, COMPARED_PLANNING_SHEET_ID, IS_DEFAULT, CREATE_USER_ID, CHANGE_USER_ID)
  select PLANNING_SHEET_ID, PLANNING_SHEET_ID, COMPARABLE_PLANNING_SHEET_ID, 1, CREATE_USER_ID, CHANGE_USER_ID
  from DPL_PLANNING_SHEET
  where COMPARABLE_PLANNING_SHEET_ID is not null;


  select max(PLANNING_SHEET_RELATION_ID) into locMaxPlanningSheetRelationId from DPL_PLANNING_SHEET_RELATION;
  
  locNewSequenceValue := 1000000;
  if (locMaxPlanningSheetRelationId > locNewSequenceValue) then
      locNewSequenceValue := locMaxPlanningSheetRelationId; 
  end if;

  select S_DPL_PLANNING_SHEET_RELATION.nextval into locCurrentSequenceValue from dual;


  locDifference := locNewSequenceValue - locCurrentSequenceValue;
  if (locDifference > 0) then 

    locSql := 'ALTER SEQUENCE S_DPL_PLANNING_SHEET_RELATION INCREMENT BY ' || locDifference;
    EXECUTE IMMEDIATE locSql;

    select S_DPL_PLANNING_SHEET_RELATION.nextval into locCurrentSequenceValue from dual;
  
    locSql := 'ALTER SEQUENCE S_DPL_PLANNING_SHEET_RELATION INCREMENT BY 1';
    EXECUTE IMMEDIATE locSql;
			
    while (locCurrentSequenceValue < locNewSequenceValue) loop
      select S_DPL_PLANNING_SHEET_RELATION.nextval into locCurrentSequenceValue from dual;
    end loop;
  end if;

  commit;
end;
/

ALTER TABLE "DPL_PLANNING_SHEET" DROP CONSTRAINT "REL_DPL_PLANNING_SHEET_2";
/
drop index IDX_DPL_PLANNING_SHEET_2;
/
ALTER TABLE "DPL_PLANNING_SHEET" DROP COLUMN "COMPARABLE_PLANNING_SHEET_ID";
/


