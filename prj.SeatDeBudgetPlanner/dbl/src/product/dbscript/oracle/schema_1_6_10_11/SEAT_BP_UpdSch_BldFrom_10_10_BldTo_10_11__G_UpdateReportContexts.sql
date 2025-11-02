/*
  Updates of the reports for the latest customer category structure

  (c) 2016 Baader Computer, Roman Kunovsky
*/


/* Adopt the previous structure */
insert into LRP_REPORT_CC_CONTEXT (
  REPORT_CC_CONTEXT_ID,
  REPORT_ID,
  CC_STRUCTURE_ID,
  CUSTOMER_CATEGORY_ID,
  ACTIVE,
  COLOR
)
select 
  REPORT_CC_CONTEXT_ID + 1000,
  REPORT_ID,
  8000,
  CUSTOMER_CATEGORY_ID,
  ACTIVE,
  COLOR
from LRP_REPORT_CC_CONTEXT
where CC_STRUCTURE_ID = 7000;


update LRP_REPORT_CC_CONTEXT
set CUSTOMER_CATEGORY_ID = 63
where CC_STRUCTURE_ID = 8000 and CUSTOMER_CATEGORY_ID = 49;


commit;
