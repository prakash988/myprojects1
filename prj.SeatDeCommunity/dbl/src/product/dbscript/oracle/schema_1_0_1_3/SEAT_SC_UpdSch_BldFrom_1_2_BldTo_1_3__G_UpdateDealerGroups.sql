/*
 Update all dealer groups

(c) 2009 Baader Computer, Roman Kunovsky
*/

update DSC_DEALER
set ID_DEALER_GROUP_DEF = null
where SALES_TARGET is null;
/

update DSC_DEALER
set ID_DEALER_GROUP_DEF = (select dg.ID_DEALER_GROUP_DEF from LSC_DEALER_GROUP_DEF dg where DSC_DEALER.SALES_TARGET between dg.MIN_SALES_TARGET and dg.MAX_SALES_TARGET)
where SALES_TARGET is not null;
/

commit;
/