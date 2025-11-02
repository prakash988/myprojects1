/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/


ALTER TABLE dsy_system_configuration ALTER COLUMN max_automatic_solicitation_car_pools_ratio_threshold TYPE Numeric(5,2);
ALTER TABLE dsy_system_configuration ALTER COLUMN max_automatic_solicitation_car_pool_car_count_ratio_threshold TYPE Numeric(5,2);