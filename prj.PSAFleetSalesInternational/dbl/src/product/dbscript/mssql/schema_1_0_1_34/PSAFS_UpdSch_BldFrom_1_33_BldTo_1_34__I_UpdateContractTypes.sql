/*
  Updates names of car models.

  (c) 2015 Baader Computer, Jiri Pergl
*/

begin transaction
go

update lca_car_model set car_model_name = '308 Lim Serienmodelle'
where mandant_id = 1 and car_model_name like '308 Lim NEU Serienmodelle'

update lca_car_model set car_model_name = '308 SW Serienmodelle'
where mandant_id = 1 and car_model_name like '308 SW NEU Serienmodelle'

update lca_car_model set car_model_name = '308 SW Business Line ALT'
where mandant_id = 1 and car_model_name like '308 SW NEU Business Line'

commit;