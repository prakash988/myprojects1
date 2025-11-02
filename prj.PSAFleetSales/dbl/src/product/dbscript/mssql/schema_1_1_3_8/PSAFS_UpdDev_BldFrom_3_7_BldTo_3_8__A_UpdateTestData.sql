
begin transaction
go

update dsy_dealer
set kam_sales_area_id = 1401
where dealer_id = 1;

update dsy_dealer
set kam_sales_area_id = 1409
where dealer_id = 2;

update dsy_dealer
set kam_sales_area_id = 1401
where dealer_id = 3;

update dsy_dealer
set kam_sales_area_id = 1401
where dealer_id = 4;

update dsy_dealer
set kam_sales_area_id = 1409
where dealer_id = 5;

update dsy_dealer
set kam_sales_area_id = 1401
where dealer_id = 6;

update dsy_dealer
set kam_sales_area_id = 1401
where dealer_id = 7;



update dsy_dealer
set kam_sales_area_id = 401
where dealer_id = 1001;

update dsy_dealer
set kam_sales_area_id = 408
where dealer_id = 1002;

update dsy_dealer
set kam_sales_area_id = 409
where dealer_id = 1003;

update dsy_dealer
set kam_sales_area_id = 409
where dealer_id = 1004;

update dsy_dealer
set kam_sales_area_id = 410
where dealer_id = 1005;

update dsy_dealer
set kam_sales_area_id = 401
where dealer_id = 1006;

update dsy_dealer
set kam_sales_area_id = 409
where dealer_id = 1007;



update dcu_customer
set kam_sales_area_id = 409
where customer_id = 1;

update dcu_customer
set kam_sales_area_id = 402
where customer_id = 2;

update dcu_customer
set kam_sales_area_id = 410, preferred_kam_sales_area_id = 410
where customer_id = 3;

update dcu_customer
set kam_sales_area_id = 410, preferred_kam_sales_area_id = 410
where customer_id = 4;


update dcu_customer
set kam_sales_area_id = 1409
where customer_id = 1001;



update dsy_user_sales_area
set sales_area_id = 1409
where user_sales_area_id = 21;

update dsy_user_sales_area
set sales_area_id = 409
where user_sales_area_id = 20;

update dsy_user_sales_area
set sales_area_id = 402
where user_sales_area_id = 30;

update dsy_user_sales_area
set sales_area_id = 410
where user_sales_area_id = 80;


commit
go