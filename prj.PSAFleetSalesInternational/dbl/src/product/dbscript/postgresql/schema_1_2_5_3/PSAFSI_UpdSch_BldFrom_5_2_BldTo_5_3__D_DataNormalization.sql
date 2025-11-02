/*
  Data normalization

  (c) 2022 Baader Computer, Roman Kunovsky

*/


begin transaction;

update dcu_customer c
set customer_national_ident = upper(customer_national_ident)
where customer_national_ident is not null and customer_national_ident <> upper(customer_national_ident)
      and not exists 
       (select 1 from
	  (select x.market_id, x.customer_national_ident from
            (select market_id, upper(customer_national_ident) as customer_national_ident, count(*)
             from dcu_customer
             where master_customer_id is null and customer_national_ident is not null
             group by market_id, upper(customer_national_ident)
             having count(*) > 1) x) z 
           where z.market_id = c.market_id and z.customer_national_ident = upper(c.customer_national_ident));

commit;
