/*
  Alter database objects

  (c) 2014 Baader Computer, Roman Kunovsky

*/


ALTER TABLE lsy_sales_area ADD region_id Int NULL
go



begin transaction
go

update lsy_sales_area
set region_id = (select r.region_id from lsy_region r where r.mandant_id = lsy_sales_area.mandant_id and lsy_sales_area.sales_area_code like (r.region_code + '%'))
where len(sales_area_code) = 2
go

update lsy_sales_area
set region_id = (select r.region_id from lsy_region r where r.mandant_id = lsy_sales_area.mandant_id and r.is_dealer_region = 0)
where region_id is null
go

commit
go



ALTER TABLE lsy_sales_area ALTER COLUMN region_id Int NOT NULL
go

CREATE INDEX idx_lsy_sales_area_2 ON lsy_sales_area (region_id)
go

ALTER TABLE lsy_sales_area ADD CONSTRAINT rel_lsy_sales_area_2 FOREIGN KEY (region_id) REFERENCES lsy_region (region_id)
go
