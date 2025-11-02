
update DSC_SALESMAN_GROUP
set SALESMAN_GROUP_DEF_ID = 20012
where SALESMAN_GROUP_DEF_ID = 20011;

delete DSC_SALESMAN_GROUP_DEF
where SALESMAN_GROUP_DEF_ID = 20011;


update DSC_SALESMAN_GROUP_DEF 
set SALESMAN_GROUP_NAME = 'Händlergruppe 1: Jahresabsatzziel zwischen 0 und 99',
  MIN_SALES_TARGET = 0
where SALESMAN_GROUP_DEF_ID = 20012;

update DSC_SALESMAN_GROUP_DEF 
set SALESMAN_GROUP_NAME = 'Händlergruppe 2: Jahresabsatzziel zwischen 100 und 149'
where SALESMAN_GROUP_DEF_ID = 20013;

update DSC_SALESMAN_GROUP_DEF 
set SALESMAN_GROUP_NAME = 'Händlergruppe 3: Jahresabsatzziel zwischen 150 und 299'
where SALESMAN_GROUP_DEF_ID = 20014;

update DSC_SALESMAN_GROUP_DEF 
set SALESMAN_GROUP_NAME = 'Händlergruppe 4: Jahresabsatzziel zwischen 300 und 999'
where SALESMAN_GROUP_DEF_ID = 20015;

select *
from DSC_SALESMAN_GROUP_DEF;

commit;
