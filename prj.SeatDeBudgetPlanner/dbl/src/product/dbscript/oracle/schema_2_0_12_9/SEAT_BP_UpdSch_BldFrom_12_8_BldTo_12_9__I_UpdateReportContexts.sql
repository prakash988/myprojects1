/*
  Updates of the reports for the latest customer category structure

  (c) 2021 Baader Computer, Roman Kunovsky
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
  14000,
  CUSTOMER_CATEGORY_ID,
  ACTIVE,
  COLOR
from LRP_REPORT_CC_CONTEXT
where CC_STRUCTURE_ID = 13000;


commit;

