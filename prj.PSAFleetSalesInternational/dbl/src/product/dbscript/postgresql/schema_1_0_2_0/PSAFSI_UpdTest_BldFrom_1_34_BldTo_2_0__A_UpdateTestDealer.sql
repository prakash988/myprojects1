begin transaction;

UPDATE dsy_dealer d
set sales_area_id = 2016
where d.dealer_id = 2001;

UPDATE dsy_dealer d
set sales_area_id = 2026
where d.dealer_id = 2002;

UPDATE dsy_dealer d
set sales_area_id = 2036
where d.dealer_id = 2003;

UPDATE dsy_dealer d
set sales_area_id = 2506
where d.dealer_id = 2004;

UPDATE dsy_dealer d
set sales_area_id = 2507
where d.dealer_id = 2005;

UPDATE dsy_dealer d
set sales_area_id = 2508
where d.dealer_id = 2006;

commit;