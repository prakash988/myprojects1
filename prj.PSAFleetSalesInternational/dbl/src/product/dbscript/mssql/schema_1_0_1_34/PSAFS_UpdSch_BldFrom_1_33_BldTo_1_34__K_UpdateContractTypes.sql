/*
  Updates names of car models.

  (c) 2015 Baader Computer, Jiri Pergl
*/

begin transaction
go

update lca_car_model set car_model_name = '308 SW Business Line ALT XXX'
where mandant_id = 1 and car_model_name like '308 SW Business Line'

update lca_car_model set car_model_name = '308 SW Business Line'
where mandant_id = 1 and car_model_name like '308 SW Business Line ALT'

update lca_car_model set car_model_name = '308 SW Business Line ALT'
where mandant_id = 1 and car_model_name like '308 SW Business Line ALT XXX'

commit;