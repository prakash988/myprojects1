/*
  Update the ZIP sales area rules

  (c) 2018 Baader Computer, Roman Kunovsky

*/

begin transaction
go


update zsa
set sales_area_id = (select s2.sales_area_id from lsy_sales_area s2 where s2.mandant_id = sa.mandant_id and s2.sales_area_code = '105')
from lsy_zip_sales_area zsa
     join lsy_sales_area sa on (sa.sales_area_id = zsa.sales_area_id)
where zsa.zip_rule in ('33', '35') and zsa.included = 1;

commit
go
