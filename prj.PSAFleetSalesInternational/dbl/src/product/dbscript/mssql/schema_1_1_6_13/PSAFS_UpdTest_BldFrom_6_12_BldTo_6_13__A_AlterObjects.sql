/*
  Alter Objects

  (c) 2018 Baader Computer, Roman Kunovsky

*/

/* Normalize the data before the order_number size update */


SET QUOTED_IDENTIFIER ON
go 

begin transaction
go

update ec
set ec.order_number = ecn.new_order_number 
from eca_external_car ec
     join (
       select
         ec.external_car_id,
         right('000000' + cast(ROW_NUMBER() OVER(ORDER BY ec.external_car_id ASC) as varchar(6)), 6) as new_order_number
       from eca_external_car ec
       where len(ec.order_number) > 6) ecn on (ecn.external_car_id = ec.external_car_id);

update cba
set cba.order_number = ec.order_number
from dca_car_bonus_application cba
     join eca_external_car ec on (ec.external_car_id = cba.external_car_id)
where len(cba.order_number) > 6;


update cba
set cba.order_number = right(cba.order_number, 6)
from dca_car_bonus_application cba
where len(cba.order_number) > 6;

commit
go



ALTER TABLE eca_external_car DROP CONSTRAINT ak_eca_external_car_1
go


ALTER TABLE eca_external_car ALTER COLUMN order_number Varchar(6) NOT NULL
go


ALTER TABLE eca_external_car ADD CONSTRAINT ak_eca_external_car_1 UNIQUE (mandant_id, order_number)
go




ALTER TABLE dca_car_bonus_application ALTER COLUMN order_number Varchar(6) NULL
go

