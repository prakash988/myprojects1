/*
  Converts car model context

  (c) 2014 Baader Computer, Roman Kunovsky
*/

insert into lca_car_model_set (car_model_set_id, year, planning_instrument_type, data_source_type)
values(1, 2010, null, null);

insert into lca_car_model_set (car_model_set_id, year, planning_instrument_type, data_source_type)
values(2, 2011, null, null);

insert into lca_car_model_set (car_model_set_id, year, planning_instrument_type, data_source_type)
values(3, 2011, 'VPR', null);

insert into lca_car_model_set (car_model_set_id, year, planning_instrument_type, data_source_type)
values(4, 2012, null, null);

insert into lca_car_model_set (car_model_set_id, year, planning_instrument_type, data_source_type)
values(5, 2012, 'VPR', null);

insert into lca_car_model_set (car_model_set_id, year, planning_instrument_type, data_source_type)
values(6, 2013, null, null);

insert into lca_car_model_set (car_model_set_id, year, planning_instrument_type, data_source_type)
values(7, 2013, 'VPR', null);

insert into lca_car_model_set (car_model_set_id, year, planning_instrument_type, data_source_type)
values(8, 2014, null, null);

insert into lca_car_model_set (car_model_set_id, year, planning_instrument_type, data_source_type)
values(9, 2014, 'VPR', null);

insert into lca_car_model_set (car_model_set_id, year, planning_instrument_type, data_source_type)
values(10, 2015, null, null);

insert into lca_car_model_set (car_model_set_id, year, planning_instrument_type, data_source_type)
values(11, 2015, 'VPR', null);

update lca_car_model_set set active = 1;

update lca_car_model_context lcmc set car_model_set_id = 
    (select lcms.car_model_set_id 
      from lca_car_model_set lcms 
      where ((lcmc.planning_instrument_type is null and lcms.planning_instrument_type is null) or lcmc.planning_instrument_type = lcms.planning_instrument_type) 
      and ((lcmc.year is null and lcms.year is null) or lcmc.year = lcms.year)
      and ((lcmc.data_source_type is null and lcms.data_source_type is null) or lcmc.data_source_type = lcms.data_source_type)
    );
    
commit;    

