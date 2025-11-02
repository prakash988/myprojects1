/*
  Alter database objects

  (c) 2013 Baader Computer, Roman Kunovsky

*/


ALTER TABLE [lsy_sales_area] DROP CONSTRAINT ak_lsy_sales_area_1
go

ALTER TABLE [lsy_sales_area] ADD CONSTRAINT ak_lsy_sales_area_1 UNIQUE ([sales_area_code],[mandant_id])
go

