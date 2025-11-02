

drop view V_SC_REGISTERED_CAR;
/

drop view V_SC_REGISTERED_SALESMAN;
/

create or replace view V_SC_CLUB_REPORT as
select d.DEALER_NUMBER, d.DEALER_NAME, /*extd.CITY, extd.ZIP,*/ extd.DISTRICT_NAME, extd.DEALER_GROUP_ID, extdst.ANNUAL_SALES_TARGET,
       u.LAST_NAME, u.FIRST_NAME, u.EMAIL, s.SEAT_NUMBER, s.SEAT_BANK_NUMBER, s.CREATE_DATE as REGISTRATION_DATE, s.SALESMAN_TYPE,
       count(se.SALE_EVALUATION_ID) as SALES_COUNT, sum(se.POINTS) as SALES_POINTS, coalesce(trophy.POINTS, 0) as TROPHY_POINTS, (sum(se.POINTS) + coalesce(trophy.POINTS, 0)) as TOTAL_POINTS,
       trophy1_sales.SALES_COUNT as TROPHY1_SALES_COUNT,
       trophy1_points.TROPHY_POINTS as TROPHY1_POINTS,
       trophy1_points.TROPHY_BONUS as TROPHY1_BONUS,
       trophy2_sales.SALES_COUNT as TROPHY2_SALES_COUNT,
       trophy2_points.TROPHY_POINTS as TROPHY2_POINTS,
       trophy2_points.TROPHY_BONUS as TROPHY2_BONUS,
       trophy3_sales.SALES_COUNT as TROPHY3_SALES_COUNT,
       trophy3_points.TROPHY_POINTS as TROPHY3_POINTS,
       trophy3_points.TROPHY_BONUS as TROPHY3_BONUS,
       trophy51_sales.SALES_COUNT as TROPHY51_SALES_COUNT,
       trophy51_points.TROPHY_POINTS as TROPHY51_POINTS,
       trophy51_points.TROPHY_BONUS as TROPHY51_BONUS,
       trophy52_sales.SALES_COUNT as TROPHY52_SALES_COUNT,
       trophy52_points.TROPHY_POINTS as TROPHY52_POINTS,
       trophy52_points.TROPHY_BONUS as TROPHY52_BONUS
       
from DSY_SALESMAN s 
     join DSY_USER u on (u.USER_ID = s.SALESMAN_ID)
     join DSY_DEALER d on (d.DEALER_ID = s.DEALER_ID)
     left outer join V_ESR_GS_DEALER extd on (extd.DEALER_ID = d.EXTERNAL_DEALER_ID)
     left outer join V_ESR_GS_DEALER_SALES_TARGET extdst on ((extd.DEALER_ID = extdst.DEALER_ID) and (extdst.YEAR = 2010))
     left outer join DSC_SALE_REGISTRATION sr on (sr.SALESMAN_ID = s.SALESMAN_ID)
     left outer join DSC_SALE_EVALUATION se on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID)
     left outer join DSC_SALE_EVALUATION_GROUP seg on (seg.SALE_EVALUATION_GROUP_ID = se.SALE_EVALUATION_GROUP_ID)
     left outer join 
       (select te.SALESMAN_ID, tseg.SALE_EVALUATION_GROUP_ID, sum(te.POINTS) as POINTS 
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID) 
        group by te.SALESMAN_ID, tseg.SALE_EVALUATION_GROUP_ID
       ) 
       trophy on (trophy.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID and trophy.SALESMAN_ID = s.SALESMAN_ID)
       
     left outer join 
       (select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
             left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID) 
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
       )
       trophy1_sales on (trophy1_sales.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID and trophy1_sales.SALESMAN_ID = s.SALESMAN_ID and trophy1_sales.TROPHY_ID = 100)
     left outer join 
       (select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, max(ts.BONUS) as TROPHY_BONUS
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_TROPHY_STEP ts on (ts.TROPHY_STEP_ID = te.TROPHY_STEP_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
       )
       trophy1_points on (trophy1_points.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID and trophy1_points.SALESMAN_ID = s.SALESMAN_ID and trophy1_points.TROPHY_ID = 100)
       
     left outer join 
       (select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
             left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID) 
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
       )
       trophy2_sales on (trophy2_sales.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID and trophy2_sales.SALESMAN_ID = s.SALESMAN_ID and trophy2_sales.TROPHY_ID = 200)
     left outer join 
       (select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, max(ts.BONUS) as TROPHY_BONUS
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_TROPHY_STEP ts on (ts.TROPHY_STEP_ID = te.TROPHY_STEP_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
       )
       trophy2_points on (trophy2_points.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID and trophy2_points.SALESMAN_ID = s.SALESMAN_ID and trophy2_points.TROPHY_ID = 200)

     left outer join 
       (select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
             left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID) 
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
       )
       trophy3_sales on (trophy3_sales.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID and trophy3_sales.SALESMAN_ID = s.SALESMAN_ID and trophy3_sales.TROPHY_ID = 300)
     left outer join 
       (select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, max(ts.BONUS) as TROPHY_BONUS
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_TROPHY_STEP ts on (ts.TROPHY_STEP_ID = te.TROPHY_STEP_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
       )
       trophy3_points on (trophy3_points.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID and trophy3_points.SALESMAN_ID = s.SALESMAN_ID and trophy3_points.TROPHY_ID = 300)

     left outer join 
       (select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
             left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID) 
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
       )
       trophy51_sales on (trophy51_sales.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID and trophy51_sales.SALESMAN_ID = s.SALESMAN_ID and trophy51_sales.TROPHY_ID = 510)
     left outer join 
       (select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, max(ts.BONUS) as TROPHY_BONUS
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_TROPHY_STEP ts on (ts.TROPHY_STEP_ID = te.TROPHY_STEP_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
       )
       trophy51_points on (trophy51_points.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID and trophy51_points.SALESMAN_ID = s.SALESMAN_ID and trophy51_points.TROPHY_ID = 510)

     left outer join 
       (select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(tse.TROPHY_SALE_EVALUATION_ID) as SALES_COUNT
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_SALE_EVALUATION tse on (tse.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_SALE_EVALUATION se on (tse.SALE_EVALUATION_ID = se.SALE_EVALUATION_ID)
             left outer join DSC_SALE_REGISTRATION sr on (se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID) 
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID
       )
       trophy52_sales on (trophy52_sales.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID and trophy52_sales.SALESMAN_ID = s.SALESMAN_ID and trophy52_sales.TROPHY_ID = 520)
     left outer join 
       (select tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as TROPHY_POINTS, max(ts.BONUS) as TROPHY_BONUS
        from DSC_TROPHY_SE_GROUP tseg
             join DSC_SALE_EVALUATION_GROUP seg on (tseg.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID)
             left outer join DSC_TROPHY_STEP ts on (ts.TROPHY_STEP_ID = te.TROPHY_STEP_ID)
        group by tseg.TROPHY_ID, seg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID
       )
       trophy52_points on (trophy52_points.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID and trophy52_points.SALESMAN_ID = s.SALESMAN_ID and trophy52_points.TROPHY_ID = 520)
       
       
where (((sr.SALE_REGISTRATION_ID is null) or (exists (select 1 from DSC_SALE_EVALUATION se2 where se2.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID))) and
      ((seg.SALES_COMPETITION_ID is null) or (seg.SALES_COMPETITION_ID = 1)))
--      ((seg.COMPETITION_ID is null) or (seg.COMPETITION_ID = 1)))
      
group by d.DEALER_NUMBER, d.DEALER_NAME, extd.DISTRICT_NAME, extd.DEALER_GROUP_ID, extdst.ANNUAL_SALES_TARGET, u.LAST_NAME, u.FIRST_NAME, u.EMAIL, s.SEAT_NUMBER, s.SEAT_BANK_NUMBER, s.CREATE_DATE, s.SALESMAN_TYPE, coalesce(trophy.POINTS, 0), trophy1_sales.SALES_COUNT, trophy1_points.TROPHY_POINTS, trophy1_points.TROPHY_BONUS, trophy2_sales.SALES_COUNT, trophy2_points.TROPHY_POINTS, trophy2_points.TROPHY_BONUS, trophy3_sales.SALES_COUNT, trophy3_points.TROPHY_POINTS, trophy3_points.TROPHY_BONUS, trophy51_sales.SALES_COUNT, trophy51_points.TROPHY_POINTS, trophy51_points.TROPHY_BONUS, trophy52_sales.SALES_COUNT, trophy52_points.TROPHY_POINTS, trophy52_points.TROPHY_BONUS
order by u.LAST_NAME, u.FIRST_NAME;
/
     
  

