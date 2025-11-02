/*
  Updates the car model / car model set test data

  (c) 2019 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lca_car_model_attribute
set value = 'VP'
where attribute_type = 'U' and value = '1';

commit
go