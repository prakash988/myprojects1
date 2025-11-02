/*
  Inserts car model data

  (c) 2016 Baader Computer, Roman Kunovsky
*/

update DSC_TROPHY_SE_GROUP
set TROPHY_EVALUATION_END_DATE = to_date('2016-07-02 23:59:59', 'yyyy-mm-dd hh24:mi:ss'),
    SALE_REGISTRATION_END_DATE = to_date('2016-07-02 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where TROPHY_ID in (5600, 5610);

commit;