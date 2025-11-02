/*
  Inserts the dealer sales area relations 

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into dsy_dealer_sales_area (
  dealer_sales_area_id,
  dealer_id,
  sales_area_id	
)
select
  nextval('s_dsy_dealer_sales_area'),
  d.dealer_id,
  d.sales_area_id
from dsy_dealer d
where d.sales_area_id is not null and not exists (select 1 from dsy_dealer_sales_area dsa where dsa.dealer_id = d.dealer_id and dsa.sales_area_id = d.sales_area_id);

commit;