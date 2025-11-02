/*
  Updates trophy definition

  (c) 2018 Baader Computer, Roman Kunovsky
*/

update DSC_TROPHY_SE_GROUP
set SALE_REGISTRATION_END_DATE = to_date('2018-11-07 23:59:59', 'yyyy-mm-dd hh24:mi:ss')
where TROPHY_SE_GROUP_ID in (5100106, 5100206);

commit;
