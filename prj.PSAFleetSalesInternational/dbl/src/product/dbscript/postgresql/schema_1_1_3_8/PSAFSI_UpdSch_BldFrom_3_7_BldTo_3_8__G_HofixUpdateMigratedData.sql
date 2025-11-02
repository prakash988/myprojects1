begin transaction;

update lca_car_model
set year = 2021
where year < 2021 and car_model_type = 'M' and origin_type <> 'A';

update lca_car_model_set
set year = 2021
where year < 2021 and car_model_set_type = 'M' and origin_type <> 'A';


rollback;