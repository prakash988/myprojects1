/*
  Update evaluation end date

  (c) 2014 Baader Computer, Jiri Pergl
*/

update DSC_COMPETITION set EVALUATION_END_DATE = to_date('2014-03-16 23:59:59', 'yyyy-mm-dd hh24:mi:ss') where COMPETITION_ID = 17;

commit;