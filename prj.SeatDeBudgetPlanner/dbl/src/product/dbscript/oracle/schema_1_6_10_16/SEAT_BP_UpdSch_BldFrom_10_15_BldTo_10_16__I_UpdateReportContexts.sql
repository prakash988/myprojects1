/*
  Updates of the reports for the latest customer category structure

  (c) 2019 Baader Computer, Roman Kunovsky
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
  11000,
  CUSTOMER_CATEGORY_ID,
  ACTIVE,
  COLOR
from LRP_REPORT_CC_CONTEXT
where CC_STRUCTURE_ID = 10000;


update LRP_REPORT_CC_CONTEXT
set CUSTOMER_CATEGORY_ID = 59
where CUSTOMER_CATEGORY_ID = 38 and CC_STRUCTURE_ID = 11000;

commit;
