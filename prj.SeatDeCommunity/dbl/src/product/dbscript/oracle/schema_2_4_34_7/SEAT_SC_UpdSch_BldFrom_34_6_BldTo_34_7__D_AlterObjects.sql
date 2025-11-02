/*
  Alter objects

  (c) 2018 Baader Computer, Roman Kunovsky
*/


CREATE OR REPLACE VIEW V_SALESMAN_RANKING_FOR_GRID
  (POSITION,
COMPETITION_ID,
COMPETITION_NAME,
SALE_EVALUATION_GROUP_ID,
SALESMAN_GROUP_DEF_ID,
SALESMAN_GROUP_NAME,
SALESMAN_ID,
PORTAL_USER_ID,
FIRST_NAME,
LAST_NAME,
DEALER_NUMBER,
DEALER_NAME,
DISTRICT_ID,
DISTRICT_NAME,
REGION_ID,
REGION_NAME,
SALES_COUNT,
SALES_POINTS,
SALES_COINS,
TOTAL_UPE,
TROPHY_POINTS,
TROPHY_COINS,
TOTAL_POINTS,
TOTAL_COINS)
 AS
  select 
  rl.POSITION,
  rl.COMPETITION_ID,
  rl.COMPETITION_NAME,
  rl.SALE_EVALUATION_GROUP_ID,
  rl.SALESMAN_GROUP_DEF_ID,
  rl.SALESMAN_GROUP_NAME,
  rl.SALESMAN_ID,
  rl.PORTAL_USER_ID,
  rl.FIRST_NAME,
  rl.LAST_NAME,
  rl.DEALER_NUMBER,
  rl.DEALER_NAME,
  rl.DISTRICT_ID,
  rl.DISTRICT_NAME,
  rl.REGION_ID,
  rl.REGION_NAME,
  rl.SALES_COUNT,
  rl.SALES_POINTS,
  rl.SALES_COINS,
  rl.TOTAL_UPE,
  rl.TROPHY_POINTS,
  rl.TROPHY_COINS,
  rl.TOTAL_POINTS,
  rl.TOTAL_COINS
  
from (select 
  RANK() OVER (PARTITION BY sgd.SALESMAN_GROUP_DEF_ID ORDER BY coalesce(sed.POINTS, 0) + coalesce(ted.POINTS, 0) desc, coalesce(sed.SALES_COUNT, 0) desc, coalesce(sed.COINS, 0) + coalesce(ted.COINS, 0) desc, coalesce(sed.UPE, 0) desc) as POSITION, 
  c.COMPETITION_ID,
  c.COMPETITION_NAME,
  seg.SALE_EVALUATION_GROUP_ID,
  sgd.SALESMAN_GROUP_DEF_ID,
  sgd.SALESMAN_GROUP_NAME,
  s.SALESMAN_ID,
  u.PORTAL_USER_ID,
  u.FIRST_NAME,
  u.LAST_NAME,
  d.DEALER_NUMBER,
  d.DEALER_NAME,
  di.DISTRICT_ID,
  di.DISTRICT_NAME,
  r.REGION_ID,
  r.REGION_NAME,
  coalesce(sed.SALES_COUNT, 0) as SALES_COUNT,
  coalesce(sed.POINTS, 0) as SALES_POINTS,
  coalesce(sed.COINS, 0) as SALES_COINS,
  coalesce(sed.UPE, 0) as TOTAL_UPE,
  coalesce(ted.POINTS, 0) as TROPHY_POINTS,
  coalesce(ted.COINS, 0) as TROPHY_COINS,
  coalesce(sed.POINTS, 0) + coalesce(ted.POINTS, 0) as TOTAL_POINTS,
  coalesce(sed.COINS, 0) + coalesce(ted.COINS, 0) as TOTAL_COINS
  
from DSC_COMPETITION c
     join DSC_SALE_EVALUATION_GROUP seg on (seg.COMPETITION_ID = c.COMPETITION_ID)
     join DSC_SALESMAN_GROUP_DEF sgd on (sgd.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
     join DSC_SALESMAN_GROUP sg on (sg.SALESMAN_GROUP_DEF_ID = sgd.SALESMAN_GROUP_DEF_ID)
     join DSY_SALESMAN s on (s.SALESMAN_ID = sg.SALESMAN_ID)
     join DSY_USER u on (u.USER_ID = s.SALESMAN_ID)
     join DSY_DEALER d on (d.DEALER_ID = s.DEALER_ID)
     join DSY_DISTRICT di on (di.DISTRICT_ID = d.DISTRICT_ID) 
     join DSY_REGION r on (r.REGION_ID = di.REGION_ID)
     left outer join (
       select se.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(*) as SALES_COUNT, sum(se.POINTS) as POINTS, sum(se.COINS) as COINS, sum(coalesce(sr.INVOICE_UPE, sr.CATALOG_UPE)) as UPE
       from DSC_SALE_EVALUATION se
            join DSC_SALE_REGISTRATION sr on (sr.SALE_REGISTRATION_ID = se.SALE_REGISTRATION_ID) 
       group by se.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID    
     ) sed on (sed.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID and sed.SALESMAN_ID = s.SALESMAN_ID)
     left outer join (
       select tseg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as POINTS, sum(te.COINS) as COINS
       from DSC_TROPHY_EVALUATION te
            join DSC_TROPHY_SE_GROUP tseg on (tseg.TROPHY_SE_GROUP_ID = te.TROPHY_SE_GROUP_ID) 
       group by tseg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID    
     ) ted on (ted.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID and ted.SALESMAN_ID = s.SALESMAN_ID)) rl
     
/

CREATE OR REPLACE VIEW V_DISTRICT_RANKING_FOR_GRID
  (POSITION,
COMPETITION_ID,
COMPETITION_NAME,
SALE_EVALUATION_GROUP_ID,
SALESMAN_GROUP_DEF_ID,
SALESMAN_GROUP_NAME,
DISTRICT_ID,
DISTRICT_NAME,
REGION_ID,
REGION_NAME,
SALESMAN_COUNT,
SALES_COUNT,
SALES_POINTS,
SALES_COINS,
TOTAL_UPE,
TROPHY_POINTS,
TROPHY_COINS,
TOTAL_POINTS,
TOTAL_COINS)

 AS
  select 
  RANK() OVER (PARTITION BY rl.SALESMAN_GROUP_DEF_ID ORDER BY rl.TOTAL_POINTS desc, rl.SALES_COUNT desc, rl.TOTAL_COINS desc, rl.TOTAL_UPE desc) as POSITION, 
  rl.COMPETITION_ID,
  rl.COMPETITION_NAME,
  rl.SALE_EVALUATION_GROUP_ID,
  rl.SALESMAN_GROUP_DEF_ID,
  rl.SALESMAN_GROUP_NAME,
  rl.DISTRICT_ID,
  rl.DISTRICT_NAME,
  rl.REGION_ID,
  rl.REGION_NAME,
  rl.SALESMAN_COUNT,
  rl.SALES_COUNT,
  rl.SALES_POINTS,
  rl.SALES_COINS,
  rl.TOTAL_UPE,
  rl.TROPHY_POINTS,
  rl.TROPHY_COINS,
  rl.TOTAL_POINTS,
  rl.TOTAL_COINS

from (
  select 
    drl.COMPETITION_ID,
    drl.COMPETITION_NAME,
    drl.SALE_EVALUATION_GROUP_ID,
    drl.SALESMAN_GROUP_DEF_ID,
    drl.SALESMAN_GROUP_NAME,
    drl.DISTRICT_ID,
    drl.DISTRICT_NAME,
    drl.REGION_ID,
    drl.REGION_NAME,
    count(drl.SALESMAN_ID) as SALESMAN_COUNT,
    sum(drl.SALES_COUNT) as SALES_COUNT,
    sum(drl.SALES_POINTS) as SALES_POINTS,
    sum(drl.SALES_COINS) as SALES_COINS,
    sum(drl.TOTAL_UPE) as TOTAL_UPE,
    sum(drl.TROPHY_POINTS) as TROPHY_POINTS,
    sum(drl.TROPHY_COINS) as TROPHY_COINS,
    sum(drl.TOTAL_POINTS) as TOTAL_POINTS,
    sum(drl.TOTAL_COINS) as TOTAL_COINS
    
  from  
    (select 
      rl.POSITION,
      rl.COMPETITION_ID,
      rl.COMPETITION_NAME,
      rl.SALE_EVALUATION_GROUP_ID,
      rl.SALESMAN_GROUP_DEF_ID,
      rl.SALESMAN_GROUP_NAME,
      rl.SALESMAN_ID,
      rl.PORTAL_USER_ID,
      rl.FIRST_NAME,
      rl.LAST_NAME,
      rl.DEALER_NUMBER,
      rl.DEALER_NAME,
      rl.DISTRICT_ID,
      rl.DISTRICT_NAME,
      rl.REGION_ID,
      rl.REGION_NAME,
      rl.SALES_COUNT,
      rl.SALES_POINTS,
      rl.SALES_COINS,
      rl.TOTAL_UPE,
      rl.TROPHY_POINTS,
      rl.TROPHY_COINS,
      rl.TOTAL_POINTS,
      rl.TOTAL_COINS
      from (
        select 
          RANK() OVER (PARTITION BY sgd.SALESMAN_GROUP_DEF_ID ORDER BY coalesce(sed.POINTS, 0) + coalesce(ted.POINTS, 0) desc, coalesce(sed.SALES_COUNT, 0) desc, coalesce(sed.COINS, 0) + coalesce(ted.COINS, 0) desc, coalesce(sed.UPE, 0) desc) as POSITION, 
          c.COMPETITION_ID,
          c.COMPETITION_NAME,
          seg.SALE_EVALUATION_GROUP_ID,
          sgd.SALESMAN_GROUP_DEF_ID,
          sgd.SALESMAN_GROUP_NAME,
          s.SALESMAN_ID,
          u.PORTAL_USER_ID,
          u.FIRST_NAME,
          u.LAST_NAME,
          d.DEALER_NUMBER,
          d.DEALER_NAME,
          di.DISTRICT_ID,
          di.DISTRICT_NAME,
          r.REGION_ID,
          r.REGION_NAME,
          coalesce(sed.SALES_COUNT, 0) as SALES_COUNT,
          coalesce(sed.POINTS, 0) as SALES_POINTS,
          coalesce(sed.COINS, 0) as SALES_COINS,
          coalesce(sed.UPE, 0) as TOTAL_UPE,
          coalesce(ted.POINTS, 0) as TROPHY_POINTS,
          coalesce(ted.COINS, 0) as TROPHY_COINS,
          coalesce(sed.POINTS, 0) + coalesce(ted.POINTS, 0) as TOTAL_POINTS,
          coalesce(sed.COINS, 0) + coalesce(ted.COINS, 0) as TOTAL_COINS
        
        from DSC_COMPETITION c
             join DSC_SALE_EVALUATION_GROUP seg on (seg.COMPETITION_ID = c.COMPETITION_ID)
             join DSC_SALESMAN_GROUP_DEF sgd on (sgd.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             join DSC_SALESMAN_GROUP sg on (sg.SALESMAN_GROUP_DEF_ID = sgd.SALESMAN_GROUP_DEF_ID)
             join DSY_SALESMAN s on (s.SALESMAN_ID = sg.SALESMAN_ID)
             join DSY_USER u on (u.USER_ID = s.SALESMAN_ID)
             join DSY_DEALER d on (d.DEALER_ID = s.DEALER_ID)
             join DSY_DISTRICT di on (di.DISTRICT_ID = d.DISTRICT_ID) 
             join DSY_REGION r on (r.REGION_ID = di.REGION_ID)
             left outer join (
               select se.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(*) as SALES_COUNT, sum(se.POINTS) as POINTS, sum(se.COINS) as COINS, sum(coalesce(sr.INVOICE_UPE, sr.CATALOG_UPE)) as UPE
               from DSC_SALE_EVALUATION se
                    join DSC_SALE_REGISTRATION sr on (sr.SALE_REGISTRATION_ID = se.SALE_REGISTRATION_ID) 
               group by se.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID    
             ) sed on (sed.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID and sed.SALESMAN_ID = s.SALESMAN_ID)
             left outer join (
               select tseg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as POINTS, sum(te.COINS) as COINS
               from DSC_TROPHY_EVALUATION te
                    join DSC_TROPHY_SE_GROUP tseg on (tseg.TROPHY_SE_GROUP_ID = te.TROPHY_SE_GROUP_ID) 
               group by tseg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID    
             ) ted on (ted.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID and ted.SALESMAN_ID = s.SALESMAN_ID)) rl) drl
  group by
    drl.COMPETITION_ID,
    drl.COMPETITION_NAME,
    drl.SALE_EVALUATION_GROUP_ID,
    drl.SALESMAN_GROUP_DEF_ID,
    drl.SALESMAN_GROUP_NAME,
    drl.DISTRICT_ID,
    drl.DISTRICT_NAME,
    drl.REGION_ID,
    drl.REGION_NAME) rl     
/

CREATE OR REPLACE VIEW V_REGION_RANKING_FOR_GRID
  (POSITION, 
COMPETITION_ID,
COMPETITION_NAME,
SALE_EVALUATION_GROUP_ID,
SALESMAN_GROUP_DEF_ID,
SALESMAN_GROUP_NAME,
REGION_ID,
REGION_NAME,
SALESMAN_COUNT,
SALES_COUNT,
SALES_POINTS,
SALES_COINS,
TOTAL_UPE,
TROPHY_POINTS,
TROPHY_COINS,
TOTAL_POINTS,
TOTAL_COINS)
 AS
  select 
  RANK() OVER (PARTITION BY rl.SALESMAN_GROUP_DEF_ID ORDER BY rl.TOTAL_POINTS desc, rl.SALES_COUNT desc, rl.TOTAL_COINS desc, rl.TOTAL_UPE desc) as POSITION, 
  rl.COMPETITION_ID,
  rl.COMPETITION_NAME,
  rl.SALE_EVALUATION_GROUP_ID,
  rl.SALESMAN_GROUP_DEF_ID,
  rl.SALESMAN_GROUP_NAME,
  rl.REGION_ID,
  rl.REGION_NAME,
  rl.SALESMAN_COUNT,
  rl.SALES_COUNT,
  rl.SALES_POINTS,
  rl.SALES_COINS,
  rl.TOTAL_UPE,
  rl.TROPHY_POINTS,
  rl.TROPHY_COINS,
  rl.TOTAL_POINTS,
  rl.TOTAL_COINS

from (
  select 
    drl.COMPETITION_ID,
    drl.COMPETITION_NAME,
    drl.SALE_EVALUATION_GROUP_ID,
    drl.SALESMAN_GROUP_DEF_ID,
    drl.SALESMAN_GROUP_NAME,
    drl.REGION_ID,
    drl.REGION_NAME,
    count(drl.SALESMAN_ID) as SALESMAN_COUNT,
    sum(drl.SALES_COUNT) as SALES_COUNT,
    sum(drl.SALES_POINTS) as SALES_POINTS,
    sum(drl.SALES_COINS) as SALES_COINS,
    sum(drl.TOTAL_UPE) as TOTAL_UPE,
    sum(drl.TROPHY_POINTS) as TROPHY_POINTS,
    sum(drl.TROPHY_COINS) as TROPHY_COINS,
    sum(drl.TOTAL_POINTS) as TOTAL_POINTS,
    sum(drl.TOTAL_COINS) as TOTAL_COINS
    
  from  
    (select 
      rl.POSITION,
      rl.COMPETITION_ID,
      rl.COMPETITION_NAME,
      rl.SALE_EVALUATION_GROUP_ID,
      rl.SALESMAN_GROUP_DEF_ID,
      rl.SALESMAN_GROUP_NAME,
      rl.SALESMAN_ID,
      rl.PORTAL_USER_ID,
      rl.FIRST_NAME,
      rl.LAST_NAME,
      rl.DEALER_NUMBER,
      rl.DEALER_NAME,
      rl.DISTRICT_ID,
      rl.DISTRICT_NAME,
      rl.REGION_ID,
      rl.REGION_NAME,
      rl.SALES_COUNT,
      rl.SALES_POINTS,
      rl.SALES_COINS,
      rl.TOTAL_UPE,
      rl.TROPHY_POINTS,
      rl.TROPHY_COINS,
      rl.TOTAL_POINTS,
      rl.TOTAL_COINS
      from (
        select 
          RANK() OVER (PARTITION BY sgd.SALESMAN_GROUP_DEF_ID ORDER BY coalesce(sed.POINTS, 0) + coalesce(ted.POINTS, 0) desc, coalesce(sed.SALES_COUNT, 0) desc, coalesce(sed.COINS, 0) + coalesce(ted.COINS, 0) desc, coalesce(sed.UPE, 0) desc) as POSITION, 
          c.COMPETITION_ID,
          c.COMPETITION_NAME,
          seg.SALE_EVALUATION_GROUP_ID,
          sgd.SALESMAN_GROUP_DEF_ID,
          sgd.SALESMAN_GROUP_NAME,
          s.SALESMAN_ID,
          u.PORTAL_USER_ID,
          u.FIRST_NAME,
          u.LAST_NAME,
          d.DEALER_NUMBER,
          d.DEALER_NAME,
          di.DISTRICT_ID,
          di.DISTRICT_NAME,
          r.REGION_ID,
          r.REGION_NAME,
          coalesce(sed.SALES_COUNT, 0) as SALES_COUNT,
          coalesce(sed.POINTS, 0) as SALES_POINTS,
          coalesce(sed.COINS, 0) as SALES_COINS,
          coalesce(sed.UPE, 0) as TOTAL_UPE,
          coalesce(ted.POINTS, 0) as TROPHY_POINTS,
          coalesce(ted.COINS, 0) as TROPHY_COINS,
          coalesce(sed.POINTS, 0) + coalesce(ted.POINTS, 0) as TOTAL_POINTS,
          coalesce(sed.COINS, 0) + coalesce(ted.COINS, 0) as TOTAL_COINS
        
        from DSC_COMPETITION c
             join DSC_SALE_EVALUATION_GROUP seg on (seg.COMPETITION_ID = c.COMPETITION_ID)
             join DSC_SALESMAN_GROUP_DEF sgd on (sgd.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
             join DSC_SALESMAN_GROUP sg on (sg.SALESMAN_GROUP_DEF_ID = sgd.SALESMAN_GROUP_DEF_ID)
             join DSY_SALESMAN s on (s.SALESMAN_ID = sg.SALESMAN_ID)
             join DSY_USER u on (u.USER_ID = s.SALESMAN_ID)
             join DSY_DEALER d on (d.DEALER_ID = s.DEALER_ID)
             join DSY_DISTRICT di on (di.DISTRICT_ID = d.DISTRICT_ID) 
             join DSY_REGION r on (r.REGION_ID = di.REGION_ID)
             left outer join (
               select se.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID, count(*) as SALES_COUNT, sum(se.POINTS) as POINTS, sum(se.COINS) as COINS, sum(coalesce(sr.INVOICE_UPE, sr.CATALOG_UPE)) as UPE
               from DSC_SALE_EVALUATION se
                    join DSC_SALE_REGISTRATION sr on (sr.SALE_REGISTRATION_ID = se.SALE_REGISTRATION_ID) 
               group by se.SALE_EVALUATION_GROUP_ID, sr.SALESMAN_ID    
             ) sed on (sed.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID and sed.SALESMAN_ID = s.SALESMAN_ID)
             left outer join (
               select tseg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID, sum(te.POINTS) as POINTS, sum(te.COINS) as COINS
               from DSC_TROPHY_EVALUATION te
                    join DSC_TROPHY_SE_GROUP tseg on (tseg.TROPHY_SE_GROUP_ID = te.TROPHY_SE_GROUP_ID) 
               group by tseg.SALE_EVALUATION_GROUP_ID, te.SALESMAN_ID    
             ) ted on (ted.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID and ted.SALESMAN_ID = s.SALESMAN_ID)) rl) drl
  group by
    drl.COMPETITION_ID,
    drl.COMPETITION_NAME,
    drl.SALE_EVALUATION_GROUP_ID,
    drl.SALESMAN_GROUP_DEF_ID,
    drl.SALESMAN_GROUP_NAME,
    drl.REGION_ID,
    drl.REGION_NAME) rl     
/


