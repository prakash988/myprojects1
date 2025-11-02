/*
  This script generates new database objects

  (c) 2012 Baader Computer, Jiri Pergl
*/

create or replace force view "V_SC_CLUB_2011_REPORT"
as
  select d.DEALER_NUMBER,
    d.DEALER_NAME,
    extd.STREET,
    d.CITY,
    d.ZIP,
    distr.DISTRICT_NAME,
    extd.DEALER_GROUP_ID,
    extdst.ANNUAL_SALES_TARGET,
    u.USER_ID,
    u.PORTAL_USER_ID,
    u.LAST_NAME,
    u.FIRST_NAME,
    u.EMAIL,
    s.SEAT_NUMBER,
    s.SEAT_BANK_NUMBER,
    s.CREATE_DATE as REGISTRATION_DATE,
    coalesce(sp.SALESMAN_TYPE, s.SALESMAN_TYPE)   as SALESMAN_TYPE,
    coalesce(sales.SALES_COUNT, 0)                as SALES_COUNT,
    coalesce(sales.SALES_POINTS, 0)               as SALES_POINTS,
    coalesce(trophy.POINTS, 0)                    as TROPHY_POINTS,
    (coalesce(sales.SALES_POINTS, 0) + coalesce(trophy.POINTS, 0)) as TOTAL_POINTS,
    trophy1_sales.SALES_COUNT                     as TROPHY1_SALES_COUNT,
    trophy1_points.TROPHY_POINTS                  as TROPHY1_POINTS,
    trophy1_points.TROPHY_BONUS                   as TROPHY1_BONUS,
    trophy2_sales.SALES_COUNT                     as TROPHY2_SALES_COUNT,
    trophy2_points.TROPHY_POINTS                  as TROPHY2_POINTS,
    trophy2_points.TROPHY_BONUS                   as TROPHY2_BONUS,
    trophy22_sales.SALES_COUNT                    as TROPHY22_SALES_COUNT,
    trophy22_points.TROPHY_POINTS                 as TROPHY22_POINTS,
    trophy22_points.TROPHY_BONUS                  as TROPHY22_BONUS,
    trophy3_sales.SALES_COUNT                     as TROPHY3_SALES_COUNT,
    trophy3_points.TROPHY_POINTS                  as TROPHY3_POINTS,
    trophy3_points.TROPHY_BONUS                   as TROPHY3_BONUS,
    trophy51_sales.SALES_COUNT                    as TROPHY51_SALES_COUNT,
    trophy51_points.TROPHY_POINTS                 as TROPHY51_POINTS,
    trophy51_points.TROPHY_BONUS                  as TROPHY51_BONUS,
    trophy52_sales.SALES_COUNT                    as TROPHY52_SALES_COUNT,
    trophy52_points.TROPHY_POINTS                 as TROPHY52_POINTS,
    trophy52_points.TROPHY_BONUS                  as TROPHY52_BONUS,
    trophy60_sales.SALES_COUNT                    as TROPHY60_SALES_COUNT,
    trophy60_points.TROPHY_POINTS                 as TROPHY60_POINTS,
    trophy60_points.TROPHY_BONUS                  as TROPHY60_BONUS,
    trophy61_sales.SALES_COUNT                    as TROPHY61_SALES_COUNT,
    trophy61_points.TROPHY_POINTS                 as TROPHY61_POINTS,
    trophy61_points.TROPHY_BONUS                  as TROPHY61_BONUS,
    trophy70_sales.SALES_COUNT                    as TROPHY70_SALES_COUNT,
    trophy70_points.TROPHY_POINTS                 as TROPHY70_POINTS,
    trophy70_points.TROPHY_BONUS                  as TROPHY70_BONUS,
    trophy80_sales.SALES_COUNT                    as TROPHY80_SALES_COUNT,
    trophy80_points.TROPHY_POINTS                 as TROPHY80_POINTS,
    trophy80_points.TROPHY_BONUS                  as TROPHY80_BONUS,
    trophy90_sales.SALES_COUNT                    as TROPHY90_SALES_COUNT,
    trophy90_points.TROPHY_LOTTERY_TICKETS        as TROPHY90_LOTTERY_TICKETS
    
  from DSY_SALESMAN s
       join DSY_USER u on (u.USER_ID = s.SALESMAN_ID)
       join DSY_DEALER d on (d.DEALER_ID = s.DEALER_ID)
       join DSY_DISTRICT distr on (d.district_id = distr.district_id)
       left outer join V_ESR_GS_DEALER extd on (extd.DEALER_ID = d.EXTERNAL_DEALER_ID)
       left outer join V_ESR_GS_DEALER_SALES_TARGET extdst on ((extd.DEALER_ID = extdst.DEALER_ID) and (extdst.YEAR    = 2010))

       left outer join DSC_SALESMAN_PARTICIPATION sp on (s.SALESMAN_ID = sp.SALESMAN_ID and sp.COMPETITION_ID = 1)     
       
       left outer join (
         select sr.SALESMAN_ID, se.SALE_EVALUATION_GROUP_ID, count(se.SALE_EVALUATION_ID) as SALES_COUNT, sum(se.POINTS) as SALES_POINTS
         from DSC_SALE_REGISTRATION sr 
              join DSC_SALE_EVALUATION se on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
              join DSC_SALE_EVALUATION_GROUP seg on (seg.SALE_EVALUATION_GROUP_ID = se.SALE_EVALUATION_GROUP_ID)
         where seg.COMPETITION_ID = 1 
         group by sr.SALESMAN_ID, se.SALE_EVALUATION_GROUP_ID     
       ) sales on (sales.SALESMAN_ID = s.SALESMAN_ID)  
       
       left outer join (
         select te.SALESMAN_ID, tseg.SALE_EVALUATION_GROUP_ID, sum(te.POINTS) as POINTS
         from DSC_TROPHY_SE_GROUP tseg
              join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
         group by te.SALESMAN_ID, tseg.SALE_EVALUATION_GROUP_ID
       ) trophy on (trophy.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy.SALESMAN_ID = s.SALESMAN_ID)
       
       /* TROPHY 100 */
       left outer join (
         select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
         from DSC_TROPHY_SE_GROUP tseg
              join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
              left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
              left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
              left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
         group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
       ) trophy1_sales on (trophy1_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy1_sales.SALESMAN_ID = s.SALESMAN_ID and trophy1_sales.TROPHY_ID = 100)
       
       left outer join (
         select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS
         from DSC_TROPHY_SE_GROUP tseg
              join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
              left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
         group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
       ) trophy1_points on (trophy1_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy1_points.SALESMAN_ID = s.SALESMAN_ID and trophy1_points.TROPHY_ID = 100)
    
      /* TROPHY 200 */
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
             left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
      ) trophy2_sales on (trophy2_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy2_sales.SALESMAN_ID = s.SALESMAN_ID and trophy2_sales.TROPHY_ID = 200)
      
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
      ) trophy2_points on (trophy2_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy2_points.SALESMAN_ID = s.SALESMAN_ID and trophy2_points.TROPHY_ID = 200)
  
      /* TROPHY 220 */
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
             left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
      ) trophy22_sales on (trophy22_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy22_sales.SALESMAN_ID = s.SALESMAN_ID and trophy22_sales.TROPHY_ID = 220)
      
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
      ) trophy22_points on (trophy22_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy22_points.SALESMAN_ID = s.SALESMAN_ID and trophy22_points.TROPHY_ID = 220)
      
      /* TROPHY 300 */
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
             left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
      ) trophy3_sales on (trophy3_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy3_sales.SALESMAN_ID = s.SALESMAN_ID and trophy3_sales.TROPHY_ID = 300)
    
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
      ) trophy3_points on (trophy3_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy3_points.SALESMAN_ID = s.SALESMAN_ID and trophy3_points.TROPHY_ID = 300)
    
      /* TROPHY 510 */
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
             left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
      ) trophy51_sales on (trophy51_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy51_sales.SALESMAN_ID = s.SALESMAN_ID and trophy51_sales.TROPHY_ID = 510)
    
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
      ) trophy51_points on (trophy51_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy51_points.SALESMAN_ID = s.SALESMAN_ID and trophy51_points.TROPHY_ID = 510)
      
      /* TROPHY 520 */
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
             left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
      ) trophy52_sales on (trophy52_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy52_sales.SALESMAN_ID = s.SALESMAN_ID and trophy52_sales.TROPHY_ID = 520)
      
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
      ) trophy52_points on (trophy52_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy52_points.SALESMAN_ID = s.SALESMAN_ID and trophy52_points.TROPHY_ID = 520)
      
      /* TROPHY 600 */
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
             left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
      ) trophy60_sales on (trophy60_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy60_sales.SALESMAN_ID = s.SALESMAN_ID and trophy60_sales.TROPHY_ID = 600)
    
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
      ) trophy60_points on (trophy60_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy60_points.SALESMAN_ID = s.SALESMAN_ID and trophy60_points.TROPHY_ID = 600)
      
      /* TROPHY 610 */
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
             left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
      ) trophy61_sales on (trophy61_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy61_sales.SALESMAN_ID = s.SALESMAN_ID and trophy61_sales.TROPHY_ID = 610)
    
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
      ) trophy61_points on (trophy61_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy61_points.SALESMAN_ID = s.SALESMAN_ID and trophy61_points.TROPHY_ID = 610)

      /* TROPHY 700 */
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
             left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
      ) trophy70_sales on (trophy70_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy70_sales.SALESMAN_ID = s.SALESMAN_ID and trophy70_sales.TROPHY_ID = 700)
    
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
      ) trophy70_points on (trophy70_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy70_points.SALESMAN_ID = s.SALESMAN_ID and trophy70_points.TROPHY_ID = 700)
      
       /* TROPHY 800 */
       left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
             left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
      ) trophy80_sales on (trophy80_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy80_sales.SALESMAN_ID = s.SALESMAN_ID and trophy80_sales.TROPHY_ID = 800) 
       
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
      ) trophy80_points on (trophy80_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy80_points.SALESMAN_ID = s.SALESMAN_ID and trophy80_points.TROPHY_ID = 800)

       /* TROPHY 900 */
       left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
             left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
      ) trophy90_sales on (trophy90_sales.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy90_sales.SALESMAN_ID = s.SALESMAN_ID and trophy90_sales.TROPHY_ID = 900) 
       
      left outer join (
        select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, sum(te.BONUS) as TROPHY_BONUS, sum(te.LOTTERY_TICKETS) as TROPHY_LOTTERY_TICKETS
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
      ) trophy90_points on (trophy90_points.SALE_EVALUATION_GROUP_ID = sales.SALE_EVALUATION_GROUP_ID and trophy90_points.SALESMAN_ID = s.SALESMAN_ID and trophy90_points.TROPHY_ID = 900)
    
  order by u.LAST_NAME,
    u.FIRST_NAME;
    
    create or replace force view "V_SC_CLUB_2012_REPORT"
as
  select d.DEALER_NUMBER,
    d.DEALER_NAME,
    extd.STREET,
    d.CITY,
    d.ZIP,
    distr.DISTRICT_NAME,
    extd.DEALER_GROUP_ID,
    extdst.ANNUAL_SALES_TARGET,
    u.USER_ID,
    u.PORTAL_USER_ID,
    u.LAST_NAME,
    u.FIRST_NAME,
    u.EMAIL,
    s.SEAT_NUMBER,
    s.SEAT_BANK_NUMBER,
    s.CREATE_DATE as REGISTRATION_DATE,
    coalesce(sp.SALESMAN_TYPE, s.SALESMAN_TYPE)   as SALESMAN_TYPE,
    coalesce(sales.SALES_COUNT, 0)                as SALES_COUNT,
    coalesce(sales.SALES_POINTS, 0)               as SALES_POINTS,
    coalesce(trophy.POINTS, 0)                    as TROPHY_POINTS,
    (coalesce(sales.SALES_POINTS, 0) + coalesce(trophy.POINTS, 0)) as TOTAL_POINTS
       
  from DSY_SALESMAN s
       join DSY_USER u on (u.USER_ID = s.SALESMAN_ID)
       join DSY_DEALER d on (d.DEALER_ID = s.DEALER_ID)
       join DSY_DISTRICT distr on (d.district_id = distr.district_id)
       left outer join V_ESR_GS_DEALER extd on (extd.DEALER_ID = d.EXTERNAL_DEALER_ID)
       left outer join V_ESR_GS_DEALER_SALES_TARGET extdst on ((extd.DEALER_ID = extdst.DEALER_ID) and (extdst.YEAR    = 2011))
       
        left outer join DSC_SALESMAN_PARTICIPATION sp on (s.SALESMAN_ID = sp.SALESMAN_ID and sp.COMPETITION_ID = 7)
       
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
        
  order by u.LAST_NAME,
    u.FIRST_NAME;
   
