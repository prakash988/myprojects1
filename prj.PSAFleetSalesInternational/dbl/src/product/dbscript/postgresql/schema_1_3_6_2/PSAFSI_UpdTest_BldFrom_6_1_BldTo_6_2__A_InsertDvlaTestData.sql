/*
  Inserts the dvla data

  (c) 2021 Baader Computer, Simon Kohout

*/

begin transaction;

update lsy_market
set is_dvla_supported = true
where market_id = 2;

insert into dcu_customer_dvla(customer_dvla_id,customer_id,dvla_code) values(101,1,'A123456');
insert into dcu_customer_dvla(customer_dvla_id,customer_id,dvla_code) values(102,1,'B123456');
insert into dcu_customer_dvla(customer_dvla_id,customer_id,dvla_code) values(103,1,'C123456');

insert into dcu_customer_dvla(customer_dvla_id,customer_id,dvla_code) values(201,2,'A123456');
insert into dcu_customer_dvla(customer_dvla_id,customer_id,dvla_code) values(202,2,'B123456');

insert into dcu_customer_dvla(customer_dvla_id,customer_id,dvla_code) values(301,3,'A123456');

insert into dcu_customer_dvla(customer_dvla_id,customer_id,dvla_code) values(401,4,'A123456');
insert into dcu_customer_dvla(customer_dvla_id,customer_id,dvla_code) values(402,4,'B123456');
insert into dcu_customer_dvla(customer_dvla_id,customer_id,dvla_code) values(403,4,'C123456');
insert into dcu_customer_dvla(customer_dvla_id,customer_id,dvla_code) values(404,4,'D123456');

commit;