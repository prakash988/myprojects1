/*
  This script updates dealer group name"

  (c) 2013 Baader Computer, Jiri Pergl
*/

update DSC_DEALER_EVALUATION_GROUP
set GROUP_NAME = 'CSI (Gesamt zufridenheit &#34After Sales&#34)'
where DEALER_EVALUATION_GROUP_ID = 1401;


update DSC_DEALER_EVALUATION_GROUP
set GROUP_NAME = 'Vorstellung KD-Berater (Q21 aus &#34Sales&#34)'
where DEALER_EVALUATION_GROUP_ID = 1402;

update DSC_DEALER_EVALUATION_GROUP
set GROUP_NAME = 'Aktives Probefahrtangebot (Q7 aus &#34Sales&#34)'
where DEALER_EVALUATION_GROUP_ID = 1403;


commit;