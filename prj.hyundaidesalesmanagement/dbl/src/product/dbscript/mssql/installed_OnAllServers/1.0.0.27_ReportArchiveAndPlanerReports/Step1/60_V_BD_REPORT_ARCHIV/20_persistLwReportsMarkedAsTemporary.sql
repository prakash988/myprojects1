/*
select * 
from DOKUMENT d
where d.ID_DOKUMENT in (select ID_DOKUMENT from REPORT_ARCHIV)
     and IST_TEMPORAL = 1
*/


begin tran

update DOKUMENT
set IST_TEMPORAL = 0
where ID_DOKUMENT in (select ID_DOKUMENT from REPORT_ARCHIV)
      and IST_TEMPORAL = 1

commit


