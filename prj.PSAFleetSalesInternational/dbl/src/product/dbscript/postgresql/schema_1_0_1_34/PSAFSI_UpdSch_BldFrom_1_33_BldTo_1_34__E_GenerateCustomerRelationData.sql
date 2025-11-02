/*
  Generates the customer relation data

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

insert into dcu_customer_relation (
  customer_relation_id,
  master_customer_id,
  slave_customer_id,
  customer_relation_kind,
  valid_since,
  valid_until	
)
select 
  nextval('s_dcu_customer_relation'),
  c.master_customer_id,
  c.customer_id,
  'C',
  coalesce((select max(p.valid_until + interval '0.001') from dpr_protocol p where p.customer_id = c.customer_id) ,date_trunc('day', c.create_date), '2020-01-01 00:00:00.000'),
  '2099-12-31 23:59:59.999'
from dcu_customer c
where c.master_customer_id is not null;

update dcu_customer
set master_customer_id = null
where exists (select 1 from dcu_customer_relation cr where cr.slave_customer_id = dcu_customer.customer_id and cr.customer_relation_kind = 'C' and cr.valid_since >= '2021-03-11 00:00:00');

insert into dpr_protocol_customer_subsidiary_access (
  protocol_customer_subsidiary_access_id,
  protocol_id,
  customer_id,
  valid_since,
  valid_until	
)
select 
  nextval('s_dpr_protocol_customer_subsidiary_access'),
  p.protocol_id,
  cr.slave_customer_id,
  case when cr.valid_since <= p.valid_since then null else cr.valid_since end,
  case when cr.valid_until >= p.valid_until then null else cr.valid_until end
from dpr_protocol p
     join dcu_customer_relation cr on (cr.master_customer_id = p.customer_id and cr.customer_relation_kind = 'C' and cr.valid_since <= p.valid_until and cr.valid_until >= p.valid_since);


commit;


