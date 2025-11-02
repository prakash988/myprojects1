select 
  extract(YEAR from sr.REGISTRATION_DATE) as YEAR, 
  extract(MONTH from sr.REGISTRATION_DATE) as MONTH, 
  count(distinct sr.SALESMAN_ID) as SALESMAN_COUNT, 
  count(sr.SALE_REGISTRATION_ID) as REGISTRATION_COUNT,
  vsr.REGISTRATION_COUNT as VALID_REGISTRATION_COUNT,
  isr.REGISTRATION_COUNT as INVALID_REGISTRATION_COUNT
from DSC_SALE_REGISTRATION sr 
     left outer join (
       select 
         extract(YEAR from sr.REGISTRATION_DATE) as YEAR, 
         extract(MONTH from sr.REGISTRATION_DATE) as MONTH, 
         count(sr.SALE_REGISTRATION_ID) as REGISTRATION_COUNT
       from DSC_SALE_REGISTRATION sr 
       where exists (select 1 from DSC_SALE_EVALUATION se where sr.SALE_REGISTRATION_ID = se.SALE_REGISTRATION_ID)
       group by extract(YEAR from sr.REGISTRATION_DATE), extract(MONTH from sr.REGISTRATION_DATE) 
     ) vsr on (vsr.YEAR = extract(YEAR from sr.REGISTRATION_DATE) and vsr.MONTH = extract(MONTH from sr.REGISTRATION_DATE))
     
     left outer join (
       select 
         extract(YEAR from sr.REGISTRATION_DATE) as YEAR, 
         extract(MONTH from sr.REGISTRATION_DATE) as MONTH, 
         count(sr.SALE_REGISTRATION_ID) as REGISTRATION_COUNT
       from DSC_SALE_REGISTRATION sr 
       where not exists (select 1 from DSC_SALE_EVALUATION se where sr.SALE_REGISTRATION_ID = se.SALE_REGISTRATION_ID)
       group by extract(YEAR from sr.REGISTRATION_DATE), extract(MONTH from sr.REGISTRATION_DATE) 
     ) isr on (isr.YEAR = extract(YEAR from sr.REGISTRATION_DATE) and isr.MONTH = extract(MONTH from sr.REGISTRATION_DATE))
     
group by extract(YEAR from sr.REGISTRATION_DATE), extract(MONTH from sr.REGISTRATION_DATE), vsr.REGISTRATION_COUNT, isr.REGISTRATION_COUNT
order by 1, 2
