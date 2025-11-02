/*
  Updates the customer origin

  (c) 2021 Baader Computer, Roman Kunovsky

*/

begin transaction;

update lcu_customer_origin_group
set customer_origin_group_name = 'NKAM'
where customer_care_type = 'K' and customer_origin_group_name = 'Default';

insert into lcu_customer_origin_group (
  customer_origin_group_id,
  market_id,
  customer_origin_group_code,	
  customer_origin_group_name,
  customer_care_type	
)
values (
  302,
  3,
  '2',
  'Dealer',
  'D'
);

insert into lcu_customer_origin_group (
  customer_origin_group_id,
  market_id,
  customer_origin_group_code,	
  customer_origin_group_name,
  customer_care_type	
)
values (
  402,
  4,
  '2',
  'Dealer',
  'D'
);


insert into lcu_customer_origin_group (
  customer_origin_group_id,
  market_id,
  customer_origin_group_code,	
  customer_origin_group_name,
  customer_care_type	
)
values (
  502,
  5,
  '2',
  'Dealer',
  'D'
);


update lcu_customer_origin
set customer_origin_code = 'Callcenter', customer_origin_name = 'Callcenter'
where customer_origin_name = 'Direct dealer Contact';

update lcu_customer_origin
set customer_origin_code = 'KAM prospection', customer_origin_name = 'KAM prospection'
where customer_origin_name = 'IKAM Prospection';

update lcu_customer_origin
set customer_origin_code = 'Partner lists', customer_origin_name = 'Partner lists'
where customer_origin_name = 'Brandeting Vent';

update lcu_customer_origin
set customer_origin_code = 'Web-site', customer_origin_name = 'Web-site'
where customer_origin_name = 'Cold Lists';





update lcu_customer_origin
set customer_origin_group_id = customer_origin_group_id + 1, customer_origin_code = 'Contact by customer', customer_origin_name = 'Contact by customer'
where customer_origin_name = 'Direct BOKAM Contact';

update lcu_customer_origin
set customer_origin_group_id = customer_origin_group_id + 1, customer_origin_code = 'Contact by employee', customer_origin_name = 'Contact by employee'
where customer_origin_name = 'NKAM Prospection';

update lcu_customer_origin
set customer_origin_group_id = customer_origin_group_id + 1, customer_origin_code = 'Customer referral', customer_origin_name = 'Customer referral'
where customer_origin_name = 'Fleeter';

update lcu_customer_origin
set customer_origin_group_id = customer_origin_group_id + 1, customer_origin_code = 'Dealer event / fair', customer_origin_name = 'Dealer event / fair'
where customer_origin_name = 'Direct Contact';

update lcu_customer_origin
set customer_origin_group_id = customer_origin_group_id + 1, customer_origin_code = 'E-Mail/mail campaign', customer_origin_name = 'E-Mail/mail campaign'
where customer_origin_name = 'Leaser';

update lcu_customer_origin
set customer_origin_group_id = customer_origin_group_id + 1, customer_origin_code = 'Field force acquisition', customer_origin_name = 'Field force acquisition'
where customer_origin_name = 'WebSite';

update lcu_customer_origin
set customer_origin_group_id = customer_origin_group_id + 1, customer_origin_code = 'Telephone campaign', customer_origin_name = 'Telephone campaign'
where customer_origin_name = 'DB Database';

update lcu_customer_origin
set customer_origin_group_id = customer_origin_group_id + 1
where customer_origin_name = 'Advertisement';


update lcu_customer_origin
set customer_origin_group_id = customer_origin_group_id + 1, customer_origin_code = 'Others', customer_origin_name = 'Others'
where customer_origin_name = 'Lead Local';


update dcu_customer
set customer_origin_id = (select co.customer_origin_id from lcu_customer_origin co join lcu_customer_origin_group cog on (cog.customer_origin_group_id = co.customer_origin_group_id) where dcu_customer.market_id = cog.market_id and dcu_customer.customer_care_type = cog.customer_care_type and co.customer_origin_name = 'Others')
where exists (select 1 from lcu_customer_origin co where co.customer_origin_id = dcu_customer.customer_origin_id and co.customer_origin_name in ('Partner Lists', 'Direct E-mail'));

delete from lcu_customer_origin
where customer_origin_name in ('Partner Lists', 'Direct E-mail');


update lcu_customer_origin
set customer_origin_name = 'Others'
where customer_origin_group_id = 203 and customer_origin_name = 'Sonstiges';

update lcu_customer_origin
set customer_origin_name = 'Others'
where customer_origin_group_id = 201 and customer_origin_name = 'Lieferantenaktion 2013';



update dcu_customer
set customer_origin_id = (select co.customer_origin_id from lcu_customer_origin co join lcu_customer_origin_group cog on (cog.customer_origin_group_id = co.customer_origin_group_id) where dcu_customer.market_id = cog.market_id and dcu_customer.customer_care_type = cog.customer_care_type and co.customer_origin_name = 'Others')
where not exists (select co.customer_origin_id from lcu_customer_origin co join lcu_customer_origin_group cog on (cog.customer_origin_group_id = co.customer_origin_group_id) where dcu_customer.market_id = cog.market_id and dcu_customer.customer_care_type = cog.customer_care_type and dcu_customer.customer_origin_id = co.customer_origin_id);


commit;
