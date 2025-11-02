
select coalesce(ccc.CUSTOMER_CATEGORY, suma.CUSTOMER_CATEGORY) as CUSTOMER_CATEGORY, 
  coalesce(ccc.CARLINE_CODE, suma.CARLINE_CODE) as CARLINE_CODE,
  coalesce(ccc.CARLINE_NAME, suma.CARLINE_NAME) as CARLINE_NAME, 
  coalesce(suma.sum1, 0) as sum1, coalesce(suma.count1, 0) as count1, 0 as avg1, 
  coalesce(suma.sum2, 0) as sum2, coalesce(suma.count2, 0) as count2, 0 as avg2,
  coalesce(suma.sum3, 0) as sum3, coalesce(suma.count3, 0) as count3, 0 as avg3,
  coalesce(suma.sum4, 0) as sum4, coalesce(suma.count4, 0) as count4, 0 as avg4,
  coalesce(suma.sum5, 0) as sum5, coalesce(suma.count5, 0) as count5, 0 as avg5,
  coalesce(suma.sum6, 0) as sum6, coalesce(suma.count6, 0) as count6, 0 as avg6
from
  (select cc.CUSTOMER_CATEGORY, car.CARLINE_CODE, car.CARLINE_NAME
  from
    (SELECT CODE as CARLINE_CODE, NAME as CARLINE_NAME
    FROM V_BP_FAKTURA_REPORT
    WHERE REPORT_GRUPPE IN ('VKH', 'GA', 'LB', 'SA', 'GW', 'PA')
        AND DATUM_EXPORT >= date '2011-01-01'
    GROUP BY CODE, NAME) car,
  
    (SELECT KUNDE_KATEGORIE as CUSTOMER_CATEGORY
    FROM V_BP_FAKTURA_REPORT
    WHERE REPORT_GRUPPE = 'PA' AND DATUM_EXPORT >= date '2011-01-01'
    GROUP BY KUNDE_KATEGORIE) cc) ccc

    full outer join (
    SELECT 
      KUNDE_KATEGORIE as CUSTOMER_CATEGORY, 
      NAME as CARLINE_NAME,
      CODE as CARLINE_CODE, 
      SUM(ss1.NETTOBETRAG_GEBUCHT) AS sum1, 
      COUNT(DISTINCT ss1.ID_KFZ) AS count1, 
      SUM(ss2.NETTOBETRAG_GEBUCHT) AS sum2, 
      COUNT(DISTINCT ss2.ID_KFZ) AS count2,
      SUM(ss3.NETTOBETRAG_GEBUCHT) AS sum3, 
      COUNT(DISTINCT ss3.ID_KFZ) AS count3,
      SUM(ss4.NETTOBETRAG_GEBUCHT) AS sum4, 
      COUNT(DISTINCT ss4.ID_KFZ) AS count4, 
      SUM(ss5.NETTOBETRAG_GEBUCHT) AS sum5, 
      COUNT(DISTINCT ss5.ID_KFZ) AS count5,
      SUM(ss6.NETTOBETRAG_GEBUCHT) AS sum6, 
      COUNT(DISTINCT ss6.ID_KFZ) AS count6 
                
    FROM V_BP_FAKTURA_REPORT gv
              
        LEFT JOIN (SELECT ID_KFZ, NETTOBETRAG_GEBUCHT, ID_GS_VORGANG
                FROM V_BP_FAKTURA_REPORT
                WHERE JAHR < 2011
        AND ID_FAKTURA IS NOT NULL
                  AND DATUM < date '2011-01-01'
                  AND RECH_TYP = 'B'
              ) ss1 ON gv.ID_GS_VORGANG = ss1.ID_GS_VORGANG
              
        LEFT JOIN (SELECT ID_KFZ, NETTOBETRAG_GEBUCHT, ID_GS_VORGANG
                FROM V_BP_FAKTURA_REPORT
        WHERE JAHR < 2011
        AND ID_FAKTURA IS NOT NULL
                  AND DATUM >= date '2011-01-01'
                  AND RECH_TYP = 'B'
              ) ss2 ON gv.ID_GS_VORGANG = ss2.ID_GS_VORGANG
              
        LEFT JOIN (SELECT ID_KFZ, NETTOBETRAG_GEBUCHT, ID_GS_VORGANG
                FROM V_BP_FAKTURA_REPORT
                WHERE JAHR < 2011
                  AND (ID_FAKTURA IS NULL
                      OR RECH_TYP = 'G')
              ) ss3 ON gv.ID_GS_VORGANG = ss3.ID_GS_VORGANG
              
        LEFT JOIN (SELECT ID_KFZ, NETTOBETRAG_GEBUCHT, ID_GS_VORGANG
                FROM V_BP_FAKTURA_REPORT
                WHERE JAHR = 2011
          AND ID_FAKTURA IS NOT NULL
                  AND DATUM < date '2011-01-01'
                  AND RECH_TYP = 'B'
              ) ss4 ON gv.ID_GS_VORGANG = ss4.ID_GS_VORGANG
              
        LEFT JOIN (SELECT ID_KFZ, NETTOBETRAG_GEBUCHT, ID_GS_VORGANG
                FROM V_BP_FAKTURA_REPORT
                WHERE JAHR = 2011
          AND ID_FAKTURA IS NOT NULL
                  AND DATUM >= date '2011-01-01'
                  AND RECH_TYP = 'B'
              ) ss5 ON gv.ID_GS_VORGANG = ss5.ID_GS_VORGANG
              
        LEFT JOIN (SELECT ID_KFZ, NETTOBETRAG_GEBUCHT, ID_GS_VORGANG
                FROM V_BP_FAKTURA_REPORT
                WHERE JAHR = 2011
                  AND (ID_FAKTURA IS NULL
                      OR RECH_TYP = 'G')
              ) ss6 ON gv.ID_GS_VORGANG = ss6.ID_GS_VORGANG
              
    WHERE REPORT_GRUPPE = 'PA' AND DATUM_EXPORT >= date '2011-01-01'
    GROUP BY KUNDE_KATEGORIE, NAME, CODE) suma on (suma.CUSTOMER_CATEGORY = ccc.CUSTOMER_CATEGORY and suma.CARLINE_CODE = ccc.CARLINE_CODE)
    
order by ccc.CUSTOMER_CATEGORY, ccc.CARLINE_NAME