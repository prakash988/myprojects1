
select 
  to_char(sr.SELLING_DATE, 'dd.mm.yyyy') as SELLING_DATE,
  d.DEALER_NUMBER, 
  d.DEALER_NAME, 
  distr.DISTRICT_NAME,
  extdst.ANNUAL_SALES_TARGET, 
  u.USER_ID, 
  u.PORTAL_USER_ID, 
  u.FIRST_NAME, 
  u.LAST_NAME, 
  count(sr.SALE_REGISTRATION_ID) as VERK_GOLD_OKT_GES,
  coalesce(sr_6j.SALE_REGISTRATION_COUNT, 0) as IBIZA_6J,
  coalesce(sr_6l.SALE_REGISTRATION_COUNT, 0) as IBIZA_6L,
  coalesce(sr_1p.SALE_REGISTRATION_COUNT, 0) as LEON_1P,
  coalesce(sr_5p.SALE_REGISTRATION_COUNT, 0) as ALTEA_5P,
  coalesce(sr_3r.SALE_REGISTRATION_COUNT, 0) as EXEO_3R,
  coalesce(sr_71.SALE_REGISTRATION_COUNT, 0) as ALHAMBRA_71,
  coalesce(sr_7v.SALE_REGISTRATION_COUNT, 0) as ALHAMBRA_7V
from DSC_TROPHY_SALE_EVALUATION tse
     join DSC_SALE_EVALUATION se on (se.SALE_EVALUATION_ID = tse.SALE_EVALUATION_ID)
     join DSC_SALE_REGISTRATION sr on (sr.SALE_REGISTRATION_ID = se.SALE_REGISTRATION_ID)
     join DSY_USER u on (u.USER_ID = sr.SALESMAN_ID)
     join DSY_SALESMAN s on (u.USER_ID = s.SALESMAN_ID)
     join DSY_DEALER d on (d.DEALER_ID = s.DEALER_ID)
     join DSY_DISTRICT distr on (d.DISTRICT_ID = distr.DISTRICT_ID)
     left outer join V_ESR_GS_DEALER extd on (extd.DEALER_ID = d.EXTERNAL_DEALER_ID)
     left outer join V_ESR_GS_DEALER_SALES_TARGET extdst on ((extd.DEALER_ID = extdst.DEALER_ID) and (extdst.YEAR = 2010))  
     /* IBIZA 6J */
     left outer join (
       select to_char(sr.SELLING_DATE, 'dd.mm.yyyy') as SELLING_DATE, sr.SALESMAN_ID, count(*) as SALE_REGISTRATION_COUNT
       from DSC_TROPHY_SALE_EVALUATION tse
            join DSC_SALE_EVALUATION se on (se.SALE_EVALUATION_ID = tse.SALE_EVALUATION_ID)
            join DSC_SALE_REGISTRATION sr on (sr.SALE_REGISTRATION_ID = se.SALE_REGISTRATION_ID)
            join DSY_USER u on (u.USER_ID = sr.SALESMAN_ID)
       where (SR.CAR_MODEL_CODE like '6J%') and (tse.TROPHY_SE_GROUP_ID = 100113) 
       group by to_char(sr.SELLING_DATE, 'dd.mm.yyyy'), sr.SALESMAN_ID
     ) sr_6j on (sr_6j.SALESMAN_ID = s.SALESMAN_ID) and (sr_6j.SELLING_DATE = to_char(sr.SELLING_DATE, 'dd.mm.yyyy'))

     /* IBIZA 6L */
     left outer join (
       select to_char(sr.SELLING_DATE, 'dd.mm.yyyy') as SELLING_DATE, sr.SALESMAN_ID, count(*) as SALE_REGISTRATION_COUNT
       from DSC_TROPHY_SALE_EVALUATION tse
            join DSC_SALE_EVALUATION se on (se.SALE_EVALUATION_ID = tse.SALE_EVALUATION_ID)
            join DSC_SALE_REGISTRATION sr on (sr.SALE_REGISTRATION_ID = se.SALE_REGISTRATION_ID)
            join DSY_USER u on (u.USER_ID = sr.SALESMAN_ID)
       where (SR.CAR_MODEL_CODE like '6L%') and (tse.TROPHY_SE_GROUP_ID = 100113) 
       group by to_char(sr.SELLING_DATE, 'dd.mm.yyyy'), sr.SALESMAN_ID
     ) sr_6l on (sr_6l.SALESMAN_ID = s.SALESMAN_ID) and (sr_6l.SELLING_DATE = to_char(sr.SELLING_DATE, 'dd.mm.yyyy'))
     
     /* LEON 1P */
     left outer join (
       select to_char(sr.SELLING_DATE, 'dd.mm.yyyy') as SELLING_DATE, sr.SALESMAN_ID, count(*) as SALE_REGISTRATION_COUNT
       from DSC_TROPHY_SALE_EVALUATION tse
            join DSC_SALE_EVALUATION se on (se.SALE_EVALUATION_ID = tse.SALE_EVALUATION_ID)
            join DSC_SALE_REGISTRATION sr on (sr.SALE_REGISTRATION_ID = se.SALE_REGISTRATION_ID)
            join DSY_USER u on (u.USER_ID = sr.SALESMAN_ID)
       where (SR.CAR_MODEL_CODE like '1P%') and (tse.TROPHY_SE_GROUP_ID = 100113) 
       group by to_char(sr.SELLING_DATE, 'dd.mm.yyyy'), sr.SALESMAN_ID
     ) sr_1p on (sr_1p.SALESMAN_ID = s.SALESMAN_ID) and (sr_1p.SELLING_DATE = to_char(sr.SELLING_DATE, 'dd.mm.yyyy'))

     /* ALTEA 5P */
     left outer join (
       select to_char(sr.SELLING_DATE, 'dd.mm.yyyy') as SELLING_DATE, sr.SALESMAN_ID, count(*) as SALE_REGISTRATION_COUNT
       from DSC_TROPHY_SALE_EVALUATION tse
            join DSC_SALE_EVALUATION se on (se.SALE_EVALUATION_ID = tse.SALE_EVALUATION_ID)
            join DSC_SALE_REGISTRATION sr on (sr.SALE_REGISTRATION_ID = se.SALE_REGISTRATION_ID)
            join DSY_USER u on (u.USER_ID = sr.SALESMAN_ID)
       where (SR.CAR_MODEL_CODE like '5P%') and (tse.TROPHY_SE_GROUP_ID = 100113) 
       group by to_char(sr.SELLING_DATE, 'dd.mm.yyyy'), sr.SALESMAN_ID
     ) sr_5p on (sr_5p.SALESMAN_ID = s.SALESMAN_ID) and (sr_5p.SELLING_DATE = to_char(sr.SELLING_DATE, 'dd.mm.yyyy'))

     /* EXEO 3R */
     left outer join (
       select to_char(sr.SELLING_DATE, 'dd.mm.yyyy') as SELLING_DATE, sr.SALESMAN_ID, count(*) as SALE_REGISTRATION_COUNT
       from DSC_TROPHY_SALE_EVALUATION tse
            join DSC_SALE_EVALUATION se on (se.SALE_EVALUATION_ID = tse.SALE_EVALUATION_ID)
            join DSC_SALE_REGISTRATION sr on (sr.SALE_REGISTRATION_ID = se.SALE_REGISTRATION_ID)
            join DSY_USER u on (u.USER_ID = sr.SALESMAN_ID)
       where (SR.CAR_MODEL_CODE like '3R%') and (tse.TROPHY_SE_GROUP_ID = 100113) 
       group by to_char(sr.SELLING_DATE, 'dd.mm.yyyy'), sr.SALESMAN_ID
     ) sr_3r on (sr_3r.SALESMAN_ID = s.SALESMAN_ID) and (sr_3r.SELLING_DATE = to_char(sr.SELLING_DATE, 'dd.mm.yyyy'))

     /* ALHAMBRA 71 */
     left outer join (
       select to_char(sr.SELLING_DATE, 'dd.mm.yyyy') as SELLING_DATE, sr.SALESMAN_ID, count(*) as SALE_REGISTRATION_COUNT
       from DSC_TROPHY_SALE_EVALUATION tse
            join DSC_SALE_EVALUATION se on (se.SALE_EVALUATION_ID = tse.SALE_EVALUATION_ID)
            join DSC_SALE_REGISTRATION sr on (sr.SALE_REGISTRATION_ID = se.SALE_REGISTRATION_ID)
            join DSY_USER u on (u.USER_ID = sr.SALESMAN_ID)
       where (SR.CAR_MODEL_CODE like '71%') and (tse.TROPHY_SE_GROUP_ID = 100113) 
       group by to_char(sr.SELLING_DATE, 'dd.mm.yyyy'), sr.SALESMAN_ID
     ) sr_71 on (sr_71.SALESMAN_ID = s.SALESMAN_ID) and (sr_71.SELLING_DATE = to_char(sr.SELLING_DATE, 'dd.mm.yyyy'))

     /* ALHAMBRA 7V */
     left outer join (
       select to_char(sr.SELLING_DATE, 'dd.mm.yyyy') as SELLING_DATE, sr.SALESMAN_ID, count(*) as SALE_REGISTRATION_COUNT
       from DSC_TROPHY_SALE_EVALUATION tse
            join DSC_SALE_EVALUATION se on (se.SALE_EVALUATION_ID = tse.SALE_EVALUATION_ID)
            join DSC_SALE_REGISTRATION sr on (sr.SALE_REGISTRATION_ID = se.SALE_REGISTRATION_ID)
            join DSY_USER u on (u.USER_ID = sr.SALESMAN_ID)
       where (SR.CAR_MODEL_CODE like '7V%') and (tse.TROPHY_SE_GROUP_ID = 100113) 
       group by to_char(sr.SELLING_DATE, 'dd.mm.yyyy'), sr.SALESMAN_ID
     ) sr_7v on (sr_7v.SALESMAN_ID = s.SALESMAN_ID) and (sr_7v.SELLING_DATE = to_char(sr.SELLING_DATE, 'dd.mm.yyyy'))

where tse.TROPHY_SE_GROUP_ID = 100113
group by to_char(sr.SELLING_DATE, 'dd.mm.yyyy'), d.DEALER_NUMBER, d.DEALER_NAME, distr.DISTRICT_NAME, extdst.ANNUAL_SALES_TARGET, u.USER_ID, u.PORTAL_USER_ID, u.FIRST_NAME, u.LAST_NAME, 
  coalesce(sr_6j.SALE_REGISTRATION_COUNT, 0),
  coalesce(sr_6l.SALE_REGISTRATION_COUNT, 0),
  coalesce(sr_1p.SALE_REGISTRATION_COUNT, 0), 
  coalesce(sr_5p.SALE_REGISTRATION_COUNT, 0), 
  coalesce(sr_3r.SALE_REGISTRATION_COUNT, 0), 
  coalesce(sr_71.SALE_REGISTRATION_COUNT, 0),
  coalesce(sr_7v.SALE_REGISTRATION_COUNT, 0)
order by to_char(sr.SELLING_DATE, 'dd.mm.yyyy'), u.LAST_NAME, u.FIRST_NAME 

