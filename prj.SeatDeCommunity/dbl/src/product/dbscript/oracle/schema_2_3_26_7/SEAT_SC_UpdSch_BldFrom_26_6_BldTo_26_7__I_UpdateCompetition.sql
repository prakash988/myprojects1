/*
  Update evaluation end date

  (c) 2014 Baader Computer, Jiri Pergl
*/

update DSC_SALESMAN_GROUP_DEF
set SALESMAN_GROUP_NAME = 'H‰ndlergruppe 1: AK¥s 2013 zwischen 0 und 99'
where SALESMAN_GROUP_DEF_ID = 200011;

update DSC_SALESMAN_GROUP_DEF
set SALESMAN_GROUP_NAME = 'H‰ndlergruppe 2: AK¥s 2013 zwischen 100 und 149'
where SALESMAN_GROUP_DEF_ID = 200012;

update DSC_SALESMAN_GROUP_DEF
set SALESMAN_GROUP_NAME = 'H‰ndlergruppe 3: AK¥s 2013 zwischen 150 und 299'
where SALESMAN_GROUP_DEF_ID = 200013;

update DSC_SALESMAN_GROUP_DEF
set SALESMAN_GROUP_NAME = 'H‰ndlergruppe 4: AK¥s 2013 zwischen 300 und 999' 
where SALESMAN_GROUP_DEF_ID = 200014;


update DSC_SALESMAN_GROUP_DEF
set SALESMAN_GROUP_NAME = 'Verk‰ufer Groﬂkunden: AK¥s 2013 zwischen 0 und 999' 
where SALESMAN_GROUP_DEF_ID = 200021;


commit;