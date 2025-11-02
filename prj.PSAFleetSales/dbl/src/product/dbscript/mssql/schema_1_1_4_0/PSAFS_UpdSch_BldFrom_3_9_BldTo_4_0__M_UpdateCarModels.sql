/*
  Update car models

  (c) 2016 Baader Computer, Roman Kunovsky

*/


begin transaction
go

update lca_car_model
set car_model_name = 'Jumpy II Multispace'
where car_model_name = 'Jumpy "altes Modell" Multispace';

update lca_car_model
set car_model_name = 'Jumpy II by Westfalia'
where car_model_name = 'Jumpy "altes Modell" Westfalia';

update lca_car_model
set car_model_name = 'Jumpy III Kombi'
where car_model_name = 'Jumpy Kombi "Neues Modell"';

update lca_car_model
set car_model_name = 'Jumpy II NFZ L1'
where car_model_name = 'Jumpy "altes Modell" NFZ L1';

update lca_car_model
set car_model_name = 'Jumpy II NFZ L2'
where car_model_name = 'Jumpy "altes Modell" NFZ L2';
	  
update lca_car_model
set car_model_name = 'Jumpy III NFZ L1'
where car_model_name = 'Jumpy "neues Modell" NFZ XS';
	   
update lca_car_model
set car_model_name = 'Jumpy III NFZ L2'
where car_model_name = 'Jumpy "neues Modell" NZF M';

update lca_car_model
set car_model_name = 'Jumpy III NFZ L3'
where car_model_name = 'Jumpy "neues Modell" NFZ XL';


insert into lca_car_model (
  car_model_id,
  mandant_id,
  car_model_code,
  car_model_name
)
values (
  1166,
  2,
  null,
  'e-Mehari'
);


commit
go










