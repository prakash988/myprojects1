/*
 Updates competitions

  (c) 2011 Baader Computer, Jiri Pergl
*/


/* update evaluation activity */
update DSC_COMPETITION set EVALUATION_ACTIVE=0 where COMPETITION_ID in(2,3);

/* update order of the competitions */
update DSC_COMPETITION set SORT_ORDER=3 where COMPETITION_ID=2;
update DSC_COMPETITION set SORT_ORDER=4 where COMPETITION_ID=3;
update DSC_COMPETITION set SORT_ORDER=2 where COMPETITION_ID=6;
commit;