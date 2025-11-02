/*
  Alter database objects

  (c) 2022 Baader Computer, Roman Kunovsky

*/

ALTER TABLE dfa_financial_approval ADD currency_id Integer;

begin transaction;

update dfa_financial_approval
set currency_id = (select ps.currency_id from dpr_profitability_study ps where ps.profitability_study_id = dfa_financial_approval.profitability_study_id)
where profitability_study_id is not null;

update dfa_financial_approval
set currency_id = 1
where currency_id is null;

commit;

ALTER TABLE dfa_financial_approval ALTER COLUMN currency_id SET NOT NULL;

CREATE INDEX idx_dfa_financial_approval_11 ON dfa_financial_approval (currency_id);



DROP INDEX uidx_dcu_customer_1;

begin transaction;


update dcu_customer
set customer_national_ident = customer_national_ident || '_duplicity'
where customer_type <> 'C' and exists (select 1 from
  (select market_id,customer_national_ident, count(*)
   from dcu_customer
   where customer_national_ident is not null 
   group by market_id,customer_national_ident
   having count(*) > 1) x 
  where x.market_id = dcu_customer.market_id and x.customer_national_ident = dcu_customer.customer_national_ident);

update dcu_customer
set customer_national_ident = customer_national_ident || '_duplicity'
where exists (select 1 from
   (select c2.market_id, c2.customer_national_ident, max(c2.customer_id) as customer_id
    from dcu_customer c2
    where exists (select 1 from			  
      (select market_id,customer_national_ident, count(*)
       from dcu_customer
       where customer_national_ident is not null 
       group by market_id,customer_national_ident
       having count(*) > 1) x 
   where x.market_id = c2.market_id and x.customer_national_ident = c2.customer_national_ident)
   group by c2.market_id, c2.customer_national_ident) y
	where y.customer_id = dcu_customer.customer_id);
			  
update dcu_customer
set customer_national_ident = customer_national_ident || '_duplicity'
where exists (select 1 from
  (select market_id,customer_national_ident, count(*)
   from dcu_customer
   where customer_national_ident is not null 
   group by market_id,customer_national_ident
   having count(*) > 1) x 
  where x.market_id = dcu_customer.market_id and x.customer_national_ident = dcu_customer.customer_national_ident);

commit;

CREATE UNIQUE INDEX uidx_dcu_customer_1 ON dcu_customer (market_id,customer_national_ident)
WHERE customer_national_ident is not null;


