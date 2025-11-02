/*
  Updates the sales area codes

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lsy_sales_area
set sales_area_code =  sales_area_code || '_' || 
  case 
    when business_type = 'N' then 'VN' 
	when business_type = 'C' then 'VL' 
  end
where sales_area_type = 'D';

commit;