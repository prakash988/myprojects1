/*
select count(*)
from DCA_CAR c
where not exists (select 1 from V_ESR_DWH_CAR edc where edc.COMMISSION_NUMBER = c.COMMISSION_NUMBER and edc.COMMISSION_YEAR = c.COMMISSION_YEAR);
*/

update DCA_CAR
set PLANNED_CUST_DEL_DATE_VH_ID = null, PLANNED_STOCK_ARRIVAL_VH_ID = null, PLANNED_TP_ARRIVAL_DATE_VH_ID = null, PLANNED_TP_DEPARTURE_VH_ID = null, 
    CORR_ACT_STOCK_ARRI_DATE_VH_ID = null, CORR_ACT_TP_ARRIVAL_DATE_VH_ID = null, CORR_ACT_TP_DEPART_DATE_VH_ID = null
where not exists (select 1 from V_ESR_DWH_CAR edc where edc.COMMISSION_NUMBER = DCA_CAR.COMMISSION_NUMBER and edc.COMMISSION_YEAR = DCA_CAR.COMMISSION_YEAR);

delete from DCA_CAR_VALUE_HISTORY
where CAR_ID in (select c.CAR_ID
from DCA_CAR c
where not exists (select 1 from V_ESR_DWH_CAR edc where edc.COMMISSION_NUMBER = c.COMMISSION_NUMBER and edc.COMMISSION_YEAR = c.COMMISSION_YEAR));

commit;

delete from DCA_CAR_EQUIPMENT
where CAR_ID in (select c.CAR_ID
from DCA_CAR c
where not exists (select 1 from V_ESR_DWH_CAR edc where edc.COMMISSION_NUMBER = c.COMMISSION_NUMBER and edc.COMMISSION_YEAR = c.COMMISSION_YEAR));

delete from DCA_CAR_NADIN_ACTION
where CAR_ID in (select c.CAR_ID
from DCA_CAR c
where not exists (select 1 from V_ESR_DWH_CAR edc where edc.COMMISSION_NUMBER = c.COMMISSION_NUMBER and edc.COMMISSION_YEAR = c.COMMISSION_YEAR));

commit; 

delete from DCA_CAR_PLANNING_PARAMETER
where CAR_ID in (select c.CAR_ID
from DCA_CAR c
where not exists (select 1 from V_ESR_DWH_CAR edc where edc.COMMISSION_NUMBER = c.COMMISSION_NUMBER and edc.COMMISSION_YEAR = c.COMMISSION_YEAR));

commit;

delete from DCA_CAR_SELECTION_TRN
where CAR_ID in (select c.CAR_ID
from DCA_CAR c
where not exists (select 1 from V_ESR_DWH_CAR edc where edc.COMMISSION_NUMBER = c.COMMISSION_NUMBER and edc.COMMISSION_YEAR = c.COMMISSION_YEAR));

delete from DPL_PBV_PS_CAR
where CAR_ID in (select c.CAR_ID
from DCA_CAR c
where not exists (select 1 from V_ESR_DWH_CAR edc where edc.COMMISSION_NUMBER = c.COMMISSION_NUMBER and edc.COMMISSION_YEAR = c.COMMISSION_YEAR));

commit;

update ECA_EXTERNAL_CAR
set LAST_EXTERNAL_CAR_IMPORT_ID = null
where CAR_ID in (select c.CAR_ID
from DCA_CAR c
where not exists (select 1 from V_ESR_DWH_CAR edc where edc.COMMISSION_NUMBER = c.COMMISSION_NUMBER and edc.COMMISSION_YEAR = c.COMMISSION_YEAR));


delete from ECA_EXTERNAL_CAR_LOG
where EXTERNAL_CAR_ID in (select ec.EXTERNAL_CAR_ID
from DCA_CAR c
     join ECA_EXTERNAL_CAR ec on (ec.CAR_ID = c.CAR_ID)
where not exists (select 1 from V_ESR_DWH_CAR edc where edc.COMMISSION_NUMBER = c.COMMISSION_NUMBER and edc.COMMISSION_YEAR = c.COMMISSION_YEAR));

delete from ECA_EXTERNAL_CAR
where CAR_ID in (select c.CAR_ID
from DCA_CAR c
where not exists (select 1 from V_ESR_DWH_CAR edc where edc.COMMISSION_NUMBER = c.COMMISSION_NUMBER and edc.COMMISSION_YEAR = c.COMMISSION_YEAR));

delete from DCA_CAR
where CAR_ID in (select c.CAR_ID
from DCA_CAR c
where not exists (select 1 from V_ESR_DWH_CAR edc where edc.COMMISSION_NUMBER = c.COMMISSION_NUMBER and edc.COMMISSION_YEAR = c.COMMISSION_YEAR));

commit;
