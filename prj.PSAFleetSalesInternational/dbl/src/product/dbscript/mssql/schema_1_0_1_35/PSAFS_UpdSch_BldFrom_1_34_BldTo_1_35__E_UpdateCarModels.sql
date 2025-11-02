/*
  Update car models.

  (c) 2015 Baader Computer, Jiri Pergl
*/

begin transaction;
	
	update lca_car_model 
	set car_model_name = '208 Allure / XY / GTI (exkl. 30th Edition)'
	where car_model_name = '208 Style / Allure / XY / GTI';
	
	update lca_car_model 
	set car_model_name = '3008 Access / Active'
	where car_model_name = '3008 Access / Active / Style';
	
	update lca_car_model 
	set car_model_name = '5008 Access / Active'
	where car_model_name = '5008 Access / Active / Style';
	
	update lca_car_model 
	set car_model_name = 'Partner Tepee Access / Active'
	where car_model_name = 'Partner Tepee Access / Active / Style';
	
	update lca_car_model 
	set car_model_name = 'Partner NFZ Electric'
	where car_model_name = 'Partner NFZ (auﬂer Partner Electric)';

commit;