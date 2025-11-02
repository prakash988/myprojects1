/*
  This script changing salesm type

  (c) 2013 Baader Computer, Jiri Pergl
*/


SET SERVEROUTPUT ON size 1000000;

declare

fExistGSActionDef int;
fGSActionDefId int;

cursor gsActionDefList is select * from SEAT_BP_TEST_SCHEMA.TPL_GS_ACTION_DEF;
subtype gsActionTypeDefType is SEAT_BP_TEST_SCHEMA.TPL_GS_ACTION_DEF%rowtype;


/*
  Indicates whether exists gs action def
*/

function existGSActionDefFn(aGSActionDefId IN int) return int 
  is 
  locCount int;

  begin
      select count(*) into locCount from SEAT_BP_SCHEMA.TPL_GS_ACTION_DEF where GS_ACTION_DEF_ID=aGSActionDefId;
      return locCount;
  end;

procedure createGSActionDef(aGSActionDefId IN int)
  is
    locGSActionTypeDef gsActionTypeDefType;
    begin
      select * into locGSActionTypeDef from SEAT_BP_TEST_SCHEMA.TPL_GS_ACTION_DEF where GS_ACTION_DEF_ID=aGSActionDefId;
      insert into SEAT_BP_SCHEMA.TPL_GS_ACTION_DEF (GS_ACTION_DEF_ID, GS_KIND, ACTION_NAME, ACTION_STATE, ACTION_START_DATE, ACTION_END_DATE, CREATE_DATE, CREATE_USER_ID, CHANGE_DATE, CHANGE_USER_ID, REPORT_GROUP, VALUE_CONTEXT_TYPE) 
      values (locGSActionTypeDef.GS_ACTION_DEF_ID, locGSActionTypeDef.GS_KIND, locGSActionTypeDef.ACTION_NAME, locGSActionTypeDef.ACTION_STATE, locGSActionTypeDef.ACTION_START_DATE, locGSActionTypeDef.ACTION_END_DATE, locGSActionTypeDef.CREATE_DATE, locGSActionTypeDef.CREATE_USER_ID, locGSActionTypeDef.CHANGE_DATE, locGSActionTypeDef.CHANGE_USER_ID, locGSActionTypeDef.REPORT_GROUP, locGSActionTypeDef.VALUE_CONTEXT_TYPE); 
    end;

begin
  for gsActionDefRec in gsActionDefList loop
  
    fGSActionDefId := gsActionDefRec.GS_ACTION_DEF_ID;
    fExistGSActionDef := existGSActionDefFn(fGSActionDefId);
   
    if(fExistGSActionDef != 1) then
    dbms_output.put_line('Create record for GSActionId' || fGSActionDefId);
      createGSActionDef(fGSActionDefId);
    end if;
    
  end loop;

  commit;
end;