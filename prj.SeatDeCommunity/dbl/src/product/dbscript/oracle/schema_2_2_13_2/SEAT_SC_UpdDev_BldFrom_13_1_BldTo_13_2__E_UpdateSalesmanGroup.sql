/*
 Update salesman group

  (c) 2011 Baader Computer, Jiøí Pergl
*/


update DSC_SALESMAN_GROUP
set SALESMAN_GROUP_DEF_ID = '10011'
where SALESMAN_GROUP_ID = '1';

update DSC_SALESMAN_GROUP
set SALESMAN_GROUP_DEF_ID = '20015'
where SALESMAN_GROUP_ID = '2';

commit;