/*
  Insert new car model.

  (c) 2015 Baader Computer, Jiri Pergl
*/

begin transaction
go

insert into lca_car_model
(car_model_id, mandant_id, car_model_name)
values(1080, 2, 'Berlingo Multispace Neu alle Modelle');

--rollback;
commit;