begin transaction
go

insert into lca_car_model (car_model_id, mandant_id, car_model_code, car_model_name, active, is_specific_car_model) values (2156, 2, null, 'Berlingo (abModell 1CK9)', 1, 0);

update lca_car_model set car_model_name='C3 (ab Modell 1CB6)' where car_model_name='C3 NEU';
update lca_car_model set car_model_name='C4 Cactus (Modell bis 1CE3….16)' where car_model_name='C4 Cactus';
update lca_car_model set car_model_name='C4 Cactus (Modell ab 1CE3….20)' where car_model_name='Neuer C4 Cactus';
update lca_car_model set car_model_name='C4 Picasso / Space Tourer' where car_model_name='Neuer C4 Picasso';
update lca_car_model set car_model_name='Grand C4 Picasso / Space Tourer' where car_model_name='Neuer Grand C4 Picasso';
update lca_car_model set car_model_name='Berlingo Multispace (bis Modell 1CB9)' where car_model_name='Berlingo Multispace';
update lca_car_model set car_model_name='Spacetourer' where car_model_name='Spacetourer';
update lca_car_model set car_model_name='Berlingo Kastenwagen' where car_model_name='Berlingo NFZ';
update lca_car_model set car_model_name='Jumpy Kastenwagen' where car_model_name='Jumpy III NFZ';
update lca_car_model set car_model_name='Jumper' where car_model_name='Jumper';

commit;
go