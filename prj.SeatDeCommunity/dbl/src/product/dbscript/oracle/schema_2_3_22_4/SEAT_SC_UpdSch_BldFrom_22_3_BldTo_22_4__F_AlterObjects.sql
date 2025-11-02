/*
  This script generates new database objects
  (c) 2012 Baader Computer, Jiri Pergl
*/

create or replace force view "V_SC_SUMMER_SPRINT_2012_REPORT"
as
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
   (coalesce(sales.SALES_POINTS, 0) + coalesce(trophy.POINTS, 0)) as TOTAL_POINTS,
   (coalesce(trophy100_sales.SALES_COUNT, trophy101_sales.SALES_COUNT, 0)) as TROPHY10_SALES_COUNT,
   (coalesce(trophy100_points.TROPHY_POINTS, trophy101_points.TROPHY_POINTS, 0)) as TROPHY10_POINTS,
   (coalesce(trophy110_sales.SALES_COUNT, trophy111_sales.SALES_COUNT, 0)) as TROPHY11_SALES_COUNT,
   (coalesce(trophy110_points.TROPHY_POINTS, trophy111_points.TROPHY_POINTS, 0)) as TROPHY11_POINTS,
   (coalesce(trophy120_sales.SALES_COUNT, trophy121_sales.SALES_COUNT, 0)) as TROPHY12_SALES_COUNT,
   (coalesce(trophy120_points.TROPHY_POINTS, trophy121_points.TROPHY_POINTS, 0)) as TROPHY12_POINTS,
    coalesce(trophy130_sales.SALES_COUNT, 0)                    as TROPHY13_SALES_COUNT,
    coalesce(trophy130_points.TROPHY_LOTTERY_TICKETS, 0)        as TROPHY13_LOTTERY_TICKETS,
    coalesce(trophy140_sales.SALES_COUNT, 0)                   as TROPHY14_SALES_COUNT,
    coalesce(trophy140_points.TROPHY_LOTTERY_TICKETS, 0)        as TROPHY14_LOTTERY_TICKETS,
   (coalesce(trophy150_sales.SALES_COUNT, trophy160_sales.SALES_COUNT, 0)) as TROPHY15_SALES_COUNT,
   (coalesce(trophy150_points.TROPHY_LOTTERY_TICKETS, trophy160_points.TROPHY_LOTTERY_TICKETS, 0)) as TROPHY15_LOTTERY_TICKETS
    
  from DSY_SALESMAN s
       join DSY_USER u on (u.USER_ID = s.SALESMAN_ID)
       join DSY_DEALER d on (d.DEALER_ID = s.DEALER_ID)
       join DSY_DISTRICT distr on (d.district_id = distr.district_id)
       join DSY_REGION reg on (reg.REGION_ID = distr.REGION_ID)
       left outer join V_ESR_GS_DEALER extd on (extd.DEALER_ID = d.EXTERNAL_DEALER_ID)
       left outer join V_ESR_GS_DEALER_SALES_TARGET extdst on ((extd.DEALER_ID = extdst.DEALER_ID) and (extdst.YEAR = 2012))

       left outer join DSC_SALESMAN_PARTICIPATION sp on (s.SALESMAN_ID = sp.SALESMAN_ID and sp.COMPETITION_ID = 8)     
       
       left outer join (
         select sg.SALESMAN_ID, sgd.SALESMAN_GROUP_NAME
         from DSC_SALESMAN_GROUP sg
              join DSC_SALESMAN_GROUP_DEF sgd on (sgd.SALESMAN_GROUP_DEF_ID = sg.SALESMAN_GROUP_DEF_ID)
              join DSC_SALE_EVALUATION_GROUP seg on (seg.SALE_EVALUATION_GROUP_ID = sgd.SALE_EVALUATION_GROUP_ID)
         where seg.COMPETITION_ID = 8 
       ) sgrp on (sgrp.SALESMAN_ID = s.SALESMAN_ID)
       
       left outer join (
         select sr.SALESMAN_ID, se.SALE_EVALUATION_GROUP_ID, count(se.SALE_EVALUATION_ID) as SALES_COUNT, sum(se.POINTS) as SALES_POINTS
         from DSC_SALE_REGISTRATION sr 
              join DSC_SALE_EVALUATION se on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
              join DSC_SALE_EVALUATION_GROUP seg on (seg.SALE_EVALUATION_GROUP_ID = se.SALE_EVALUATION_GROUP_ID)
         where seg.COMPETITION_ID = 8 
         group by sr.SALESMAN_ID, se.SALE_EVALUATION_GROUP_ID     
       ) sales on (sales.SALESMAN_ID = s.SALESMAN_ID)  
       
       left outer join (
         select te.SALESMAN_ID, tseg.SALE_EVALUATION_GROUP_ID, sum(te.POINTS) as POINTS
         from DSC_TROPHY_SE_GROUP tseg
              join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
         group by te.SALESMAN_ID, tseg.SALE_EVALUATION_GROUP_ID
       ) trophy on (trophy.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy.SALESMAN_ID = s.SALESMAN_ID)
       
       /* TROPHY 1000 */
       left outer join (
         select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
         from DSC_TROPHY_SE_GROUP tseg
              join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
              left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
              left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
              left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
         group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
       ) trophy100_sales on (trophy100_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy100_sales.SALESMAN_ID = s.SALESMAN_ID and trophy100_sales.TROPHY_ID = 1000)
       
       left outer join (
         select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS
         from DSC_TROPHY_SE_GROUP tseg
              join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
              left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
         group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
       ) trophy100_points on (trophy100_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy100_points.SALESMAN_ID = s.SALESMAN_ID and trophy100_points.TROPHY_ID = 1000)
    
      /* TROPHY 1010 */
      left outer join (
         select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
         from DSC_TROPHY_SE_GROUP tseg
              join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
              left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
              left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
              left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
         group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
       ) trophy101_sales on (trophy101_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy101_sales.SALESMAN_ID = s.SALESMAN_ID and trophy101_sales.TROPHY_ID = 1010)
       
       left outer join (
         select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS
         from DSC_TROPHY_SE_GROUP tseg
              join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
              left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
         group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
       ) trophy101_points on (trophy101_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy101_points.SALESMAN_ID = s.SALESMAN_ID and trophy101_points.TROPHY_ID = 1010)
    
     /* TROPHY 1100 */
      left outer join (
         select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
         from DSC_TROPHY_SE_GROUP tseg
              join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
              left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
              left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
              left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
         group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
       ) trophy110_sales on (trophy110_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy110_sales.SALESMAN_ID = s.SALESMAN_ID and trophy110_sales.TROPHY_ID = 1100)
       
       left outer join (
         select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS
         from DSC_TROPHY_SE_GROUP tseg
              join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
              left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
         group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
       ) trophy110_points on (trophy110_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy110_points.SALESMAN_ID = s.SALESMAN_ID and trophy110_points.TROPHY_ID = 1100)
    
       /* TROPHY 1110 */
      left outer join (
         select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
         from DSC_TROPHY_SE_GROUP tseg
              join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
              left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
              left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
              left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
         group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
       ) trophy111_sales on (trophy111_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy111_sales.SALESMAN_ID = s.SALESMAN_ID and trophy111_sales.TROPHY_ID = 1110)
       
       left outer join (
         select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS
         from DSC_TROPHY_SE_GROUP tseg
              join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
              left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
         group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
       ) trophy111_points on (trophy111_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy111_points.SALESMAN_ID = s.SALESMAN_ID and trophy111_points.TROPHY_ID = 1110)
   
    /* TROPHY 1200 */
      left outer join (
         select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
         from DSC_TROPHY_SE_GROUP tseg
              join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
              left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
              left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
              left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
         group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
       ) trophy120_sales on (trophy120_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy120_sales.SALESMAN_ID = s.SALESMAN_ID and trophy120_sales.TROPHY_ID = 1200)
       
       left outer join (
         select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS
         from DSC_TROPHY_SE_GROUP tseg
              join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
              left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
         group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
       ) trophy120_points on (trophy120_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy120_points.SALESMAN_ID = s.SALESMAN_ID and trophy120_points.TROPHY_ID = 1200)
    
       /* TROPHY 1210 */
      left outer join (
         select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
         from DSC_TROPHY_SE_GROUP tseg
              join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
              left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
              left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
              left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
         group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
       ) trophy121_sales on (trophy121_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy121_sales.SALESMAN_ID = s.SALESMAN_ID and trophy121_sales.TROPHY_ID = 1210)
       
       left outer join (
         select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS
         from DSC_TROPHY_SE_GROUP tseg
              join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
              left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
         group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
       ) trophy121_points on (trophy121_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy121_points.SALESMAN_ID = s.SALESMAN_ID and trophy121_points.TROPHY_ID = 1210)
   
       /* TROPHY 1300 */
       left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
             left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
      ) trophy130_sales on (trophy130_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy130_sales.SALESMAN_ID = s.SALESMAN_ID and trophy130_sales.TROPHY_ID = 1300) 
       
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS, sum(te.LOTTERY_TICKETS) as TROPHY_LOTTERY_TICKETS
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
      ) trophy130_points on (trophy130_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy130_points.SALESMAN_ID = s.SALESMAN_ID and trophy130_points.TROPHY_ID = 1300)
    
     /* TROPHY 1400 */
       left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
             left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
      ) trophy140_sales on (trophy140_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy140_sales.SALESMAN_ID = s.SALESMAN_ID and trophy140_sales.TROPHY_ID = 1400) 
       
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS, sum(te.LOTTERY_TICKETS) as TROPHY_LOTTERY_TICKETS
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
      ) trophy140_points on (trophy140_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy140_points.SALESMAN_ID = s.SALESMAN_ID and trophy140_points.TROPHY_ID = 1400)
   
     /* TROPHY 1500 */
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
             left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
      ) trophy150_sales on (trophy150_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy150_sales.SALESMAN_ID = s.SALESMAN_ID and trophy150_sales.TROPHY_ID = 1500) 
       
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS, sum(te.LOTTERY_TICKETS) as TROPHY_LOTTERY_TICKETS
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
      ) trophy150_points on (trophy150_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy150_points.SALESMAN_ID = s.SALESMAN_ID and trophy150_points.TROPHY_ID = 1500)
    
     /* TROPHY 1600 */
       left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
             left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
      ) trophy160_sales on (trophy160_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy160_sales.SALESMAN_ID = s.SALESMAN_ID and trophy160_sales.TROPHY_ID = 1600) 
       
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS, sum(te.LOTTERY_TICKETS) as TROPHY_LOTTERY_TICKETS
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
      ) trophy160_points on (trophy160_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy160_points.SALESMAN_ID = s.SALESMAN_ID and trophy160_points.TROPHY_ID = 1600)
      
  where coalesce(sp.ACTIVE, 1) = 1    
  order by u.LAST_NAME,
    u.FIRST_NAME;
