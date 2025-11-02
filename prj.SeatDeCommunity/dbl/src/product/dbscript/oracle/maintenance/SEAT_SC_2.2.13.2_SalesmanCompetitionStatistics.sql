select 
    x.COMPETITION_NAME,
    x.SALESMAN_GROUP_NAME,
    x.FIRST_NAME as "Vorname", 
    x.LAST_NAME as "Nachname", 
    x.DEALER_NUMBER as "Hdl. Nr.",  
    x.DEALER_NAME as "Händler Name",
    x.REGION_NAME as "Region",
    x.DISTRICT_NAME as "Gebiet",
    x.SALE_POINTS as "Verkäufe",
    coalesce(sum(te.POINTS), 0) as "Trophäen",
    x.SALE_POINTS + coalesce(sum(te.POINTS), 0) as "Gesamt"
from 
   (select 
        comp.COMPETITION_NAME,
        sgd.SALESMAN_GROUP_NAME,
        seg.SALE_EVALUATION_GROUP_ID,
        s.SALESMAN_ID,
        u.FIRST_NAME, 
        u.LAST_NAME, 
        d.DEALER_NUMBER,  
        d.DEALER_NAME,
        r.REGION_NAME,
        distr.DISTRICT_NAME,
        coalesce(sum(se.POINTS), 0) as SALE_POINTS
    from DSY_USER u
         join DSY_SALESMAN s on (u.USER_ID = s.SALESMAN_ID)
         join DSY_DEALER d on (d.DEALER_ID = s.DEALER_ID)
         join DSY_DISTRICT distr on (distr.DISTRICT_ID = d.DISTRICT_ID)
         join DSY_REGION r on (r.REGION_ID = distr.REGION_ID)
         join DSC_SALESMAN_GROUP sg on (s.SALESMAN_ID = sg.SALESMAN_ID)
         join DSC_SALESMAN_GROUP_DEF sgd on (sg.SALESMAN_GROUP_DEF_ID = sgd.SALESMAN_GROUP_DEF_ID)
         join DSC_SALE_EVALUATION_GROUP seg on (sgd.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID)
         join DSC_COMPETITION comp on (comp.COMPETITION_ID = seg.COMPETITION_ID)
         left outer join DSC_SALE_REGISTRATION sr on (sr.SALESMAN_ID = s.SALESMAN_ID)
         left outer join DSC_SALE_EVALUATION se on (se.SALE_EVALUATION_GROUP_ID = seg.SALE_EVALUATION_GROUP_ID and se.SALE_REGISTRATION_ID = sr.SALE_REGISTRATION_ID) 
    group by comp.COMPETITION_NAME, sgd.SALESMAN_GROUP_NAME, seg.SALE_EVALUATION_GROUP_ID, s.SALESMAN_ID, u.FIRST_NAME, u.LAST_NAME, d.DEALER_NUMBER, d.DEALER_NAME, r.REGION_NAME, distr.DISTRICT_NAME) x
  
  left outer join DSC_TROPHY_SE_GROUP tseg on (tseg.SALE_EVALUATION_GROUP_ID = x.SALE_EVALUATION_GROUP_ID)
  left outer join DSC_TROPHY_EVALUATION te on (te.TROPHY_SE_GROUP_ID = tseg.TROPHY_SE_GROUP_ID and te.SALESMAN_ID = x.SALESMAN_ID)
group by x.COMPETITION_NAME, x.SALESMAN_GROUP_NAME, x.FIRST_NAME, x.LAST_NAME, x.DEALER_NUMBER, x.DEALER_NAME, x.REGION_NAME, x.DISTRICT_NAME, x.SALE_POINTS
order by x.COMPETITION_NAME, x.SALESMAN_GROUP_NAME, 11 desc