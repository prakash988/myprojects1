/*
  Alter database objects

  (c) 2021 Baader Computer, Marketa Jarkovska

*/

begin transaction;

update dcu_customer_leaser cl
set valid_since = cl2.minimum, valid_until = cl2.maximum
from (
    select cl.customer_leaser_id as customer_leaser_id, min(coalesce(pl.valid_since, p.valid_since)) as minimum, max(coalesce(pl.valid_until, p.valid_until)) as maximum
    from dcu_customer_leaser cl
	     join dpr_protocol_leaser pl on (pl.customer_leaser_id = cl.customer_leaser_id)
	     join dpr_protocol p on (pl.protocol_id = p.protocol_id)
    where cl.is_deleted = false
	group by cl.customer_leaser_id) as cl2
where cl.customer_leaser_id = cl2.customer_leaser_id;

commit


