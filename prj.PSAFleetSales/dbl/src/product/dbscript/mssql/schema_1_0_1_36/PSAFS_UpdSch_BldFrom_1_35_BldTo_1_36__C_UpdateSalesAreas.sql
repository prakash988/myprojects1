/*
  Update sales areas.

  (c) 2015 Baader Computer, Roman Kunovský
*/

begin transaction;
	
	update lsy_sales_area
	set is_virtual = 1
	where region_id in (select region_id from lsy_region where region_code = '10');

commit;