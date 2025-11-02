/*
  This script generates new database objects

  (c) 2012 Baader Computer, Jiri Pergl
*/

    
create or replace force view "V_SC_CLUB_2012_REPORT" as
  select d.DEALER_NUMBER,
    d.DEALER_NAME,
    extd.STREET,
    d.CITY,
    d.ZIP,
    distr.DISTRICT_NAME,
    reg.REGION_NAME,
    extd.DEALER_GROUP_ID,
    extdst.ANNUAL_SALES_TARGET,
    extd.IS_A_DEALER,
    u.USER_ID,
    u.PORTAL_USER_ID,
    u.LAST_NAME,
    u.FIRST_NAME,
    u.EMAIL,
    s.SEAT_NUMBER,
    s.SEAT_BANK_NUMBER,
    s.CREATE_DATE as REGISTRATION_DATE,
    sgrp.SALESMAN_GROUP_NAME,
    coalesce(sp.SALESMAN_TYPE, s.SALESMAN_TYPE)   as SALESMAN_TYPE,
    coalesce(sp.CANCELED, 0)                      as CANCELED,
    coalesce(sales.SALES_COUNT, 0)                as SALES_COUNT,
    coalesce(sales.SALES_POINTS, 0)               as SALES_POINTS,
    coalesce(trophy.POINTS, 0)                    as TROPHY_POINTS,
    (coalesce(sales.SALES_POINTS, 0) + coalesce(trophy.POINTS, 0)) as TOTAL_POINTS
       
  from DSY_SALESMAN s
       join DSY_USER u on (u.USER_ID = s.SALESMAN_ID)
       join DSY_DEALER d on (d.DEALER_ID = s.DEALER_ID)
       join DSY_DISTRICT distr on (d.district_id = distr.district_id)
       join DSY_REGION reg on (reg.REGION_ID = distr.REGION_ID)
       left outer join V_ESR_GS_DEALER extd on (extd.DEALER_ID = d.EXTERNAL_DEALER_ID)
       left outer join V_ESR_GS_DEALER_SALES_TARGET extdst on ((extd.DEALER_ID = extdst.DEALER_ID) and (extdst.YEAR    = 2011))
       
       left outer join DSC_SALESMAN_PARTICIPATION sp on (s.SALESMAN_ID = sp.SALESMAN_ID and sp.COMPETITION_ID = 7)
       
       left outer join (
         select sg.SALESMAN_ID, sgd.SALESMAN_GROUP_NAME
         from DSC_SALESMAN_GROUP sg
              join DSC_SALESMAN_GROUP_DEF sgd on (sgd.SALESMAN_GROUP_DEF_ID = sg.SALESMAN_GROUP_DEF_ID)
              join DSC_SALE_EVALUATION_GROUP seg on (seg.SALE_EVALUATION_GROUP_ID = sgd.SALE_EVALUATION_GROUP_ID)
         where seg.COMPETITION_ID = 7 
       ) sgrp on (sgrp.SALESMAN_ID = s.SALESMAN_ID)
       
       left outer join (
         select sr.SALESMAN_ID, se.SALE_EVALUATION_GROUP_ID, count(se.SALE_EVALUATION_ID) as SALES_COUNT, sum(se.POINTS) as SALES_POINTS
         from DSC_SALE_REGISTRATION sr 
              join DSC_SALE_EVALUATION se on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
              join DSC_SALE_EVALUATION_GROUP seg on (seg.SALE_EVALUATION_GROUP_ID = se.SALE_EVALUATION_GROUP_ID)
         where seg.COMPETITION_ID = 7 
         group by sr.SALESMAN_ID, se.SALE_EVALUATION_GROUP_ID     
       ) sales on (sales.SALESMAN_ID = s.SALESMAN_ID)  
       
       left outer join (
         select te.SALESMAN_ID, tseg.SALE_EVALUATION_GROUP_ID, sum(te.POINTS) as POINTS
         from DSC_TROPHY_SE_GROUP tseg
              join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
         group by te.SALESMAN_ID, tseg.SALE_EVALUATION_GROUP_ID
       ) trophy on (trophy.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy.SALESMAN_ID = s.SALESMAN_ID)

  where coalesce(sp.ACTIVE, 1) = 1    
  order by u.LAST_NAME,
    u.FIRST_NAME;
   
