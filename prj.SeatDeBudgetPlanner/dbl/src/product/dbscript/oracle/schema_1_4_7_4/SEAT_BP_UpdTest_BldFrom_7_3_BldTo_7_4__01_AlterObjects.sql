/*
  Alter objects for test and development environment

  (c) 2011 Baader Computer, Roman Kunovsky
*/


/* TPL_DWH_VOLUME_FIGURE */
alter table TPL_DWH_VOLUME_FIGURE rename column DATA_SOURCE_TYPE to DATA_SOURCE_TYPE_OLD;
alter table TPL_DWH_VOLUME_FIGURE add ("DATA_SOURCE_TYPE" Char(2 ));
        
update TPL_DWH_VOLUME_FIGURE
set DATA_SOURCE_TYPE = DATA_SOURCE_TYPE_OLD;
commit;

alter table TPL_DWH_VOLUME_FIGURE modify ("DATA_SOURCE_TYPE" 
        CHECK (DATA_SOURCE_TYPE in ('AK', 'AE', 'WS', 'VA', 'PR')));
alter table TPL_DWH_VOLUME_FIGURE drop column DATA_SOURCE_TYPE_OLD;
