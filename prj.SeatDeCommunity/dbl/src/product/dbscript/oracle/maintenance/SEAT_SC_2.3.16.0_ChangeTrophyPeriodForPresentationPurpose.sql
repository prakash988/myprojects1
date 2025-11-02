/*
  This script updates trophy period in the trophy se group
  (c) 2011 Baader Computer, Jiri Pergl

original value


TROPHY_ID              SALE_EVALUATION_GROUP_ID TROPHY_EVALUATION_START_DATE TROPHY_EVALUATION_END_DATE 
---------------------- ------------------------ ------------------------- ------------------------- 
220                    1001                     01.08.11                  31.12.11                  
220                    1002                     01.08.11                  31.12.11                  
600                    1001                     01.07.11                  31.12.11                  
610                    1002                     01.07.11                  31.12.11  
               
*/


update DSC_TROPHY_SE_GROUP set TROPHY_EVALUATION_START_DATE = to_date('2011-11-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss') where TROPHY_ID=220 and SALE_EVALUATION_GROUP_ID in(1001,1002);
update DSC_TROPHY_SE_GROUP set TROPHY_EVALUATION_START_DATE = to_date('2011-09-01 00:00:00', 'yyyy-mm-dd hh24:mi:ss') where TROPHY_ID in(600, 610) and SALE_EVALUATION_GROUP_ID in(1001,1002);

commit;