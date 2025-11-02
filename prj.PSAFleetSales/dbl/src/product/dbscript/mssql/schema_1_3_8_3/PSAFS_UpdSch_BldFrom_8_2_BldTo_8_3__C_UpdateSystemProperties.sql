/*
  Alter database objects

  (c) 2023 Baader Computer, Roman Kunovsky

*/

begin transaction;

update dsy_system_configuration
set max_application_sales_contract_date = '2022-12-31 23:59:59.999',
    profleets_contract_export_until = '2020-12-31 23:59:59.999',
    profleets_application_export_until = '2020-12-31 23:59:59.999';

commit;