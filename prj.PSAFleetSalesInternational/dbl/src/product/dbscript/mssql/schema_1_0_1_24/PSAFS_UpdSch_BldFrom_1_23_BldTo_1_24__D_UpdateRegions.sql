/*
  Updates the regions

  (c) 2014 Baader Computer, Roman Kunovsky

*/

begin transaction
go

update lsy_region
set region_name = 'Nord/Ost'
where region_id in (1, 101)
go

update lsy_region
set region_name = 'Mitte/West'
where region_id in (2, 102)
go


commit
go
