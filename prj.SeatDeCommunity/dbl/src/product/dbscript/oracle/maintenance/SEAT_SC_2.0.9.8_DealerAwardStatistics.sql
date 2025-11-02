select 
  (case when exists (select 1 from DSY_DEALER_PARTNERSHIP_REL dpr where dpr.DEALER_ID = d.DEALER_ID) then 'yes' else 'no' end) as DEALER_GROUP,
  d.DEALER_ID,
  d.DEALER_NUMBER,
  d.DEALER_NAME,
  d.CITY,
  d.DISTRICT_NAME,
  d.REGION_NAME,
  da.AGREEMENT_DATE AS PARTICIPATION_FROM,
  dgd.DEALER_GROUP_NAME,
  dse.COMPARED_SALE_COUNT AS AK_T1_2010,
  dse.CURRENT_SALE_COUNT  AS AK_T1_2011,
  (
    CASE
      WHEN ((dse.COMPARED_SALE_COUNT IS NULL)
      OR (dse.CURRENT_SALE_COUNT     IS NULL))
      THEN NULL
      ELSE dse.CURRENT_SALE_COUNT/dse.COMPARED_SALE_COUNT*100
    END) AS RATIO
from DSY_DEALER d
     left outer join DSC_DEALER_AGREEMENT da on (da.DEALER_ID    = d.DEALER_ID and da.AGREEMENT_ID = 4)
     join DSC_DEALER_GROUP dg on (dg.DEALER_ID = d.DEALER_ID)
     join DSC_DEALER_GROUP_DEF dgd on (dgd.DEALER_GROUP_DEF_ID = dg.DEALER_GROUP_DEF_ID and dgd.COMPETITION_ID = 5)
     left outer join DSC_DEALER_SALE_EVALUATION dse on (dse.DEALER_ID = d.DEALER_ID and dse.COMPETITION_ID = 5)
where (not exists (select 1 from DSY_DEALER_PARTNERSHIP_REL dpr where dpr.DEALER_ID = d.DEALER_ID)) or
      (exists (select 1 from DSY_DEALER_PARTNERSHIP dp where dp.MAIN_DEALER_ID = d.DEALER_ID))
order by dgd.DEALER_GROUP_NAME asc, 12 desc