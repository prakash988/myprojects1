/*
  Alter objects

  (c) 2011 Baader Computer, Roman Kunovsky
*/


/* DPL_PLANNING_SHEET */
alter table DPL_PLANNING_SHEET rename column DATA_SOURCE_TYPE to DATA_SOURCE_TYPE_OLD;
alter table DPL_PLANNING_SHEET add ("DATA_SOURCE_TYPE" Char(2 ));
        
update DPL_PLANNING_SHEET
set DATA_SOURCE_TYPE = DATA_SOURCE_TYPE_OLD;
commit;

alter table DPL_PLANNING_SHEET modify ("DATA_SOURCE_TYPE" NOT NULL
        CHECK (DATA_SOURCE_TYPE in ('AK', 'AE', 'WS', 'VA', 'PR')));
alter table DPL_PLANNING_SHEET drop column DATA_SOURCE_TYPE_OLD;


/* LCU_CC_CONTEXT */
alter table LCU_CC_CONTEXT rename column DATA_SOURCE_TYPE to DATA_SOURCE_TYPE_OLD;
alter table LCU_CC_CONTEXT add ("DATA_SOURCE_TYPE" Char(2 ));
        
update LCU_CC_CONTEXT
set DATA_SOURCE_TYPE = DATA_SOURCE_TYPE_OLD;
commit;

alter table LCU_CC_CONTEXT modify ("DATA_SOURCE_TYPE" 
        CHECK (DATA_SOURCE_TYPE in ('AK', 'AE', 'WS', 'VA', 'PR')));
alter table LCU_CC_CONTEXT drop column DATA_SOURCE_TYPE_OLD;


/* LCA_CAR_MODEL_CONTEXT */
alter table LCA_CAR_MODEL_CONTEXT rename column DATA_SOURCE_TYPE to DATA_SOURCE_TYPE_OLD;
alter table LCA_CAR_MODEL_CONTEXT add ("DATA_SOURCE_TYPE" Char(2 ));
        
update LCA_CAR_MODEL_CONTEXT
set DATA_SOURCE_TYPE = DATA_SOURCE_TYPE_OLD;
commit;

alter table LCA_CAR_MODEL_CONTEXT modify ("DATA_SOURCE_TYPE" 
        CHECK (DATA_SOURCE_TYPE in ('AK', 'AE', 'WS', 'VA', 'PR')));
alter table LCA_CAR_MODEL_CONTEXT drop column DATA_SOURCE_TYPE_OLD;


/* DPL_SS_ASSISTENT_ACTION */
alter table DPL_SS_ASSISTENT_ACTION rename column DATA_SOURCE_TYPE to DATA_SOURCE_TYPE_OLD;  
alter table DPL_SS_ASSISTENT_ACTION add ("DATA_SOURCE_TYPE" Char(2 ));
        
update DPL_SS_ASSISTENT_ACTION
set DATA_SOURCE_TYPE = DATA_SOURCE_TYPE_OLD;
commit;

alter table DPL_SS_ASSISTENT_ACTION modify ("DATA_SOURCE_TYPE" 
        CHECK (DATA_SOURCE_TYPE in ('AK', 'AE', 'WS', 'VA', 'PR')));
alter table DPL_SS_ASSISTENT_ACTION drop column DATA_SOURCE_TYPE_OLD;

