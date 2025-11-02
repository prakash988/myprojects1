/*
  Adjust data in the test and development environment

  (c) 2010 Baader Computer, Roman Kunovsky
*/

update TPL_GS_APPLICATION
set INVOICE_DATE = to_date(REPORT_YEAR || '-' || REPORT_MONTH || '-' || '01', 'yyyy-mm-dd')
where IS_INVOICED = 1;

commit;